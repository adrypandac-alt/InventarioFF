package com.example.inventarioff.data

// Autor: Adrian Carvajal
// Fecha de revisión: 06/12/2026
// Aplicación: InventarioFF
// Descripción: Pruebas instrumentadas de Room: persistencia y deshacer eliminación.

import android.content.Context
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.inventarioff.data.local.BienEntity
import com.example.inventarioff.data.local.InventarioDatabase
import com.example.inventarioff.data.local.formatoCodigoBien
import com.example.inventarioff.domain.model.Bien
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class InventarioDatabaseTest {
    private val context = ApplicationProvider.getApplicationContext<Context>()
    private val nombreDb = "inventarioff-persistence-test.db"
    private var db: InventarioDatabase? = null

    @After fun limpiarBaseTemporal() {
        db?.close()
        db = null
        context.deleteDatabase(nombreDb)
    }

    @Test fun registroSobreviveAlCerrarYReabrirBase() = runBlocking {
        db = Room.databaseBuilder(context, InventarioDatabase::class.java, nombreDb)
            .allowMainThreadQueries().build()
        db!!.bienDao().insertar(BienEntity(
            nombre = "Bien persistente", categoria = "Otros", cantidad = 1,
            estado = "Bueno", donante = "Prueba", observaciones = "Verificación Room"
        ))
        assertEquals(1, db!!.bienDao().observarTodos().first().size)

        db!!.close()
        db = Room.databaseBuilder(context, InventarioDatabase::class.java, nombreDb)
            .allowMainThreadQueries().build()
        val restaurado = db!!.bienDao().observarTodos().first().single()
        assertNotNull(restaurado)
        assertEquals("Bien persistente", restaurado.nombre)
        assertEquals(1, restaurado.cantidad)
    }

    @Test fun eliminarYDeshacerRestauraElMismoRegistroYCodigo() = runBlocking {
        db = Room.databaseBuilder(context, InventarioDatabase::class.java, nombreDb)
            .allowMainThreadQueries().build()
        val repositorio = RoomBienRepository(db!!.bienDao())
        val guardado = repositorio.registrar(
            Bien(0, nombre = "Bien de deshacer", categoria = "Otros", cantidad = 2,
                estado = "Bueno", donante = "Prueba", observaciones = "")
        )
        val borrado = repositorio.eliminar(guardado.id)
        assertEquals(guardado.codigo, borrado?.codigo)
        assertEquals(emptyList<Bien>(), repositorio.observarBienes().first())

        repositorio.restaurar(checkNotNull(borrado))
        val restaurado = repositorio.observarBienes().first().single()
        assertEquals(guardado.id, restaurado.id)
        assertEquals(formatoCodigoBien(guardado.id), restaurado.codigo)
    }
}
