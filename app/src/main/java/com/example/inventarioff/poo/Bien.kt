package com.example.inventarioff.poo

// Autor: Adrián Carvajal
// Fecha de revisión: 12/12/2026
// Aplicación: InventarioFF
// Descripción: Datos de un bien donado tal como los muestran las pantallas.

// IMPORTANTE: modelo que usa la interfaz. Junta el bien con el nombre de su categoría
// y de su donante para no consultar la base de datos desde cada pantalla.
data class Bien(
    val id: Int,
    val codigo: String = "",
    val nombre: String,
    val categoriaId: Int = 0,
    val categoria: String = "",
    val cantidad: Int,
    val estado: String = "Bueno",
    val donanteId: Int = 0,
    val donante: String = "",
    val observaciones: String = "",
    val categoriaDescripcion: String = "",
    val donanteTipo: String = "",
    val donanteContacto: String = "",
)

// IMPORTANTE: código visible del bien. Se arma con el id: 7 -> FF-0007.
fun formatoCodigoBien(id: Int): String = "FF-${id.toString().padStart(4, '0')}"
