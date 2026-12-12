package com.example.inventarioff.BaseDatos

// Autor: Adrián Carvajal
// Fecha: 12/12/2026
// Aplicación: InventarioFF
// Descripción: Prueba de la migración 1 -> 2 con datos escritos como en la versión anterior.

import android.content.Context
import android.database.sqlite.SQLiteDatabase
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.inventarioff.repositorios.RepositorioInventario
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class MigracionTest {
    private val context = ApplicationProvider.getApplicationContext<Context>()
    private val nombreDb = "migracion-prueba.db"

    @After fun borrarBase() {
        context.deleteDatabase(nombreDb)
    }

    // IMPORTANTE: crea a mano una base versión 1 (categoría y donante como texto),
    // la abre con Room versión 2 y revisa que los bienes se conserven con sus relaciones.
    @Test fun migraBienesDeTextoATablasRelacionadas() = runBlocking {
        context.deleteDatabase(nombreDb)
        val archivo = context.getDatabasePath(nombreDb)
        archivo.parentFile?.mkdirs()
        SQLiteDatabase.openOrCreateDatabase(archivo, null).use { v1 ->
            v1.execSQL(
                "CREATE TABLE IF NOT EXISTS `bienes` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, " +
                    "`nombre` TEXT NOT NULL, `categoria` TEXT NOT NULL, `cantidad` INTEGER NOT NULL, " +
                    "`estado` TEXT NOT NULL, `donante` TEXT NOT NULL, `observaciones` TEXT NOT NULL)"
            )
            v1.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)")
            v1.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'ce7f6d434449799f51bda23c26df655f')")
            v1.execSQL("INSERT INTO bienes VALUES (3, 'Arroz', 'Alimentos', 10, 'Nuevo', 'Comunidad San Juan', '')")
            v1.execSQL("INSERT INTO bienes VALUES (4, 'Mantas', 'Ropa', 4, 'Bueno', 'Comunidad San Juan', '')")
            v1.execSQL("INSERT INTO bienes VALUES (5, 'Juguetes', 'Recreación', 6, 'Bueno', '', 'Sin donante')")
            v1.version = 1
        }

        val db = Room.databaseBuilder(context, InventarioDatabase::class.java, nombreDb)
            .addMigrations(InventarioDatabase.MIGRACION_1_2)
            .allowMainThreadQueries()
            .build()
        val bienes = RepositorioInventario(db).observarBienes().first()
        val categorias = db.categoriaDao().listar().first().map { it.nombre }
        val donantes = db.donanteDao().listar().first().map { it.nombre }
        db.close()

        // Se conservan los 3 bienes con el mismo id.
        assertEquals(listOf(5, 4, 3), bienes.map { it.id })
        // La categoría escrita a mano ("Recreación") también pasó a la tabla.
        assertTrue(categorias.containsAll(listOf("Ropa", "Alimentos", "Mobiliario", "Otros", "Recreación")))
        // El mismo donante repetido queda como un solo registro.
        assertEquals(1, donantes.count { it == "Comunidad San Juan" })
        assertEquals("Donante no registrado", bienes.first { it.id == 5 }.donante)
        assertEquals("Alimentos", bienes.first { it.id == 3 }.categoria)
    }
}
