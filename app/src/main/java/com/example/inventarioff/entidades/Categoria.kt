package com.example.inventarioff.entidades

// Autor: Adrián Carvajal
// Fecha: 12/12/2026
// Aplicación: InventarioFF
// Descripción: Tabla "categorias" de Room.

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

// IMPORTANTE: entidad Categoria. Cada bien pertenece a una categoría (relación 1:N).
// El índice único evita registrar dos categorías con el mismo nombre.
@Entity(
    tableName = "categorias",
    indices = [Index(value = ["nombre"], unique = true)],
)
data class Categoria(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val nombre: String,
    val descripcion: String? = null,
)
