package com.example.inventarioff.dao

// Autor: Adrián Carvajal
// Fecha: 12/12/2026
// Aplicación: InventarioFF
// Descripción: Consultas de Room para la tabla de categorías.

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Transaction
import androidx.room.Update
import com.example.inventarioff.entidades.Categoria
import com.example.inventarioff.relaciones.CategoriaConBienes
import kotlinx.coroutines.flow.Flow

// IMPORTANTE: DAO de categorías con su CRUD completo.
@Dao
interface CategoriaDao {
    @Insert
    suspend fun insertar(registro: Categoria): Long

    @Query("SELECT * FROM categorias ORDER BY nombre")
    fun listar(): Flow<List<Categoria>>

    // IMPORTANTE: lista cada categoría con sus bienes para mostrar cuántos tiene.
    @Transaction
    @Query("SELECT * FROM categorias ORDER BY nombre")
    fun listarConBienes(): Flow<List<CategoriaConBienes>>

    @Query("SELECT * FROM categorias WHERE id = :id")
    suspend fun buscar(id: Int): Categoria?

    // Sirve para avisar que el nombre ya existe sin importar mayúsculas.
    @Query("SELECT * FROM categorias WHERE LOWER(nombre) = LOWER(:nombre) AND id != :excepto LIMIT 1")
    suspend fun buscarPorNombre(nombre: String, excepto: Int): Categoria?

    @Update
    suspend fun actualizar(registro: Categoria): Int

    @Delete
    suspend fun eliminar(registro: Categoria): Int
}
