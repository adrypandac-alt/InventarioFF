package com.example.inventarioff.dao

// Autor: Adrián Carvajal
// Fecha: 12/12/2026
// Aplicación: InventarioFF
// Descripción: Consultas de Room para la tabla de bienes.

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import androidx.room.Update
import com.example.inventarioff.entidades.BienEntity
import com.example.inventarioff.relaciones.BienConDetalle
import kotlinx.coroutines.flow.Flow

// IMPORTANTE: DAO de bienes. Aquí están las operaciones CRUD (insertar, consultar, actualizar, eliminar).
@Dao
interface BienDao {
    // IMPORTANTE: Create. Devuelve el id generado para armar el código FF-0000.
    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insertar(registro: BienEntity): Long

    // Vuelve a guardar un bien eliminado cuando se pulsa "Deshacer".
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun restaurar(registro: BienEntity)

    // IMPORTANTE: Read. El Flow avisa a la pantalla cada vez que cambia la tabla.
    @Transaction
    @Query("SELECT * FROM bienes ORDER BY id DESC")
    fun listarConDetalle(): Flow<List<BienConDetalle>>

    @Query("SELECT * FROM bienes WHERE id = :id LIMIT 1")
    suspend fun buscar(id: Int): BienEntity?

    // IMPORTANTE: Update. Devuelve cuántas filas cambió (1 si el bien existía).
    @Update
    suspend fun actualizar(registro: BienEntity): Int

    // IMPORTANTE: Delete. Devuelve cuántas filas borró.
    @Delete
    suspend fun eliminar(registro: BienEntity): Int

    // Cuentan los bienes ligados antes de borrar una categoría o un donante.
    @Query("SELECT COUNT(*) FROM bienes WHERE categoriaId = :categoriaId")
    suspend fun contarPorCategoria(categoriaId: Int): Int

    @Query("SELECT COUNT(*) FROM bienes WHERE donanteId = :donanteId")
    suspend fun contarPorDonante(donanteId: Int): Int
}
