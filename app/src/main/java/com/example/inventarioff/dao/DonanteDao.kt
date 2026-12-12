package com.example.inventarioff.dao

// Autor: Adrián Carvajal
// Fecha: 12/12/2026
// Aplicación: InventarioFF
// Descripción: Consultas de Room para la tabla de donantes.

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Transaction
import androidx.room.Update
import com.example.inventarioff.entidades.Donante
import com.example.inventarioff.relaciones.DonanteConBienes
import kotlinx.coroutines.flow.Flow

// IMPORTANTE: DAO de donantes con su CRUD completo.
@Dao
interface DonanteDao {
    @Insert
    suspend fun insertar(registro: Donante): Long

    @Query("SELECT * FROM donantes ORDER BY nombre")
    fun listar(): Flow<List<Donante>>

    // IMPORTANTE: lista cada donante con los bienes que entregó.
    @Transaction
    @Query("SELECT * FROM donantes ORDER BY nombre")
    fun listarConBienes(): Flow<List<DonanteConBienes>>

    @Query("SELECT * FROM donantes WHERE id = :id")
    suspend fun buscar(id: Int): Donante?

    @Update
    suspend fun actualizar(registro: Donante): Int

    @Delete
    suspend fun eliminar(registro: Donante): Int
}
