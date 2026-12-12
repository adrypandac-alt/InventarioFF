package com.example.inventarioff.poo

// Autor: Adrián Carvajal
// Fecha de revisión: 12/12/2026
// Aplicación: InventarioFF
// Descripción: Validación de los datos y resumen de los bienes registrados.

const val LONGITUD_MINIMA_NOMBRE = 3
const val LONGITUD_MAXIMA_NOMBRE = 50
const val LONGITUD_MAXIMA_OBSERVACIONES = 300
const val CANTIDAD_MAXIMA_BIEN = 9_999
val ESTADOS_BIEN = listOf("Nuevo", "Bueno", "Regular", "Requiere reparación")

// IMPORTANTE: un mensaje por campo permite mostrar todos los errores al mismo tiempo.
data class ErroresBien(
    val nombre: String = "",
    val categoria: String = "",
    val cantidad: String = "",
    val donante: String = "",
    val observaciones: String = "",
) {
    fun esValido(): Boolean {
        return nombre.isEmpty() && categoria.isEmpty() &&
            cantidad.isEmpty() && donante.isEmpty() && observaciones.isEmpty()
    }
}

// IMPORTANTE: valida el formulario del bien. La categoría y el donante llegan como id
// porque ahora se eligen de sus tablas; null significa que no se seleccionó nada.
fun validarBien(
    nombre: String,
    categoriaId: Int?,
    cantidadTexto: String,
    donanteId: Int?,
    observaciones: String = "",
): ErroresBien {
    val errorNombre = when {
        nombre.isBlank() -> "Escribe el nombre del bien."
        nombre.trim().length < LONGITUD_MINIMA_NOMBRE -> "Usa mínimo $LONGITUD_MINIMA_NOMBRE caracteres."
        nombre.trim().length > LONGITUD_MAXIMA_NOMBRE -> "Usa máximo $LONGITUD_MAXIMA_NOMBRE caracteres."
        else -> ""
    }
    val errorCategoria = if (categoriaId == null || categoriaId <= 0) "Selecciona la categoría." else ""
    val errorDonante = if (donanteId == null || donanteId <= 0) "Selecciona el donante." else ""
    val errorObservaciones = if (observaciones.length > LONGITUD_MAXIMA_OBSERVACIONES) {
        "Usa máximo $LONGITUD_MAXIMA_OBSERVACIONES caracteres."
    } else ""
    val cantidad = cantidadTexto.trim().toIntOrNull()

    val errorCantidad = when {
        cantidadTexto.isBlank() -> "Escribe la cantidad."
        cantidad == null || cantidad !in 1..CANTIDAD_MAXIMA_BIEN -> {
            "Ingresa un entero entre 1 y $CANTIDAD_MAXIMA_BIEN."
        }
        else -> ""
    }

    return ErroresBien(
        nombre = errorNombre,
        categoria = errorCategoria,
        cantidad = errorCantidad,
        donante = errorDonante,
        observaciones = errorObservaciones,
    )
}

// Clasifica las existencias del bien según su cantidad.
fun obtenerEstadoStock(cantidad: Int): String {
    return when {
        cantidad <= 3 -> "Stock bajo"
        cantidad <= 10 -> "Stock medio"
        else -> "Stock alto"
    }
}

// El resumen se usa en el diálogo y en el listado.
fun generarResumen(bien: Bien): String {
    return buildString {
        appendLine("Código: ${bien.codigo}")
        appendLine("Bien: ${bien.nombre}")
        appendLine("Categoría: ${bien.categoria}")
        appendLine("Cantidad: ${bien.cantidad}")
        appendLine("Estado: ${bien.estado}")
        appendLine("Donante: ${bien.donante}")
        if (bien.observaciones.isNotBlank()) {
            appendLine("Observaciones: ${bien.observaciones}")
        }
        append("Stock: ${obtenerEstadoStock(bien.cantidad)}")
    }
}

// IMPORTANTE: filtra el inventario por texto y categoría sin diferenciar mayúsculas.
fun filtrarBienes(bienes: List<Bien>, consulta: String, categoria: String?): List<Bien> {
    val texto = consulta.trim()
    return bienes.filter { bien ->
        (categoria == null || bien.categoria == categoria) &&
            (texto.isEmpty() || bien.nombre.contains(texto, ignoreCase = true) ||
                bien.codigo.contains(texto, ignoreCase = true))
    }
}
