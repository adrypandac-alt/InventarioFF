package com.example.inventarioff.pantallas

// Autor: Adrián Carvajal
// Fecha: 12/12/2026
// Aplicación: InventarioFF
// Descripción: Pantalla CRUD de categorías (registrar, listar, editar y eliminar).

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import com.example.inventarioff.R
import com.example.inventarioff.entidades.Categoria
import com.example.inventarioff.poo.ErroresCategoria
import com.example.inventarioff.poo.validarCategoria
import com.example.inventarioff.relaciones.CategoriaConBienes

private val fondoCategoria = Color(0xFFE3F6F3)

// IMPORTANTE: pantalla de categorías. Arriba está el formulario y abajo el listado.
// idEnEdicion: -1 = formulario cerrado, 0 = nueva categoría, otro valor = id que se edita.
@Composable
fun PantallaCategorias(
    categorias: List<CategoriaConBienes>,
    alGuardar: (Categoria, () -> Unit) -> Unit,
    alEliminar: (Categoria) -> Unit,
    alVolver: () -> Unit
) {
    var idEnEdicion by rememberSaveable { mutableIntStateOf(-1) }
    var idPorEliminar by rememberSaveable { mutableIntStateOf(-1) }
    val categoriaEnEdicion = categorias.find { it.categoria.id == idEnEdicion }?.categoria
    val categoriaPorEliminar = categorias.find { it.categoria.id == idPorEliminar }?.categoria

    LazyColumn(
        modifier = Modifier.fillMaxSize().imePadding().padding(horizontal = 22.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
        contentPadding = PaddingValues(vertical = 8.dp)
    ) {
        item {
            Column {
                TextButton(onClick = alVolver) { Text(stringResource(R.string.back_to_menu)) }
                Text(
                    stringResource(R.string.categories),
                    style = MaterialTheme.typography.headlineSmall,
                    modifier = Modifier.semantics { heading() }
                )
                Text(stringResource(R.string.categories_count, categorias.size))
            }
        }

        item {
            if (idEnEdicion >= 0) {
                FormularioCategoria(
                    categoriaActual = categoriaEnEdicion,
                    alGuardar = { categoria -> alGuardar(categoria) { idEnEdicion = -1 } },
                    alCancelar = { idEnEdicion = -1 }
                )
            } else {
                Button(onClick = { idEnEdicion = 0 }, modifier = Modifier.fillMaxWidth()) {
                    Text(stringResource(R.string.new_category))
                }
            }
        }

        if (categorias.isEmpty()) {
            item { Text(stringResource(R.string.empty_categories)) }
        }

        items(categorias, key = { it.categoria.id }) { item ->
            TarjetaCategoria(
                datos = item,
                alEditar = { idEnEdicion = item.categoria.id },
                alEliminar = { idPorEliminar = item.categoria.id }
            )
        }
    }

    // El registro solo se elimina si se confirma el diálogo.
    if (categoriaPorEliminar != null) {
        AlertDialog(
            onDismissRequest = { idPorEliminar = -1 },
            title = { Text(stringResource(R.string.confirm_delete)) },
            text = { Text(stringResource(R.string.delete_category_confirmation, categoriaPorEliminar.nombre)) },
            confirmButton = {
                TextButton(onClick = {
                    alEliminar(categoriaPorEliminar)
                    idPorEliminar = -1
                }) { Text(stringResource(R.string.delete)) }
            },
            dismissButton = {
                TextButton(onClick = { idPorEliminar = -1 }) { Text(stringResource(R.string.cancel)) }
            }
        )
    }
}

// IMPORTANTE: tarjeta del listado. Muestra cuántos bienes tiene la categoría (relación 1:N).
@Composable
private fun TarjetaCategoria(
    datos: CategoriaConBienes,
    alEditar: () -> Unit,
    alEliminar: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = fondoCategoria)
    ) {
        Column(Modifier.padding(horizontal = 14.dp, vertical = 8.dp)) {
            Text(datos.categoria.nombre, style = MaterialTheme.typography.titleMedium)
            datos.categoria.descripcion?.let { Text(it, style = MaterialTheme.typography.bodySmall) }
            Text(stringResource(R.string.items_linked, datos.bienes.size))
            Row {
                TextButton(onClick = alEditar) { Text(stringResource(R.string.edit)) }
                TextButton(onClick = alEliminar) { Text(stringResource(R.string.delete)) }
            }
        }
    }
}

// IMPORTANTE: formulario de la categoría con validación por campo.
@Composable
private fun FormularioCategoria(
    categoriaActual: Categoria?,
    alGuardar: (Categoria) -> Unit,
    alCancelar: () -> Unit
) {
    val id = categoriaActual?.id ?: 0
    var nombre by rememberSaveable(id) { mutableStateOf(categoriaActual?.nombre.orEmpty()) }
    var descripcion by rememberSaveable(id) { mutableStateOf(categoriaActual?.descripcion.orEmpty()) }
    var intentoGuardar by rememberSaveable(id) { mutableStateOf(false) }
    val errores = if (intentoGuardar) validarCategoria(nombre, descripcion) else ErroresCategoria()

    Card(modifier = Modifier.fillMaxWidth()) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                if (categoriaActual == null) stringResource(R.string.new_category) else stringResource(R.string.edit_category),
                style = MaterialTheme.typography.titleMedium
            )
            CampoBien(nombre, { nombre = it }, stringResource(R.string.category_name), errores.nombre)
            OutlinedTextField(
                value = descripcion,
                onValueChange = { descripcion = it },
                label = { Text(stringResource(R.string.description_optional)) },
                isError = errores.descripcion.isNotEmpty(),
                supportingText = { if (errores.descripcion.isNotEmpty()) Text(errores.descripcion) },
                modifier = Modifier.fillMaxWidth()
            )
            Button(
                onClick = {
                    intentoGuardar = true
                    if (validarCategoria(nombre, descripcion).esValido()) {
                        alGuardar(Categoria(id = id, nombre = nombre, descripcion = descripcion))
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) { Text(stringResource(R.string.save)) }
            OutlinedButton(onClick = alCancelar, modifier = Modifier.fillMaxWidth()) {
                Text(stringResource(R.string.cancel))
            }
        }
    }
}
