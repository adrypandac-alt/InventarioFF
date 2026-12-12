package com.example.inventarioff.pantallas

// Autor: Adrián Carvajal
// Fecha de revisión: 12/12/2026
// Aplicación: InventarioFF
// Descripción: Estado de la app (StateFlow) y acciones CRUD de bienes, categorías y donantes.

import android.content.Context
import android.database.sqlite.SQLiteConstraintException
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.inventarioff.BaseDatos.InventarioDatabase
import com.example.inventarioff.entidades.Categoria
import com.example.inventarioff.entidades.Donante
import com.example.inventarioff.poo.Bien
import com.example.inventarioff.poo.LoginAttemptPolicy
import com.example.inventarioff.poo.RegistroNoEncontradoException
import com.example.inventarioff.poo.ResultadoAcceso
import com.example.inventarioff.poo.ValidacionException
import com.example.inventarioff.poo.generarResumen
import com.example.inventarioff.relaciones.CategoriaConBienes
import com.example.inventarioff.relaciones.DonanteConBienes
import com.example.inventarioff.repositorios.PreferenciasUsuario
import com.example.inventarioff.repositorios.RepositorioInventario
import kotlinx.coroutines.Job
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

// IMPORTANTE: todo lo que la interfaz necesita dibujar está en este estado.
data class InventarioUiState(
    val bienes: List<Bien> = emptyList(),
    val categorias: List<CategoriaConBienes> = emptyList(),
    val donantes: List<DonanteConBienes> = emptyList(),
    val ultimoUsuario: String = "",
    val tituloMensaje: String = "",
    val contenidoMensaje: String = "",
    val mostrarMensaje: Boolean = false,
    val correoError: String = "",
    val segundosBloqueo: Int = 0,
    val guardando: Boolean = false,
)

sealed interface EventoInventario {
    data class Snackbar(val mensaje: String, val accion: String? = null) : EventoInventario
}

object CredencialesDemo {
    const val CORREO = "demo@fundacion.org"
    const val CONTRASENA = "Inventario123"
}

// IMPORTANTE: ViewModel. Conecta las pantallas con el repositorio y sobrevive a la rotación.
class InventarioViewModel(
    private val repositorio: RepositorioInventario,
    private val preferencias: PreferenciasUsuario? = null,
    private val politicaAcceso: LoginAttemptPolicy = LoginAttemptPolicy(
        CredencialesDemo.CORREO,
        CredencialesDemo.CONTRASENA,
    ),
    private val reloj: () -> Long = System::currentTimeMillis,
) : ViewModel() {
    private val _estado = MutableStateFlow(InventarioUiState())
    val estado: StateFlow<InventarioUiState> = _estado.asStateFlow()

    private val canalEventos = Channel<EventoInventario>(Channel.BUFFERED)
    val eventos = canalEventos.receiveAsFlow()

    private var bienEliminadoPendiente: Bien? = null
    private var trabajoCuentaRegresiva: Job? = null

    // IMPORTANTE: se escuchan los Flow de Room; cuando cambia una tabla, el estado se actualiza solo.
    init {
        viewModelScope.launch {
            repositorio.observarBienes().collect { lista ->
                _estado.update { it.copy(bienes = lista) }
            }
        }
        viewModelScope.launch {
            repositorio.observarCategorias().collect { lista ->
                _estado.update { it.copy(categorias = lista) }
            }
        }
        viewModelScope.launch {
            repositorio.observarDonantes().collect { lista ->
                _estado.update { it.copy(donantes = lista) }
            }
        }
        preferencias?.let { datos ->
            viewModelScope.launch {
                datos.ultimoUsuario.collect { correo ->
                    _estado.update { it.copy(ultimoUsuario = correo) }
                }
            }
        }
    }

    // IMPORTANTE: revisa las credenciales y, si son correctas, guarda el correo en DataStore.
    fun autenticar(correo: String, contrasena: String): ResultadoAcceso {
        val resultado = politicaAcceso.autenticar(correo, contrasena, reloj())
        when (resultado) {
            ResultadoAcceso.Autorizado -> {
                trabajoCuentaRegresiva?.cancel()
                _estado.update { it.copy(correoError = "", segundosBloqueo = 0) }
                viewModelScope.launch { preferencias?.guardarUltimoUsuario(correo) }
            }
            is ResultadoAcceso.Denegado -> _estado.update {
                it.copy(
                    correoError = "Correo o contraseña incorrectos. Intentos restantes: ${resultado.intentosRestantes}.",
                    segundosBloqueo = 0,
                )
            }
            is ResultadoAcceso.Bloqueado -> iniciarCuentaRegresiva(resultado.segundosRestantes)
        }
        return resultado
    }

    private fun iniciarCuentaRegresiva(segundos: Int) {
        trabajoCuentaRegresiva?.cancel()
        _estado.update {
            it.copy(correoError = "Acceso bloqueado temporalmente.", segundosBloqueo = segundos)
        }
        trabajoCuentaRegresiva = viewModelScope.launch {
            while (true) {
                delay(1_000)
                val restantes = politicaAcceso.segundosBloqueo(reloj())
                _estado.update { it.copy(segundosBloqueo = restantes) }
                if (restantes <= 0) {
                    _estado.update { it.copy(correoError = "") }
                    break
                }
            }
        }
    }

    // ---------- Bienes ----------

    // IMPORTANTE: Create del bien. Recibe los id de categoría y donante elegidos en el formulario.
    fun registrar(
        nombre: String,
        categoriaId: Int,
        cantidad: Int,
        estado: String,
        donanteId: Int,
        observaciones: String,
    ) {
        viewModelScope.launch {
            _estado.update { it.copy(guardando = true) }
            ejecutar {
                val nuevo = repositorio.registrarBien(
                    Bien(
                        id = 0,
                        nombre = nombre,
                        categoriaId = categoriaId,
                        categoria = nombreCategoria(categoriaId),
                        cantidad = cantidad,
                        estado = estado,
                        donanteId = donanteId,
                        donante = nombreDonante(donanteId),
                        observaciones = observaciones,
                    )
                )
                mostrarResultado(nuevo, esRegistro = true)
            }
            _estado.update { it.copy(guardando = false) }
        }
    }

    // IMPORTANTE: Update del bien.
    fun actualizar(bien: Bien) {
        viewModelScope.launch {
            ejecutar {
                val conNombres = bien.copy(
                    categoria = nombreCategoria(bien.categoriaId),
                    donante = nombreDonante(bien.donanteId),
                )
                if (repositorio.actualizarBien(conNombres)) {
                    mostrarResultado(conNombres, esRegistro = false)
                } else {
                    canalEventos.send(EventoInventario.Snackbar("No se encontró el bien que intentas actualizar."))
                }
            }
        }
    }

    // IMPORTANTE: Delete del bien. Se guarda una copia para poder deshacer.
    fun eliminar(id: Int) {
        val bien = _estado.value.bienes.find { it.id == id } ?: return
        viewModelScope.launch {
            ejecutar {
                if (repositorio.eliminarBien(bien)) {
                    bienEliminadoPendiente = bien
                    canalEventos.send(EventoInventario.Snackbar("Se eliminó ${bien.nombre}.", "Deshacer"))
                }
            }
        }
    }

    fun deshacerEliminacion() {
        val bien = bienEliminadoPendiente ?: return
        bienEliminadoPendiente = null
        viewModelScope.launch {
            ejecutar {
                repositorio.restaurarBien(bien)
                canalEventos.send(EventoInventario.Snackbar("Se restauró ${bien.nombre}."))
            }
        }
    }

    fun finalizarVentanaDeshacer() {
        bienEliminadoPendiente = null
    }

    // ---------- Categorías ----------

    // IMPORTANTE: crea (id = 0) o edita una categoría. alTerminar se llama solo si se guardó.
    fun guardarCategoria(categoria: Categoria, alTerminar: () -> Unit = {}) {
        viewModelScope.launch {
            ejecutar {
                repositorio.categorias.guardar(categoria)
                val accion = if (categoria.id == 0) "registrada" else "actualizada"
                canalEventos.send(EventoInventario.Snackbar("Categoría ${categoria.nombre.trim()} $accion."))
                alTerminar()
            }
        }
    }

    fun eliminarCategoria(categoria: Categoria) {
        viewModelScope.launch {
            ejecutar {
                repositorio.categorias.eliminar(categoria)
                canalEventos.send(EventoInventario.Snackbar("Se eliminó la categoría ${categoria.nombre}."))
            }
        }
    }

    // ---------- Donantes ----------

    fun guardarDonante(donante: Donante, alTerminar: () -> Unit = {}) {
        viewModelScope.launch {
            ejecutar {
                repositorio.donantes.guardar(donante)
                val accion = if (donante.id == 0) "registrado" else "actualizado"
                canalEventos.send(EventoInventario.Snackbar("Donante ${donante.nombre.trim()} $accion."))
                alTerminar()
            }
        }
    }

    fun eliminarDonante(donante: Donante) {
        viewModelScope.launch {
            ejecutar {
                repositorio.donantes.eliminar(donante)
                canalEventos.send(EventoInventario.Snackbar("Se eliminó el donante ${donante.nombre}."))
            }
        }
    }

    // IMPORTANTE: manejo de errores en un solo lugar. Cada excepción se convierte en un
    // mensaje claro para el usuario en vez de cerrar la aplicación.
    private suspend fun ejecutar(accion: suspend () -> Unit) {
        try {
            accion()
        } catch (error: ValidacionException) {
            canalEventos.send(EventoInventario.Snackbar(error.message ?: "Revisa los datos ingresados."))
        } catch (error: RegistroNoEncontradoException) {
            canalEventos.send(EventoInventario.Snackbar(error.message ?: "El registro ya no existe."))
        } catch (error: SQLiteConstraintException) {
            canalEventos.send(EventoInventario.Snackbar("La base de datos rechazó el cambio porque hay datos relacionados."))
        } catch (error: Exception) {
            if (error is kotlinx.coroutines.CancellationException) throw error
            canalEventos.send(EventoInventario.Snackbar("No se pudo completar la operación. Inténtalo de nuevo."))
        }
    }

    private fun nombreCategoria(id: Int): String =
        _estado.value.categorias.find { it.categoria.id == id }?.categoria?.nombre.orEmpty()

    private fun nombreDonante(id: Int): String =
        _estado.value.donantes.find { it.donante.id == id }?.donante?.nombre.orEmpty()

    fun cerrarSesion() {
        trabajoCuentaRegresiva?.cancel()
        _estado.update { it.copy(correoError = "", segundosBloqueo = 0, mostrarMensaje = false) }
    }

    fun descartarMensaje() = _estado.update { it.copy(mostrarMensaje = false) }

    private fun mostrarResultado(bien: Bien, esRegistro: Boolean) {
        val titulo = when {
            bien.cantidad <= 3 -> "Advertencia: stock bajo"
            esRegistro -> "Bien registrado"
            else -> "Bien actualizado"
        }
        _estado.update {
            it.copy(
                tituloMensaje = titulo,
                contenidoMensaje = generarResumen(bien),
                mostrarMensaje = true,
            )
        }
    }

    companion object {
        // IMPORTANTE: crea el ViewModel con la base de datos, el repositorio y DataStore.
        fun factory(context: Context): ViewModelProvider.Factory =
            object : ViewModelProvider.Factory {
                @Suppress("UNCHECKED_CAST")
                override fun <T : ViewModel> create(modelClass: Class<T>): T {
                    val db = InventarioDatabase.obtener(context)
                    return InventarioViewModel(
                        repositorio = RepositorioInventario(db),
                        preferencias = PreferenciasUsuario(context.applicationContext),
                    ) as T
                }
            }
    }
}
