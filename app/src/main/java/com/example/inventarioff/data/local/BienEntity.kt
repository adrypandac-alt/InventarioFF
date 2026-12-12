package com.example.inventarioff.data.local

// Autor: Adrian Carvajal
// Fecha de revisión: 06/12/2026
// Aplicación: InventarioFF
// Descripción: Tabla "bienes" de Room y su conversión al modelo Bien.

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.inventarioff.domain.model.Bien

@Entity(tableName = "bienes")
data class BienEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val nombre: String,
    val categoria: String,
    val cantidad: Int,
    val estado: String,
    val donante: String,
    val observaciones: String
) {
    fun aModelo(): Bien = Bien(
        id = id,
        codigo = formatoCodigoBien(id),
        nombre = nombre,
        categoria = categoria,
        cantidad = cantidad,
        estado = estado,
        donante = donante,
        observaciones = observaciones
    )

    companion object {
        fun desdeModelo(bien: Bien): BienEntity = BienEntity(
            id = bien.id,
            nombre = bien.nombre,
            categoria = bien.categoria,
            cantidad = bien.cantidad,
            estado = bien.estado,
            donante = bien.donante,
            observaciones = bien.observaciones
        )
    }
}

fun formatoCodigoBien(id: Int): String = "FF-${id.toString().padStart(4, '0')}"
