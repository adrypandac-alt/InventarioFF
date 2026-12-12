package com.example.inventarioff.data

// Autor: Adrian Carvajal
// Fecha de revisión: 06/12/2026
// Aplicación: InventarioFF
// Descripción: Pruebas unitarias de la búsqueda y el filtro por categoría.

import com.example.inventarioff.domain.model.Bien
import org.junit.Assert.assertEquals
import org.junit.Test

class FiltroBienesTest {
    private val bienes = listOf(
        Bien(1, "FF-0001", "Mantas", "Ropa", 2, "Bueno", "Fundación", ""),
        Bien(2, "FF-0002", "Arroz", "Alimentos", 5, "Nuevo", "Comunidad", "")
    )

    @Test fun buscaNombreSinDistinguirMayusculas() {
        assertEquals(listOf(bienes[0]), filtrarBienes(bienes, "mAnTaS", null))
    }

    @Test fun buscaPorCodigoSinDistinguirMayusculas() {
        assertEquals(listOf(bienes[1]), filtrarBienes(bienes, "ff-0002", null))
    }

    @Test fun combinaTextoConFiltroDeCategoria() {
        assertEquals(listOf(bienes[0]), filtrarBienes(bienes, "ff-", "Ropa"))
        assertEquals(emptyList<Bien>(), filtrarBienes(bienes, "arroz", "Ropa"))
    }
}
