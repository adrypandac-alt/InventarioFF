package com.example.inventarioff.poo

// Autor: Adrián Carvajal
// Fecha de revisión: 12/12/2026
// Aplicación: InventarioFF
// Descripción: Pruebas unitarias de la validación del bien (casos normal, límite y erróneo).

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class ValidacionBienTest {
    @Test fun formularioVacioMuestraErroresObligatorios() {
        val errores = validarBien("", null, "", null)
        assertFalse(errores.esValido())
        assertTrue(errores.nombre.isNotBlank())
        assertTrue(errores.categoria.isNotBlank())
        assertTrue(errores.cantidad.isNotBlank())
        assertTrue(errores.donante.isNotBlank())
    }

    @Test fun aceptaCantidadMinimaYMaxima() {
        assertTrue(validarBien("Manta", 1, "1", 1).esValido())
        assertTrue(validarBien("Manta", 1, "9999", 1).esValido())
    }

    @Test fun rechazaCantidadCeroNegativaYFueraDelLimite() {
        listOf("0", "-1", "10000", "2147483648", "1.5", "abc").forEach { valor ->
            assertTrue("Debe rechazarse $valor", validarBien("Manta", 1, valor, 1).cantidad.isNotBlank())
        }
    }

    @Test fun limitaNombreYObservaciones() {
        assertTrue(validarBien("n".repeat(51), 1, "1", 1).nombre.isNotBlank())
        assertTrue(validarBien("Manta", 1, "1", 1, "o".repeat(301)).observaciones.isNotBlank())
    }

    @Test fun nombreDebeTenerEntreTresYCincuentaCaracteres() {
        assertTrue(validarBien("AB", 1, "1", 1).nombre.isNotBlank())
        assertTrue(validarBien("ABC", 1, "1", 1).esValido())
        assertTrue(validarBien("n".repeat(50), 1, "1", 1).esValido())
    }

    // Sin categoría o sin donante seleccionado (id 0) el formulario no se guarda.
    @Test fun exigeCategoriaYDonanteSeleccionados() {
        assertTrue(validarBien("Manta", 0, "1", 1).categoria.isNotBlank())
        assertTrue(validarBien("Manta", 1, "1", 0).donante.isNotBlank())
    }
}
