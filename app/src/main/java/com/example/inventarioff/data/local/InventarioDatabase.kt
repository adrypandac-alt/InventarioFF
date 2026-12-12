package com.example.inventarioff.data.local

// Autor: Adrian Carvajal
// Fecha de revisión: 06/12/2026
// Aplicación: InventarioFF
// Descripción: Base de datos Room de la aplicación.

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [BienEntity::class], version = 1, exportSchema = true)
abstract class InventarioDatabase : RoomDatabase() {
    abstract fun bienDao(): BienDao

    companion object {
        @Volatile
        private var instancia: InventarioDatabase? = null

        fun obtener(context: Context): InventarioDatabase = instancia ?: synchronized(this) {
            instancia ?: Room.databaseBuilder(
                context.applicationContext,
                InventarioDatabase::class.java,
                "inventarioff.db"
            ).build().also { instancia = it }
        }
    }
}
