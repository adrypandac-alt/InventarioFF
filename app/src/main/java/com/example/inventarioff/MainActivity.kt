package com.example.inventarioff

// Autor: Adrian Carvajal
// Fecha: 18/10/2026
// Aplicación: InventarioFF
// Descripción: Registro y control básico de bienes donados.
// Taller 1, parte 2: validación de datos y ciclo de vida.
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import com.example.inventarioff.ui.PantallaInventario

class MainActivity : ComponentActivity() {
    // Crea la Activity e inicia la interfaz de Jetpack Compose.
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d("CicloInventario", "onCreate; estado restaurado: ${savedInstanceState != null}")
        setContent {
            MaterialTheme {
                PantallaInventario()
            }
        }
    }

    // La Activity pasa a ser visible para el usuario.
    override fun onStart() {
        super.onStart()
        Log.d("CicloInventario", "onStart")
    }

    // La Activity está lista para recibir acciones del usuario.
    override fun onResume() {
        super.onResume()
        Log.d("CicloInventario", "onResume")
    }

    // La Activity pierde el primer plano.
    override fun onPause() {
        super.onPause()
        Log.d("CicloInventario", "onPause")
    }

    // La Activity deja de ser visible.
    override fun onStop() {
        super.onStop()
        Log.d("CicloInventario", "onStop")
    }

    // Al rotar, Android destruye esta Activity y crea otra con el estado guardado.
    override fun onDestroy() {
        super.onDestroy()
        Log.d("CicloInventario", "onDestroy; cambio de configuración: $isChangingConfigurations")
    }
}
