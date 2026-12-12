package com.example.inventarioff.repositorios

// Autor: Adrián Carvajal
// Fecha: 12/12/2026
// Aplicación: InventarioFF
// Descripción: Repositorio que conecta el ViewModel con las tablas de Room.

import androidx.room.withTransaction
import com.example.inventarioff.BaseDatos.InventarioDatabase
import com.example.inventarioff.entidades.BienEntity
import com.example.inventarioff.entidades.Categoria
import com.example.inventarioff.entidades.Donante
import com.example.inventarioff.poo.Bien
import com.example.inventarioff.poo.RegistroNoEncontradoException
import com.example.inventarioff.poo.ValidacionException
import com.example.inventarioff.poo.formatoCodigoBien
import com.example.inventarioff.poo.validarCategoria
import com.example.inventarioff.poo.validarDonante
import com.example.inventarioff.relaciones.BienConDetalle
import com.example.inventarioff.relaciones.CategoriaConBienes
import com.example.inventarioff.relaciones.DonanteConBienes
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

// IMPORTANTE: única puerta de entrada a los datos. El ViewModel no usa los DAO directamente.
class RepositorioInventario(private val db: InventarioDatabase) {
    private val b = db.bienDao()
    private val c = db.categoriaDao()
    private val d = db.donanteDao()

    // IMPORTANTE: CRUD de categorías y donantes usando el repositorio genérico.
    val categorias: Repositorio<Categoria> = RepositorioTabla(
        fuenteListado = c::listar,
        accionGuardar = { registro -> guardar(registro) },
        accionEliminar = { registro -> eliminar(registro) },
    )

    val donantes: Repositorio<Donante> = RepositorioTabla(
        fuenteListado = d::listar,
        accionGuardar = { registro -> guardar(registro) },
        accionEliminar = { registro -> eliminar(registro) },
    )

    // IMPORTANTE: los bienes ya llegan con su categoría y su donante (relación de las tres tablas).
    fun observarBienes(): Flow<List<Bien>> =
        b.listarConDetalle().map { lista -> lista.map(BienConDetalle::aModelo) }

    fun observarCategorias(): Flow<List<CategoriaConBienes>> = c.listarConBienes()

    fun observarDonantes(): Flow<List<DonanteConBienes>> = d.listarConBienes()

    // IMPORTANTE: guarda un bien nuevo. Dentro de una transacción revisa que la categoría
    // y el donante existan antes de insertar.
    suspend fun registrarBien(bien: Bien): Bien = db.withTransaction {
        verificarRelaciones(bien)
        val id = b.insertar(BienEntity.desdeModelo(bien.copy(id = 0))).toInt()
        bien.copy(id = id, codigo = formatoCodigoBien(id))
    }

    suspend fun actualizarBien(bien: Bien): Boolean = db.withTransaction {
        verificarRelaciones(bien)
        b.actualizar(BienEntity.desdeModelo(bien)) == 1
    }

    suspend fun eliminarBien(bien: Bien): Boolean {
        val registro = b.buscar(bien.id) ?: return false
        return b.eliminar(registro) == 1
    }

    suspend fun restaurarBien(bien: Bien) {
        b.restaurar(BienEntity.desdeModelo(bien))
    }

    private suspend fun verificarRelaciones(bien: Bien) {
        if (c.buscar(bien.categoriaId) == null) {
            throw ValidacionException("La categoría seleccionada ya no existe.")
        }
        if (d.buscar(bien.donanteId) == null) {
            throw ValidacionException("El donante seleccionado ya no existe.")
        }
    }

    // IMPORTANTE: guarda o edita una categoría (id = 0 es nueva) y evita nombres repetidos.
    suspend fun guardar(registro: Categoria) {
        val errores = validarCategoria(registro.nombre, registro.descripcion.orEmpty())
        if (!errores.esValido()) {
            throw ValidacionException(errores.nombre.ifEmpty { errores.descripcion })
        }
        val limpio = registro.copy(
            nombre = registro.nombre.trim(),
            descripcion = registro.descripcion?.trim()?.ifBlank { null },
        )
        if (c.buscarPorNombre(limpio.nombre, limpio.id) != null) {
            throw ValidacionException("Ya existe una categoría llamada ${limpio.nombre}.")
        }
        if (limpio.id == 0) c.insertar(limpio) else verificar(c.actualizar(limpio))
    }

    // IMPORTANTE: no deja borrar una categoría que todavía tiene bienes.
    suspend fun eliminar(registro: Categoria) {
        val total = b.contarPorCategoria(registro.id)
        if (total > 0) {
            throw ValidacionException("No se puede eliminar ${registro.nombre}: tiene $total bienes registrados.")
        }
        verificar(c.eliminar(registro))
    }

    suspend fun guardar(registro: Donante) {
        val errores = validarDonante(
            registro.nombre,
            registro.tipo,
            registro.telefono.orEmpty(),
            registro.correo.orEmpty(),
        )
        if (!errores.esValido()) {
            val mensaje = listOf(errores.nombre, errores.tipo, errores.telefono, errores.correo)
                .first { it.isNotEmpty() }
            throw ValidacionException(mensaje)
        }
        val limpio = registro.copy(
            nombre = registro.nombre.trim(),
            telefono = registro.telefono?.trim()?.ifBlank { null },
            correo = registro.correo?.trim()?.ifBlank { null },
        )
        if (limpio.id == 0) d.insertar(limpio) else verificar(d.actualizar(limpio))
    }

    // IMPORTANTE: no deja borrar un donante que todavía tiene bienes.
    suspend fun eliminar(registro: Donante) {
        val total = b.contarPorDonante(registro.id)
        if (total > 0) {
            throw ValidacionException("No se puede eliminar ${registro.nombre}: tiene $total bienes registrados.")
        }
        verificar(d.eliminar(registro))
    }

    // Si Room no cambió ninguna fila es porque el registro ya no existe.
    private fun verificar(filas: Int) {
        if (filas == 0) throw RegistroNoEncontradoException("El registro ya no existe.")
    }
}
