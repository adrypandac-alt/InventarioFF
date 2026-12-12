package com.example.inventarioff.domain.model

// Autor: Adrian Carvajal
// Fecha de revisión: 06/12/2026
// Aplicación: InventarioFF
// Descripción: Regla de acceso: tres intentos fallidos bloquean el login 30 segundos.

/** Regla local de acceso de demostración; no reemplaza autenticación de servidor. */
class LoginAttemptPolicy(
    private val correoValido: String,
    private val contrasenaValida: String,
    private val maxIntentos: Int = 3,
    private val duracionBloqueoMs: Long = 30_000L
) {
    private var intentosFallidos = 0
    private var bloqueadoHastaMs = 0L

    fun autenticar(correo: String, contrasena: String, ahoraMs: Long): ResultadoAcceso {
        val segundosRestantes = segundosBloqueo(ahoraMs)
        if (segundosRestantes > 0) return ResultadoAcceso.Bloqueado(segundosRestantes)

        val credencialesValidas = correo.trim().equals(correoValido, ignoreCase = true) &&
            contrasena == contrasenaValida
        if (credencialesValidas) {
            intentosFallidos = 0
            return ResultadoAcceso.Autorizado
        }

        intentosFallidos++
        if (intentosFallidos >= maxIntentos) {
            bloqueadoHastaMs = ahoraMs + duracionBloqueoMs
            return ResultadoAcceso.Bloqueado((duracionBloqueoMs / 1_000L).toInt())
        }
        return ResultadoAcceso.Denegado(maxIntentos - intentosFallidos)
    }

    fun segundosBloqueo(ahoraMs: Long): Int =
        (((bloqueadoHastaMs - ahoraMs).coerceAtLeast(0L) + 999L) / 1_000L).toInt()
}

sealed interface ResultadoAcceso {
    data object Autorizado : ResultadoAcceso
    data class Denegado(val intentosRestantes: Int) : ResultadoAcceso
    data class Bloqueado(val segundosRestantes: Int) : ResultadoAcceso
}
