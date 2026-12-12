package com.example.inventarioff.data

// Autor: Adrian Carvajal
// Fecha de revisión: 06/12/2026
// Aplicación: InventarioFF
// Descripción: Pruebas unitarias del formato del código FF-0000.

import com.example.inventarioff.data.local.formatoCodigoBien
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotEquals
import org.junit.Test

class CodigoBienTest {
    @Test fun codigoSigueElFormatoFfCuatroDigitos() {
        assertEquals("FF-0001", formatoCodigoBien(1))
        assertEquals("FF-0123", formatoCodigoBien(123))
    }

    @Test fun idsDiferentesGeneranCodigosNoRepetidos() {
        assertNotEquals(formatoCodigoBien(1), formatoCodigoBien(2))
    }
}
