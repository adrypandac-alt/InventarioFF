package com.example.inventarioff.entidades

// Autor: Adrián Carvajal
// Fecha: 12/12/2026
// Aplicación: InventarioFF
// Descripción: Tabla "bienes" de Room con sus claves foráneas.

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey
import com.example.inventarioff.poo.Bien

// IMPORTANTE: entidad Bien. Guarda el id de la categoría y del donante en lugar del texto.
// RESTRICT impide borrar una categoría o un donante que todavía tiene bienes.
@Entity(
    tableName = "bienes",
    foreignKeys = [
        ForeignKey(
            entity = Categoria::class,
            parentColumns = ["id"],
            childColumns = ["categoriaId"],
            onDelete = ForeignKey.RESTRICT,
        ),
        ForeignKey(
            entity = Donante::class,
            parentColumns = ["id"],
            childColumns = ["donanteId"],
            onDelete = ForeignKey.RESTRICT,
        ),
    ],
    indices = [
        Index(value = ["categoriaId"]),
        Index(value = ["donanteId"]),
    ],
)
data class BienEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val nombre: String,
    val cantidad: Int,
    val estado: String,
    val observaciones: String,
    val categoriaId: Int,
    val donanteId: Int,
) {
    companion object {
        // IMPORTANTE: pasa el bien que usa la pantalla a la fila que se guarda en la tabla.
        fun desdeModelo(bien: Bien): BienEntity = BienEntity(
            id = bien.id,
            nombre = bien.nombre,
            cantidad = bien.cantidad,
            estado = bien.estado,
            observaciones = bien.observaciones,
            categoriaId = bien.categoriaId,
            donanteId = bien.donanteId,
        )
    }
}
