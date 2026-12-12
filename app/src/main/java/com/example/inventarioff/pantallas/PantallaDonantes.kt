package com.example.inventarioff.pantallas

// Autor: Adrián Carvajal
// Fecha: 12/12/2026
// Aplicación: InventarioFF
// Descripción: Pantalla CRUD de donantes (registrar, listar, editar y eliminar).

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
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
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.inventarioff.R
import com.example.inventarioff.entidades.Donante
import com.example.inventarioff.poo.ErroresDonante
import com.example.inventarioff.poo.TIPOS_DONANTE
import com.example.inventarioff.poo.validarDonante
import com.example.inventarioff.relaciones.DonanteConBienes

private val fondoDonante = Color(0xFFFDEEE4)

// IMPORTANTE: pantalla de donantes. Misma estructura que la de categorías:
// formulario arriba, listado abajo y confirmación antes de eliminar.
@Composable
fun PantallaDonantes(
    donantes: List<DonanteConBienes>,
    alGuardar: (Donante, () -> Unit) -> Unit,
    alEliminar: (Donante) -> Unit,
    alVolver: () -> Unit
) {
    var idEnEdicion by rememberSaveable { mutableIntStateOf(-1) }
    var idPorEliminar by rememberSaveable { mutableIntStateOf(-1) }
    val donanteEnEdicion = donantes.find { it.donante.id == idEnEdicion }?.donante
    val donantePorEliminar = donantes.find { it.donante.id == idPorEliminar }?.donante

    LazyColumn(
        modifier = Modifier.fillMaxSize().imePadding().padding(horizontal = 22.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
        contentPadding = PaddingValues(vertical = 8.dp)
    ) {
        item {
            Column {
                TextButton(onClick = alVolver) { Text(stringResource(R.string.back_to_menu)) }
                Text(
                    stringResource(R.string.donors),
                    style = MaterialTheme.typography.headlineSmall,
                    modifier = Modifier.semantics { heading() }
                )
                Text(stringResource(R.string.donors_count, donantes.size))
            }
        }

        item {
            if (idEnEdicion >= 0) {
                FormularioDonante(
                    donanteActual = donanteEnEdicion,
                    alGuardar = { donante -> alGuardar(donante) { idEnEdicion = -1 } },
                    alCancelar = { idEnEdicion = -1 }
                )
            } else {
                Button(onClick = { idEnEdicion = 0 }, modifier = Modifier.fillMaxWidth()) {
                    Text(stringResource(R.string.new_donor))
                }
            }
        }

        if (donantes.isEmpty()) {
            item { Text(stringResource(R.string.empty_donors)) }
        }

        items(donantes, key = { it.donante.id }) { item ->
            TarjetaDonante(
                datos = item,
                alEditar = { idEnEdicion = item.donante.id },
                alEliminar = { idPorEliminar = item.donante.id }
            )
        }
    }

    if (donantePorEliminar != null) {
        AlertDialog(
            onDismissRequest = { idPorEliminar = -1 },
            title = { Text(stringResource(R.string.confirm_delete)) },
            text = { Text(stringResource(R.string.delete_donor_confirmation, donantePorEliminar.nombre)) },
            confirmButton = {
                TextButton(onClick = {
                    alEliminar(donantePorEliminar)
                    idPorEliminar = -1
                }) { Text(stringResource(R.string.delete)) }
            },
            dismissButton = {
                TextButton(onClick = { idPorEliminar = -1 }) { Text(stringResource(R.string.cancel)) }
            }
        )
    }
}

// IMPORTANTE: tarjeta del listado con el tipo, el contacto y los bienes donados.
@Composable
private fun TarjetaDonante(
    datos: DonanteConBienes,
    alEditar: () -> Unit,
    alEliminar: () -> Unit
) {
    val donante = datos.donante
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = fondoDonante)
    ) {
        Column(Modifier.padding(horizontal = 14.dp, vertical = 8.dp)) {
            Text(donante.nombre, style = MaterialTheme.typography.titleMedium)
            Text(donante.tipo, style = MaterialTheme.typography.bodySmall)
            donante.telefono?.let { Text(stringResource(R.string.phone_value, it)) }
            donante.correo?.let { Text(stringResource(R.string.email_value, it)) }
            Text(stringResource(R.string.items_donated, datos.bienes.size))
            Row {
                TextButton(onClick = alEditar) { Text(stringResource(R.string.edit)) }
                TextButton(onClick = alEliminar) { Text(stringResource(R.string.delete)) }
            }
        }
    }
}

// IMPORTANTE: formulario del donante. Teléfono y correo son opcionales pero se validan si se llenan.
@Composable
private fun FormularioDonante(
    donanteActual: Donante?,
    alGuardar: (Donante) -> Unit,
    alCancelar: () -> Unit
) {
    val id = donanteActual?.id ?: 0
    var nombre by rememberSaveable(id) { mutableStateOf(donanteActual?.nombre.orEmpty()) }
    var tipo by rememberSaveable(id) { mutableStateOf(donanteActual?.tipo ?: TIPOS_DONANTE.first()) }
    var telefono by rememberSaveable(id) { mutableStateOf(donanteActual?.telefono.orEmpty()) }
    var correo by rememberSaveable(id) { mutableStateOf(donanteActual?.correo.orEmpty()) }
    var intentoGuardar by rememberSaveable(id) { mutableStateOf(false) }
    var menuAbierto by remember { mutableStateOf(false) }
    val errores = if (intentoGuardar) validarDonante(nombre, tipo, telefono, correo) else ErroresDonante()

    Card(modifier = Modifier.fillMaxWidth()) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                if (donanteActual == null) stringResource(R.string.new_donor) else stringResource(R.string.edit_donor),
                style = MaterialTheme.typography.titleMedium
            )
            CampoBien(nombre, { nombre = it }, stringResource(R.string.donor_name), errores.nombre)

            Text(stringResource(R.string.donor_type), style = MaterialTheme.typography.labelLarge)
            Box(modifier = Modifier.fillMaxWidth()) {
                OutlinedButton(onClick = { menuAbierto = true }, modifier = Modifier.fillMaxWidth()) {
                    Text(tipo)
                }
                DropdownMenu(expanded = menuAbierto, onDismissRequest = { menuAbierto = false }) {
                    TIPOS_DONANTE.forEach { opcion ->
                        DropdownMenuItem(
                            text = { Text(opcion) },
                            onClick = {
                                tipo = opcion
                                menuAbierto = false
                            }
                        )
                    }
                }
            }

            CampoBien(telefono, { telefono = it }, stringResource(R.string.phone_optional), errores.telefono, KeyboardType.Phone)
            CampoBien(correo, { correo = it }, stringResource(R.string.email_optional), errores.correo, KeyboardType.Email)

            Button(
                onClick = {
                    intentoGuardar = true
                    if (validarDonante(nombre, tipo, telefono, correo).esValido()) {
                        alGuardar(Donante(id = id, nombre = nombre, tipo = tipo, telefono = telefono, correo = correo))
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
