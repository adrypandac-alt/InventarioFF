package com.example.inventarioff.BaseDatos

// Autor: Adrián Carvajal
// Fecha de revisión: 12/12/2026
// Aplicación: InventarioFF
// Descripción: Pruebas instrumentadas de Room: CRUD, relaciones, RESTRICT y deshacer.

import android.content.Context
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.inventarioff.entidades.Categoria
import com.example.inventarioff.entidades.Donante
import com.example.inventarioff.poo.Bien
import com.example.inventarioff.poo.ValidacionException
import com.example.inventarioff.poo.formatoCodigoBien
import com.example.inventarioff.repositorios.RepositorioInventario
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class InventarioDatabaseTest {
    private val context = ApplicationProvider.getApplicationContext<Context>()
    private lateinit var db: InventarioDatabase
    private lateinit var repositorio: RepositorioInventario

    // IMPORTANTE: cada prueba usa una base en memoria, así no toca los datos reales de la app.
    @Before fun crearBase() {
        db = Room.inMemoryDatabaseBuilder(context, InventarioDatabase::class.java)
            .allowMainThreadQueries().build()
        repositorio = RepositorioInventario(db)
    }

    @After fun cerrarBase() {
        db.close()
    }

    private suspend fun prepararCatalogos(): Pair<Int, Int> {
        val categoriaId = db.categoriaDao().insertar(Categoria(nombre = "Alimentos")).toInt()
        val donanteId = db.donanteDao().insertar(Donante(nombre = "Comunidad San Juan", tipo = "Institución")).toInt()
        return categoriaId to donanteId
    }

    // Caso normal: el bien se guarda y se lee con el nombre de su categoría y su donante.
    @Test fun registraBienYLeeSusDatosRelacionados() = runBlocking {
        val (categoriaId, donanteId) = prepararCatalogos()
        repositorio.registrarBien(
            Bien(0, nombre = "Arroz", categoriaId = categoriaId, cantidad = 10, donanteId = donanteId)
        )
        val leido = repositorio.observarBienes().first().single()
        assertEquals("Alimentos", leido.categoria)
        assertEquals("Comunidad San Juan", leido.donante)
        assertEquals("Institución", leido.donanteTipo)
    }

    // Caso de error: RESTRICT no deja borrar una categoría que tiene bienes.
    @Test fun noEliminaCategoriaConBienes() = runBlocking {
        val (categoriaId, donanteId) = prepararCatalogos()
        repositorio.registrarBien(
            Bien(0, nombre = "Arroz", categoriaId = categoriaId, cantidad = 10, donanteId = donanteId)
        )
        val categoria = checkNotNull(db.categoriaDao().buscar(categoriaId))
        val error = runCatching { repositorio.categorias.eliminar(categoria) }.exceptionOrNull()
        assertTrue(error is ValidacionException)
        assertEquals(1, db.categoriaDao().listar().first().size)
    }

    // Caso de error: no se puede registrar un bien con un donante que no existe.
    @Test fun rechazaBienConDonanteInexistente() = runBlocking {
        val (categoriaId, _) = prepararCatalogos()
        val error = runCatching {
            repositorio.registrarBien(Bien(0, nombre = "Arroz", categoriaId = categoriaId, cantidad = 1, donanteId = 999))
        }.exceptionOrNull()
        assertTrue(error is ValidacionException)
    }

    // Caso límite: no se permiten dos categorías con el mismo nombre (sin importar mayúsculas).
    @Test fun rechazaCategoriaRepetida() = runBlocking {
        prepararCatalogos()
        val error = runCatching { repositorio.categorias.guardar(Categoria(nombre = "alimentos")) }.exceptionOrNull()
        assertTrue(error is ValidacionException)
    }

    // CRUD de donantes: crear, editar y eliminar cuando no tiene bienes.
    @Test fun crudCompletoDeDonante() = runBlocking {
        repositorio.donantes.guardar(Donante(nombre = "Ana López", telefono = "0991234567"))
        val creado = db.donanteDao().listar().first().single()
        repositorio.donantes.guardar(creado.copy(nombre = "Ana María López"))
        assertEquals("Ana María López", db.donanteDao().buscar(creado.id)?.nombre)
        repositorio.donantes.eliminar(creado)
        assertEquals(0, db.donanteDao().listar().first().size)
    }

    @Test fun eliminarYDeshacerRestauraElMismoCodigo() = runBlocking {
        val (categoriaId, donanteId) = prepararCatalogos()
        val guardado = repositorio.registrarBien(
            Bien(0, nombre = "Mantas", categoriaId = categoriaId, cantidad = 2, donanteId = donanteId)
        )
        assertTrue(repositorio.eliminarBien(guardado))
        assertEquals(emptyList<Bien>(), repositorio.observarBienes().first())

        repositorio.restaurarBien(guardado)
        val restaurado = repositorio.observarBienes().first().single()
        assertEquals(guardado.id, restaurado.id)
        assertEquals(formatoCodigoBien(guardado.id), restaurado.codigo)
    }
}
