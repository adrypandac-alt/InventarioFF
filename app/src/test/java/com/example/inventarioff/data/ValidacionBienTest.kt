package com.example.inventarioff.data

// Autor: Adrian Carvajal
// Fecha de revisión: 06/12/2026
// Aplicación: InventarioFF
// Descripción: Pruebas unitarias de las reglas de validación (casos normal, límite y erróneo).

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class ValidacionBienTest {
    @Test fun formularioVacioMuestraErroresObligatorios() {
        val errores = validarBien("", "", "", "")
        assertFalse(errores.esValido())
        assertTrue(errores.nombre.isNotBlank())
        assertTrue(errores.categoria.isNotBlank())
        assertTrue(errores.cantidad.isNotBlank())
        assertTrue(errores.donante.isNotBlank())
    }

    @Test fun aceptaCantidadMinimaYMaxima() {
        assertTrue(validarBien("Manta", "Ropa", "1", "Donante").esValido())
        assertTrue(validarBien("Manta", "Ropa", "9999", "Donante").esValido())
    }

    @Test fun rechazaCantidadCeroNegativaYFueraDelLimite() {
        listOf("0", "-1", "10000", "2147483648", "1.5", "abc").forEach { valor ->
            assertTrue("Debe rechazarse $valor", validarBien("Manta", "Ropa", valor, "Donante").cantidad.isNotBlank())
        }
    }

    @Test fun limitaNombreDonanteYObservaciones() {
        assertTrue(validarBien("n".repeat(51), "Ropa", "1", "Donante").nombre.isNotBlank())
        assertTrue(validarBien("Manta", "Ropa", "1", "d".repeat(61)).donante.isNotBlank())
        assertTrue(validarBien("Manta", "Ropa", "1", "Donante", "o".repeat(301)).observaciones.isNotBlank())
    }

    @Test fun nombreDebeTenerEntreTresYCincuentaCaracteres() {
        assertTrue(validarBien("AB", "Ropa", "1", "Donante").nombre.isNotBlank())
        assertTrue(validarBien("ABC", "Ropa", "1", "Donante").esValido())
        assertTrue(validarBien("n".repeat(50), "Ropa", "1", "Donante").esValido())
    }

    @Test fun aceptaDonanteEnElLimiteDeSesentaCaracteres() {
        assertTrue(validarBien("Manta", "Ropa", "1", "d".repeat(60)).esValido())
    }

    @Test fun categoriaDebeEstarEnCatalogo() {
        assertTrue(validarBien("Manta", "Desconocida", "1", "Donante").categoria.isNotBlank())
        assertTrue(validarBien("Manta", "Ropa", "1", "Donante").esValido())
    }
}
