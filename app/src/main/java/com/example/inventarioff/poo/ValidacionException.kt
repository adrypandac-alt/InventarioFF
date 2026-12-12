package com.example.inventarioff.poo

// Autor: Adrián Carvajal
// Fecha: 12/12/2026
// Aplicación: InventarioFF
// Descripción: Excepciones propias y validaciones de categorías y donantes.

// IMPORTANTE: excepción para datos que no cumplen las reglas. Su mensaje se muestra al usuario.
class ValidacionException(mensaje: String) : Exception(mensaje)

// IMPORTANTE: excepción para cuando se intenta editar o borrar algo que ya no existe.
class RegistroNoEncontradoException(mensaje: String) : Exception(mensaje)

const val LONGITUD_MAXIMA_CATEGORIA = 30
const val LONGITUD_MAXIMA_DESCRIPCION = 120
const val LONGITUD_MAXIMA_DONANTE = 60
val CATEGORIAS_BASE = listOf("Ropa", "Alimentos", "Mobiliario", "Otros")
val TIPOS_DONANTE = listOf("Persona", "Empresa", "Institución")

private val formatoCorreo = Regex("^[\\w.+-]+@[\\w-]+(\\.[\\w-]+)+$")
private val formatoTelefono = Regex("^[0-9]{7,10}$")

// Lanza la excepción si un campo obligatorio llega vacío.
fun validarTexto(texto: String, campo: String) {
    if (texto.isBlank()) throw ValidacionException("Completa el campo $campo")
}

// IMPORTANTE: errores del formulario de categorías, uno por campo.
data class ErroresCategoria(
    val nombre: String = "",
    val descripcion: String = "",
) {
    fun esValido(): Boolean = nombre.isEmpty() && descripcion.isEmpty()
}

fun validarCategoria(nombre: String, descripcion: String): ErroresCategoria {
    val errorNombre = when {
        nombre.isBlank() -> "Escribe el nombre de la categoría."
        nombre.trim().length < 3 -> "Usa mínimo 3 caracteres."
        nombre.trim().length > LONGITUD_MAXIMA_CATEGORIA -> "Usa máximo $LONGITUD_MAXIMA_CATEGORIA caracteres."
        else -> ""
    }
    val errorDescripcion = if (descripcion.trim().length > LONGITUD_MAXIMA_DESCRIPCION) {
        "Usa máximo $LONGITUD_MAXIMA_DESCRIPCION caracteres."
    } else ""
    return ErroresCategoria(errorNombre, errorDescripcion)
}

// IMPORTANTE: errores del formulario de donantes. Teléfono y correo solo se revisan si se escriben.
data class ErroresDonante(
    val nombre: String = "",
    val tipo: String = "",
    val telefono: String = "",
    val correo: String = "",
) {
    fun esValido(): Boolean =
        nombre.isEmpty() && tipo.isEmpty() && telefono.isEmpty() && correo.isEmpty()
}

fun validarDonante(nombre: String, tipo: String, telefono: String, correo: String): ErroresDonante {
    val errorNombre = when {
        nombre.isBlank() -> "Escribe el nombre del donante."
        nombre.trim().length < 3 -> "Usa mínimo 3 caracteres."
        nombre.trim().length > LONGITUD_MAXIMA_DONANTE -> "Usa máximo $LONGITUD_MAXIMA_DONANTE caracteres."
        else -> ""
    }
    val errorTipo = if (tipo !in TIPOS_DONANTE) "Selecciona el tipo de donante." else ""
    val errorTelefono = if (telefono.isNotBlank() && !formatoTelefono.matches(telefono.trim())) {
        "El teléfono debe tener de 7 a 10 dígitos."
    } else ""
    val errorCorreo = if (correo.isNotBlank() && !formatoCorreo.matches(correo.trim())) {
        "Escribe un correo válido, por ejemplo nombre@correo.com."
    } else ""
    return ErroresDonante(errorNombre, errorTipo, errorTelefono, errorCorreo)
}
