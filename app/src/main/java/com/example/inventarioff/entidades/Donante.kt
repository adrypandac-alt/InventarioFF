package com.example.inventarioff.entidades

// Autor: Adrián Carvajal
// Fecha: 12/12/2026
// Aplicación: InventarioFF
// Descripción: Tabla "donantes" de Room.

import androidx.room.Entity
import androidx.room.PrimaryKey

// IMPORTANTE: entidad Donante. Una persona, empresa o institución puede donar muchos bienes (1:N).
// Teléfono y correo son opcionales porque no siempre se tiene ese dato.
@Entity(tableName = "donantes")
data class Donante(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val nombre: String,
    val tipo: String = "Persona",
    val telefono: String? = null,
    val correo: String? = null,
)
