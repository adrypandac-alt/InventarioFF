package com.example.inventarioff.poo

// Autor: Adrián Carvajal
// Fecha de revisión: 12/12/2026
// Aplicación: InventarioFF
// Descripción: Pruebas unitarias de la búsqueda y el filtro por categoría.

import org.junit.Assert.assertEquals
import org.junit.Test

class FiltroBienesTest {
    private val bienes = listOf(
        Bien(id = 1, codigo = "FF-0001", nombre = "Mantas", categoriaId = 1, categoria = "Ropa", cantidad = 2, donanteId = 1, donante = "Fundación"),
        Bien(id = 2, codigo = "FF-0002", nombre = "Arroz", categoriaId = 2, categoria = "Alimentos", cantidad = 5, donanteId = 2, donante = "Comunidad")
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
