package com.example.inventarioff.ui

// Autor: Adrian Carvajal
// Fecha de revisión: 06/12/2026
// Aplicación: InventarioFF
// Descripción: Estado de la app (StateFlow) y acciones de registro, edición, eliminación y deshacer.

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.inventarioff.data.BienRepository
import com.example.inventarioff.data.RoomBienRepository
import com.example.inventarioff.data.generarResumen
import com.example.inventarioff.data.local.InventarioDatabase
import com.example.inventarioff.domain.model.Bien
import com.example.inventarioff.domain.model.LoginAttemptPolicy
import com.example.inventarioff.domain.model.ResultadoAcceso
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class InventarioUiState(
    val bienes: List<Bien> = emptyList(),
    val tituloMensaje: String = "",
    val contenidoMensaje: String = "",
    val mostrarMensaje: Boolean = false,
    val correoError: String = "",
    val segundosBloqueo: Int = 0,
    val guardando: Boolean = false
)

sealed interface EventoInventario {
    data class Snackbar(val mensaje: String, val accion: String? = null) : EventoInventario
}

object CredencialesDemo {
    const val CORREO = "demo@fundacion.org"
    const val CONTRASENA = "Inventario123"
}

class InventarioViewModel(
    private val repositorio: BienRepository,
    private val politicaAcceso: LoginAttemptPolicy = LoginAttemptPolicy(
        CredencialesDemo.CORREO,
        CredencialesDemo.CONTRASENA
    ),
    private val reloj: () -> Long = System::currentTimeMillis
) : ViewModel() {
    private val _estado = MutableStateFlow(InventarioUiState())
    val estado: StateFlow<InventarioUiState> = _estado.asStateFlow()

    private val canalEventos = Channel<EventoInventario>(Channel.BUFFERED)
    val eventos = canalEventos.receiveAsFlow()

    private var bienEliminadoPendiente: Bien? = null
    private var trabajoCuentaRegresiva: kotlinx.coroutines.Job? = null

    init {
        viewModelScope.launch {
            repositorio.observarBienes().collect { bienes ->
                _estado.update { it.copy(bienes = bienes) }
            }
        }
    }

    fun autenticar(correo: String, contrasena: String): ResultadoAcceso {
        val resultado = politicaAcceso.autenticar(correo, contrasena, reloj())
        when (resultado) {
            ResultadoAcceso.Autorizado -> {
                trabajoCuentaRegresiva?.cancel()
                _estado.update { it.copy(correoError = "", segundosBloqueo = 0) }
            }
            is ResultadoAcceso.Denegado -> _estado.update {
                it.copy(
                    correoError = "Correo o contraseña incorrectos. Intentos restantes: ${resultado.intentosRestantes}.",
                    segundosBloqueo = 0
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

    fun registrar(
        nombre: String,
        categoria: String,
        cantidad: Int,
        estado: String,
        donante: String,
        observaciones: String
    ) {
        viewModelScope.launch {
            _estado.update { it.copy(guardando = true) }
            runCatching {
                repositorio.registrar(
                    Bien(
                        id = 0,
                        nombre = nombre,
                        categoria = categoria,
                        cantidad = cantidad,
                        estado = estado,
                        donante = donante,
                        observaciones = observaciones
                    )
                )
            }.onSuccess { bien ->
                mostrarResultado(bien, esRegistro = true)
            }.onFailure {
                canalEventos.send(EventoInventario.Snackbar("No se pudo guardar el bien. Inténtalo de nuevo."))
            }
            _estado.update { it.copy(guardando = false) }
        }
    }

    fun actualizar(bien: Bien) {
        viewModelScope.launch {
            val actualizado = repositorio.actualizar(bien)
            if (actualizado) mostrarResultado(bien, esRegistro = false)
            else canalEventos.send(EventoInventario.Snackbar("No se encontró el bien que intentas actualizar."))
        }
    }

    fun eliminar(id: Int) {
        viewModelScope.launch {
            val eliminado = repositorio.eliminar(id) ?: return@launch
            bienEliminadoPendiente = eliminado
            canalEventos.send(EventoInventario.Snackbar("Se eliminó ${eliminado.nombre}.", "Deshacer"))
        }
    }

    fun deshacerEliminacion() {
        val bien = bienEliminadoPendiente ?: return
        bienEliminadoPendiente = null
        viewModelScope.launch {
            repositorio.restaurar(bien)
            canalEventos.send(EventoInventario.Snackbar("Se restauró ${bien.nombre}."))
        }
    }

    fun finalizarVentanaDeshacer() {
        bienEliminadoPendiente = null
    }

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
                mostrarMensaje = true
            )
        }
    }

    companion object {
        fun factory(context: Context): ViewModelProvider.Factory =
            object : ViewModelProvider.Factory {
                @Suppress("UNCHECKED_CAST")
                override fun <T : ViewModel> create(modelClass: Class<T>): T {
                    val dao = InventarioDatabase.obtener(context).bienDao()
                    return InventarioViewModel(RoomBienRepository(dao)) as T
                }
            }
    }
}
