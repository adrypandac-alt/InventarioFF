package com.example.inventarioff.poo

// Autor: Adrián Carvajal
// Fecha: 12/12/2026
// Aplicación: InventarioFF
// Descripción: Pruebas unitarias de la validación de categorías y donantes.

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class ValidacionCatalogoTest {
    @Test fun categoriaNormalEsValida() {
        assertTrue(validarCategoria("Higiene", "Jabones y pasta dental").esValido())
    }

    // Límites del nombre: 3 y 30 caracteres.
    @Test fun nombreDeCategoriaRespetaLimites() {
        assertFalse(validarCategoria("Ab", "").esValido())
        assertTrue(validarCategoria("Abc", "").esValido())
        assertTrue(validarCategoria("c".repeat(30), "").esValido())
        assertFalse(validarCategoria("c".repeat(31), "").esValido())
    }

    @Test fun categoriaVaciaSeRechaza() {
        assertTrue(validarCategoria("   ", "").nombre.isNotBlank())
    }

    @Test fun donanteNormalYDatosOpcionales() {
        assertTrue(validarDonante("Comunidad San Juan", "Institución", "", "").esValido())
        assertTrue(validarDonante("Ana López", "Persona", "0991234567", "ana@correo.com").esValido())
    }

    @Test fun donanteRechazaTelefonoYCorreoMalEscritos() {
        assertTrue(validarDonante("Ana López", "Persona", "12ab", "").telefono.isNotBlank())
        assertTrue(validarDonante("Ana López", "Persona", "", "ana@").correo.isNotBlank())
    }

    @Test fun donanteRechazaTipoFueraDeLista() {
        assertTrue(validarDonante("Ana López", "Otro", "", "").tipo.isNotBlank())
    }

    @Test fun validarTextoLanzaExcepcionConCampoVacio() {
        val error = runCatching { validarTexto("", "nombre") }.exceptionOrNull()
        assertTrue(error is ValidacionException)
    }
}
