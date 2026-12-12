package com.example.inventarioff.domain.model

// Autor: Adrian Carvajal
// Fecha de revisión: 06/12/2026
// Aplicación: InventarioFF
// Descripción: Pruebas unitarias del bloqueo por intentos fallidos.

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class LoginAttemptPolicyTest {
    private fun policy() = LoginAttemptPolicy("demo@example.org", "clave-demo")

    @Test fun credencialCorrectaAutoriza() {
        assertEquals(ResultadoAcceso.Autorizado, policy().autenticar("DEMO@example.org", "clave-demo", 1_000L))
    }

    @Test fun bloqueaAlTercerIntentoPorTreintaSegundos() {
        val policy = policy()
        assertEquals(ResultadoAcceso.Denegado(2), policy.autenticar("x", "x", 1_000L))
        assertEquals(ResultadoAcceso.Denegado(1), policy.autenticar("x", "x", 2_000L))
        assertEquals(ResultadoAcceso.Bloqueado(30), policy.autenticar("x", "x", 3_000L))
        assertTrue(policy.segundosBloqueo(32_999L) > 0)
        assertEquals(0, policy.segundosBloqueo(33_000L))
    }

    @Test fun rechazaIntentoDuranteBloqueoSinReiniciarTiempo() {
        val policy = policy()
        repeat(3) { policy.autenticar("x", "x", 10_000L + it) }
        assertEquals(ResultadoAcceso.Bloqueado(30), policy.autenticar("demo@example.org", "clave-demo", 10_100L))
    }

    @Test fun exitoReiniciaIntentosPrevios() {
        val policy = policy()
        policy.autenticar("x", "x", 1_000L)
        assertEquals(ResultadoAcceso.Autorizado, policy.autenticar("demo@example.org", "clave-demo", 2_000L))
        assertEquals(ResultadoAcceso.Denegado(2), policy.autenticar("x", "x", 3_000L))
    }
}
