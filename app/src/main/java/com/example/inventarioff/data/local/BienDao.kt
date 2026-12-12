package com.example.inventarioff.data.local

// Autor: Adrian Carvajal
// Fecha de revisión: 06/12/2026
// Aplicación: InventarioFF
// Descripción: Consultas de Room para insertar, leer, editar y eliminar bienes.

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface BienDao {
    @Query("SELECT * FROM bienes ORDER BY id DESC")
    fun observarTodos(): Flow<List<BienEntity>>

    @Query("SELECT * FROM bienes WHERE id = :id LIMIT 1")
    suspend fun obtenerPorId(id: Int): BienEntity?

    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insertar(bien: BienEntity): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun restaurar(bien: BienEntity)

    @Update
    suspend fun actualizar(bien: BienEntity): Int

    @Delete
    suspend fun eliminar(bien: BienEntity): Int
}
