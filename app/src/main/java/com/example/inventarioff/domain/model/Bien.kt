package com.example.inventarioff.domain.model

// Autor: Adrian Carvajal
// Fecha de revisión: 19/11/2026
// Aplicación: InventarioFF
// Descripción: Datos de un bien donado a la fundación.

data class Bien(
    val id: Int,
    val codigo: String = "",
    val nombre: String,
    val categoria: String,
    val cantidad: Int,
    val estado: String = "Bueno",
    val donante: String,
    val observaciones: String = ""
)
