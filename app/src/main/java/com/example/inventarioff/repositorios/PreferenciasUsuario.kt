package com.example.inventarioff.repositorios

// Autor: Adrián Carvajal
// Fecha: 12/12/2026
// Aplicación: InventarioFF
// Descripción: Preferencia simple con DataStore: el último usuario que inició sesión.

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.emptyPreferences
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import java.io.IOException

// IMPORTANTE: archivo de DataStore. Se usa para datos pequeños (clave-valor), no para el inventario.
private val Context.preferenciasInventario: DataStore<Preferences> by preferencesDataStore(
    name = "preferencias_inventario"
)

// IMPORTANTE: guarda y lee el correo del último usuario para no escribirlo cada vez.
class PreferenciasUsuario(private val context: Context) {
    private val claveUltimoUsuario = stringPreferencesKey("ultimo_usuario")

    val ultimoUsuario: Flow<String> = context.preferenciasInventario.data
        .catch { error ->
            // Si el archivo no se puede leer se trabaja como si estuviera vacío.
            if (error is IOException) emit(emptyPreferences()) else throw error
        }
        .map { preferencias -> preferencias[claveUltimoUsuario].orEmpty() }

    suspend fun guardarUltimoUsuario(correo: String) {
        context.preferenciasInventario.edit { preferencias ->
            preferencias[claveUltimoUsuario] = correo.trim()
        }
    }
}
