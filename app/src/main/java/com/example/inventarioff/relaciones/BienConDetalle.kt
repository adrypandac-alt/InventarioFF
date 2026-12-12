package com.example.inventarioff.relaciones

// Autor: Adrián Carvajal
// Fecha: 12/12/2026
// Aplicación: InventarioFF
// Descripción: Clases de relación para leer las tablas unidas.

import androidx.room.Embedded
import androidx.room.Relation
import com.example.inventarioff.entidades.BienEntity
import com.example.inventarioff.entidades.Categoria
import com.example.inventarioff.entidades.Donante
import com.example.inventarioff.poo.Bien
import com.example.inventarioff.poo.formatoCodigoBien

// IMPORTANTE: relación bien–categoría–donante. Room trae el bien junto con su categoría y su donante.
data class BienConDetalle(
    @Embedded val bien: BienEntity,
    @Relation(parentColumn = "categoriaId", entityColumn = "id")
    val categoria: Categoria?,
    @Relation(parentColumn = "donanteId", entityColumn = "id")
    val donante: Donante?,
) {
    // IMPORTANTE: arma el modelo que muestran las pantallas con los datos de las tres tablas.
    fun aModelo(): Bien = Bien(
        id = bien.id,
        codigo = formatoCodigoBien(bien.id),
        nombre = bien.nombre,
        categoriaId = bien.categoriaId,
        categoria = categoria?.nombre.orEmpty(),
        cantidad = bien.cantidad,
        estado = bien.estado,
        donanteId = bien.donanteId,
        donante = donante?.nombre.orEmpty(),
        observaciones = bien.observaciones,
        categoriaDescripcion = categoria?.descripcion.orEmpty(),
        donanteTipo = donante?.tipo.orEmpty(),
        donanteContacto = listOfNotNull(
            donante?.telefono?.takeIf { it.isNotBlank() },
            donante?.correo?.takeIf { it.isNotBlank() },
        ).joinToString(" · "),
    )
}

// IMPORTANTE: relación 1:N. Una categoría con la lista de sus bienes.
data class CategoriaConBienes(
    @Embedded val categoria: Categoria,
    @Relation(parentColumn = "id", entityColumn = "categoriaId")
    val bienes: List<BienEntity>,
)

// IMPORTANTE: relación 1:N. Un donante con la lista de bienes que entregó.
data class DonanteConBienes(
    @Embedded val donante: Donante,
    @Relation(parentColumn = "id", entityColumn = "donanteId")
    val bienes: List<BienEntity>,
)
