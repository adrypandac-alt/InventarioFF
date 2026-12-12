package com.example.inventarioff.pantallas

// Autor: Adrián Carvajal
// Fecha de revisión: 12/12/2026
// Aplicación: InventarioFF
// Descripción: Pantallas y navegación del inventario de bienes donados.

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.liveRegion
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.role
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.inventarioff.R
import com.example.inventarioff.entidades.Categoria
import com.example.inventarioff.entidades.Donante
import com.example.inventarioff.poo.Bien
import com.example.inventarioff.poo.ESTADOS_BIEN
import com.example.inventarioff.poo.ErroresBien
import com.example.inventarioff.poo.ResultadoAcceso
import com.example.inventarioff.poo.filtrarBienes
import com.example.inventarioff.poo.validarBien

// Identifica los destinos del inventario y el argumento de detalle y edición.
private const val rutaAcceso = "acceso"
private const val rutaMenu = "menu"
private const val rutaRegistro = "registro"
private const val rutaListado = "listado"
private const val rutaCategorias = "categorias"
private const val rutaDonantes = "donantes"
private const val argumentoIdBien = "idBien"
private const val rutaDetalle = "detalle/{$argumentoIdBien}"
private const val rutaEdicion = "edicion/{$argumentoIdBien}"

private val moradoInventario = Color(0xFF59409E)
private val fondoTarjeta = Color(0xFFF2F5FA)

@Composable
private fun estadoStockTexto(cantidad: Int): String = when {
    cantidad <= 3 -> stringResource(R.string.stock_low)
    cantidad <= 10 -> stringResource(R.string.stock_medium)
    else -> stringResource(R.string.stock_high)
}

// Comparte el inventario entre las vistas y coordina las acciones de navegación.
@Composable
fun PantallaInventario(viewModelInventario: InventarioViewModel? = null) {
    val contexto = LocalContext.current.applicationContext
    val modelo = viewModelInventario ?: viewModel(
        factory = InventarioViewModel.factory(contexto)
    )
    val controlador = rememberNavController()
    val entradaActual by controlador.currentBackStackEntryAsState()
    val rutaActual = entradaActual?.destination?.route ?: rutaAcceso
    val estadoUi by modelo.estado.collectAsStateWithLifecycle()
    val listaBienes = estadoUi.bienes
    val listaCategorias = estadoUi.categorias.map { it.categoria }
    val listaDonantes = estadoUi.donantes.map { it.donante }
    var idPorEliminar by rememberSaveable { mutableIntStateOf(-1) }
    var busqueda by rememberSaveable { mutableStateOf("") }
    val categoriaTodas = stringResource(R.string.all_categories)
    var categoriaSeleccionada by rememberSaveable { mutableStateOf(categoriaTodas) }
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(modelo) {
        modelo.eventos.collect { evento ->
            when (evento) {
                is EventoInventario.Snackbar -> {
                    val resultado = snackbarHostState.showSnackbar(
                        message = evento.mensaje,
                        actionLabel = evento.accion,
                        withDismissAction = evento.accion != null,
                        duration = if (evento.accion != null) SnackbarDuration.Long else SnackbarDuration.Short
                    )
                    if (evento.accion != null) {
                        if (resultado == SnackbarResult.ActionPerformed) {
                            modelo.deshacerEliminacion()
                        } else {
                            modelo.finalizarVentanaDeshacer()
                        }
                    }
                }
            }
        }
    }

    val bienPorEliminar = listaBienes.find { it.id == idPorEliminar }

    // Retira el acceso de la pila al ingresar.
    fun ingresar() {
        controlador.navigate(rutaMenu) {
            popUpTo(rutaAcceso) { inclusive = true }
            launchSingleTop = true
        }
    }

    // Vuelve al menú existente y descarta las vistas que están encima.
    fun abrirMenu() {
        if (controlador.currentDestination?.route != rutaMenu) {
            controlador.popBackStack(rutaMenu, inclusive = false)
        }
    }

    // Recupera el listado existente o lo abre desde el menú.
    fun abrirListado() {
        if (controlador.currentDestination?.route == rutaListado) return

        if (!controlador.popBackStack(rutaListado, inclusive = false)) {
            controlador.navigate(rutaListado) {
                popUpTo(rutaMenu) { inclusive = false }
                launchSingleTop = true
            }
        }
    }

    fun abrirRegistro() {
        controlador.navigate(rutaRegistro) {
            launchSingleTop = true
        }
    }

    // IMPORTANTE: abre las pantallas CRUD de categorías y donantes desde el menú.
    fun abrirCategorias() {
        controlador.navigate(rutaCategorias) {
            popUpTo(rutaMenu) { inclusive = false }
            launchSingleTop = true
        }
    }

    fun abrirDonantes() {
        controlador.navigate(rutaDonantes) {
            popUpTo(rutaMenu) { inclusive = false }
            launchSingleTop = true
        }
    }

    // Los destinos reciben el identificador y consultan la lista compartida.
    fun abrirDetalle(bien: Bien) {
        controlador.navigate("detalle/${bien.id}") {
            launchSingleTop = true
        }
    }

    fun abrirEdicion(bien: Bien) {
        controlador.navigate("edicion/${bien.id}") {
            launchSingleTop = true
        }
    }

    fun volver() {
        controlador.popBackStack()
    }

    // El cierre explícito limpia la pila autenticada y abre el acceso.
    fun cerrarSesion() {
        idPorEliminar = -1
        busqueda = ""
        categoriaSeleccionada = categoriaTodas
        modelo.cerrarSesion()
        controlador.navigate(rutaAcceso) {
            popUpTo(controlador.graph.id) { inclusive = false }
            launchSingleTop = true
        }
    }

    val subtitulo = when (rutaActual) {
        rutaMenu -> stringResource(R.string.screen_menu)
        rutaListado -> stringResource(R.string.screen_list)
        rutaRegistro -> stringResource(R.string.screen_new)
        rutaEdicion -> stringResource(R.string.screen_edit)
        rutaDetalle -> stringResource(R.string.screen_detail)
        rutaCategorias -> stringResource(R.string.screen_categories)
        rutaDonantes -> stringResource(R.string.screen_donors)
        else -> stringResource(R.string.screen_access)
    }

    MaterialTheme(
        colorScheme = lightColorScheme(
            primary = moradoInventario,
            background = Color.White,
            surface = Color.White,
            onSurface = Color(0xFF1F2B40)
        )
    ) {
        Surface(modifier = Modifier.fillMaxSize()) {
            BoxWithConstraints(
                modifier = Modifier.fillMaxSize().safeDrawingPadding()
            ) {
                // Se usa el ancho disponible, incluso en horizontal o ventana dividida.
                val mostrarMenuLateral = maxWidth >= 720.dp && rutaActual != rutaAcceso

                Column(modifier = Modifier.fillMaxSize()) {
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        color = moradoInventario,
                        contentColor = Color.White
                    ) {
                        Column(Modifier.padding(horizontal = 22.dp, vertical = 14.dp)) {
                            Text(stringResource(R.string.app_name), style = MaterialTheme.typography.titleLarge)
                            Text(subtitulo, style = MaterialTheme.typography.bodySmall)
                        }
                    }

                    Row(Modifier.weight(1f).fillMaxWidth()) {
                        if (mostrarMenuLateral) {
                            MenuLateral(
                                alInicio = ::abrirMenu,
                                alInventario = ::abrirListado,
                                alRegistrar = {
                                    if (controlador.currentDestination?.route != rutaRegistro) {
                                        abrirRegistro()
                                    }
                                },
                                alCategorias = ::abrirCategorias,
                                alDonantes = ::abrirDonantes,
                                alSalir = ::cerrarSesion
                            )
                        }

                        // El panel conserva la misma posición en la composición al rotar.
                        Column(Modifier.weight(1f).fillMaxHeight()) {
                            NavHost(
                                navController = controlador,
                                startDestination = rutaAcceso,
                                modifier = Modifier.fillMaxSize(),
                                enterTransition = { androidx.compose.animation.EnterTransition.None },
                                exitTransition = { androidx.compose.animation.ExitTransition.None },
                                popEnterTransition = { androidx.compose.animation.EnterTransition.None },
                                popExitTransition = { androidx.compose.animation.ExitTransition.None }
                            ) {
                                composable(rutaAcceso) {
                                    PantallaAcceso(
                                        ultimoUsuario = estadoUi.ultimoUsuario,
                                        mensajeError = estadoUi.correoError,
                                        segundosBloqueo = estadoUi.segundosBloqueo,
                                        alIngresar = { correo, contrasena ->
                                            if (modelo.autenticar(correo, contrasena) == ResultadoAcceso.Autorizado) {
                                                ingresar()
                                            }
                                        }
                                    )
                                }

                                composable(rutaMenu) {
                                    MenuInventario(
                                        alInventario = ::abrirListado,
                                        alRegistrar = ::abrirRegistro,
                                        alConsultar = {
                                            busqueda = ""
                                            abrirListado()
                                        },
                                        alCategorias = ::abrirCategorias,
                                        alDonantes = ::abrirDonantes,
                                        alSalir = ::cerrarSesion,
                                        cantidadBienes = listaBienes.size,
                                        totalUnidades = listaBienes.sumOf { it.cantidad.toLong() }
                                    )
                                }

                                composable(rutaListado) {
                                    ListadoBienes(
                                        bienes = listaBienes,
                                        categorias = listaCategorias.map { it.nombre },
                                        busqueda = busqueda,
                                        alBuscar = { busqueda = it },
                                        categoriaSeleccionada = categoriaSeleccionada,
                                        alCambiarCategoria = { categoriaSeleccionada = it },
                                        ultimoResumen = if (estadoUi.mostrarMensaje) estadoUi.contenidoMensaje else "",
                                        alVolver = ::abrirMenu,
                                        alRegistrar = ::abrirRegistro,
                                        alConsultar = ::abrirDetalle,
                                        alEditar = ::abrirEdicion,
                                        alEliminar = { idPorEliminar = it.id }
                                    )
                                }

                                composable(rutaRegistro) {
                                    FormularioBien(
                                        bienActual = null,
                                        categorias = listaCategorias,
                                        donantes = listaDonantes,
                                        alGuardar = { nombre, categoriaId, cantidad, estado, donanteId, observaciones ->
                                            modelo.registrar(nombre, categoriaId, cantidad, estado, donanteId, observaciones)
                                            busqueda = ""
                                            abrirListado()
                                        },
                                        alCancelar = ::volver
                                    )
                                }

                                composable(
                                    route = rutaDetalle,
                                    arguments = listOf(
                                        navArgument(argumentoIdBien) { type = NavType.IntType }
                                    )
                                ) { entrada ->
                                    val idBien = entrada.arguments?.getInt(argumentoIdBien)
                                    val bien = listaBienes.find { it.id == idBien }

                                    Column(Modifier.fillMaxSize()) {
                                        TextButton(onClick = ::abrirListado) {
                                            Text(stringResource(R.string.back_to_list))
                                        }

                                        if (bien != null) {
                                            DetalleBien(
                                                bien = bien,
                                                alEditar = { abrirEdicion(bien) },
                                                alEliminar = { idPorEliminar = bien.id }
                                            )
                                        } else {
                                            Text(
                                                stringResource(R.string.item_unavailable),
                                                Modifier.padding(22.dp)
                                            )
                                        }
                                    }
                                }

                                composable(
                                    route = rutaEdicion,
                                    arguments = listOf(
                                        navArgument(argumentoIdBien) { type = NavType.IntType }
                                    )
                                ) { entrada ->
                                    val idBien = entrada.arguments?.getInt(argumentoIdBien)
                                    val bienActual = listaBienes.find { it.id == idBien }

                                    if (bienActual != null) {
                                        FormularioBien(
                                            bienActual = bienActual,
                                            categorias = listaCategorias,
                                            donantes = listaDonantes,
                                            alGuardar = { nombre, categoriaId, cantidad, estado, donanteId, observaciones ->
                                                val bien = bienActual.copy(
                                                    nombre = nombre,
                                                    categoriaId = categoriaId,
                                                    cantidad = cantidad,
                                                    estado = estado,
                                                    donanteId = donanteId,
                                                    observaciones = observaciones
                                                )
                                                modelo.actualizar(bien)
                                                volver()
                                            },
                                            alCancelar = ::volver
                                        )
                                    } else {
                                        Column(Modifier.fillMaxSize()) {
                                            Text(
                                                stringResource(R.string.item_unavailable),
                                                Modifier.padding(22.dp)
                                            )
                                            TextButton(onClick = ::abrirListado) {
                                                Text(stringResource(R.string.back_to_list))
                                            }
                                        }
                                    }
                                }

                                // IMPORTANTE: CRUD de categorías.
                                composable(rutaCategorias) {
                                    PantallaCategorias(
                                        categorias = estadoUi.categorias,
                                        alGuardar = modelo::guardarCategoria,
                                        alEliminar = modelo::eliminarCategoria,
                                        alVolver = ::abrirMenu
                                    )
                                }

                                // IMPORTANTE: CRUD de donantes.
                                composable(rutaDonantes) {
                                    PantallaDonantes(
                                        donantes = estadoUi.donantes,
                                        alGuardar = modelo::guardarDonante,
                                        alEliminar = modelo::eliminarDonante,
                                        alVolver = ::abrirMenu
                                    )
                                }
                            }
                        }
                    }
                }
                SnackbarHost(
                    hostState = snackbarHostState,
                    modifier = Modifier.align(Alignment.BottomCenter)
                )
            }

            // Muestra el resultado después de registrar, editar o eliminar.
            if (estadoUi.mostrarMensaje) {
                AlertDialog(
                    onDismissRequest = modelo::descartarMensaje,
                    title = { Text(estadoUi.tituloMensaje) },
                    text = { Text(estadoUi.contenidoMensaje) },
                    confirmButton = {
                        TextButton(onClick = modelo::descartarMensaje) {
                            Text(stringResource(R.string.accept))
                        }
                    }
                )
            }

            // El bien se elimina únicamente cuando se confirma el diálogo.
            if (bienPorEliminar != null) {
                AlertDialog(
                    onDismissRequest = { idPorEliminar = -1 },
                    title = { Text(stringResource(R.string.confirm_delete)) },
                    text = { Text(stringResource(R.string.delete_confirmation, bienPorEliminar.codigo, bienPorEliminar.nombre)) },
                    confirmButton = {
                        TextButton(onClick = {
                            modelo.eliminar(bienPorEliminar.id)
                            idPorEliminar = -1
                            abrirListado()
                        }) {
                            Text(stringResource(R.string.delete))
                        }
                    },
                    dismissButton = {
                        TextButton(onClick = { idPorEliminar = -1 }) {
                            Text(stringResource(R.string.cancel))
                        }
                    }
                )
            }
        }
    }
}

// Presenta el acceso de demostración y muestra el estado real del bloqueo local.
@Composable
private fun PantallaAcceso(
    ultimoUsuario: String,
    mensajeError: String,
    segundosBloqueo: Int,
    alIngresar: (String, String) -> Unit
) {
    // IMPORTANTE: el correo empieza con el último usuario guardado en DataStore.
    var correo by rememberSaveable(ultimoUsuario) { mutableStateOf(ultimoUsuario) }
    var contrasena by rememberSaveable { mutableStateOf("") }

    Column(
        modifier = Modifier.fillMaxSize().imePadding()
            .verticalScroll(rememberScrollState()).padding(22.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(stringResource(R.string.access_welcome), style = MaterialTheme.typography.headlineSmall)
        Text(stringResource(R.string.access_subtitle))
        if (ultimoUsuario.isNotBlank()) {
            Text(
                stringResource(R.string.last_user, ultimoUsuario),
                style = MaterialTheme.typography.bodySmall,
                color = moradoInventario
            )
        }

        OutlinedTextField(
            value = correo,
            onValueChange = { correo = it },
            label = { Text(stringResource(R.string.email_label)) },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = contrasena,
            onValueChange = { contrasena = it },
            label = { Text(stringResource(R.string.password_label)) },
            visualTransformation = PasswordVisualTransformation(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        if (mensajeError.isNotBlank()) {
            Text(
                text = if (segundosBloqueo > 0) "$mensajeError $segundosBloqueo s" else mensajeError,
                color = MaterialTheme.colorScheme.error,
                modifier = Modifier.semantics { liveRegion = androidx.compose.ui.semantics.LiveRegionMode.Polite }
            )
        }

        Button(
            onClick = {
                alIngresar(correo, contrasena)
            },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            enabled = segundosBloqueo <= 0
        ) {
            Text(stringResource(R.string.access_action))
        }
    }
}

// Presenta los accesos principales del prototipo.
@Composable
private fun MenuInventario(
    alInventario: () -> Unit,
    alRegistrar: () -> Unit,
    alConsultar: () -> Unit,
    alCategorias: () -> Unit,
    alDonantes: () -> Unit,
    alSalir: () -> Unit,
    cantidadBienes: Int,
    totalUnidades: Long
) {
    Column(
        modifier = Modifier.fillMaxSize()
            .verticalScroll(rememberScrollState()).padding(22.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Text(stringResource(R.string.what_next), style = MaterialTheme.typography.headlineSmall,
            modifier = Modifier.semantics { heading() })
        Text(stringResource(R.string.donation_management))
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = fondoTarjeta)
        ) {
            Column(Modifier.padding(16.dp)) {
                Text(stringResource(R.string.inventory_summary), style = MaterialTheme.typography.titleMedium)
                Text(stringResource(R.string.inventory_summary_count, cantidadBienes, totalUnidades))
            }
        }
        OpcionMenu(stringResource(R.string.view_inventory), stringResource(R.string.view_inventory_description), alInventario)
        OpcionMenu(stringResource(R.string.register_item), stringResource(R.string.register_item_description), alRegistrar)
        OpcionMenu(stringResource(R.string.view_detail), stringResource(R.string.view_detail_description), alConsultar)
        OpcionMenu(stringResource(R.string.manage_categories), stringResource(R.string.manage_categories_description), alCategorias)
        OpcionMenu(stringResource(R.string.manage_donors), stringResource(R.string.manage_donors_description), alDonantes)
        OutlinedButton(onClick = alSalir, modifier = Modifier.fillMaxWidth()) {
            Text(stringResource(R.string.logout))
        }
    }
}

// Reutiliza la tarjeta seleccionable para las opciones del menú.
@Composable
private fun OpcionMenu(titulo: String, descripcion: String, alPulsar: () -> Unit) {
    Card(
        onClick = alPulsar,
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = fondoTarjeta)
    ) {
        Column(Modifier.padding(16.dp)) {
            Text(titulo, style = MaterialTheme.typography.titleMedium)
            Text(descripcion, style = MaterialTheme.typography.bodySmall)
        }
    }
}

// Mantiene visible la navegación cuando la ventana tiene suficiente ancho.
@Composable
private fun MenuLateral(
    alInicio: () -> Unit,
    alInventario: () -> Unit,
    alRegistrar: () -> Unit,
    alCategorias: () -> Unit,
    alDonantes: () -> Unit,
    alSalir: () -> Unit
) {
    Column(
        modifier = Modifier.width(196.dp).fillMaxHeight()
            .background(fondoTarjeta).verticalScroll(rememberScrollState()).padding(12.dp)
    ) {
        Text(stringResource(R.string.menu), Modifier.padding(12.dp), style = MaterialTheme.typography.titleMedium)
        TextButton(onClick = alInicio) { Text(stringResource(R.string.home)) }
        TextButton(onClick = alInventario) { Text(stringResource(R.string.inventory)) }
        TextButton(onClick = alRegistrar) { Text(stringResource(R.string.new_entry)) }
        TextButton(onClick = alCategorias) { Text(stringResource(R.string.categories)) }
        TextButton(onClick = alDonantes) { Text(stringResource(R.string.donors)) }
        TextButton(onClick = alSalir) { Text(stringResource(R.string.logout_session)) }
    }
}

// Filtra por nombre o categoría y mantiene los totales del inventario completo.
@Composable
private fun ListadoBienes(
    bienes: List<Bien>,
    categorias: List<String>,
    busqueda: String,
    alBuscar: (String) -> Unit,
    categoriaSeleccionada: String,
    alCambiarCategoria: (String) -> Unit,
    ultimoResumen: String,
    alVolver: () -> Unit,
    alRegistrar: () -> Unit,
    alConsultar: (Bien) -> Unit,
    alEditar: (Bien) -> Unit,
    alEliminar: (Bien) -> Unit
) {
    val categoriaTodas = stringResource(R.string.all_categories)
    val categoriaFiltro = categoriaSeleccionada.takeUnless { it == categoriaTodas }
    val resultados = filtrarBienes(bienes, busqueda, categoriaFiltro)

    Column(
        modifier = Modifier.fillMaxSize().imePadding().padding(horizontal = 22.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        LazyColumn(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(8.dp),
            contentPadding = PaddingValues(vertical = 8.dp)
        ) {
            // El buscador se desplaza con las tarjetas para aprovechar la altura en horizontal.
            item {
                Column {
                    TextButton(onClick = alVolver) { Text(stringResource(R.string.back_to_menu)) }
                    OutlinedTextField(
                        value = busqueda,
                        onValueChange = alBuscar,
                        label = { Text(stringResource(R.string.search_goods)) },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        (listOf(categoriaTodas) + categorias).forEach { categoria ->
                            FilterChip(
                                selected = categoriaSeleccionada == categoria,
                                onClick = { alCambiarCategoria(categoria) },
                                label = { Text(categoria) }
                            )
                        }
                    }
                }
            }
            item {
                Column {
                    Text(stringResource(R.string.goods_count, bienes.size))
                    Text(stringResource(R.string.units_count, bienes.sumOf { it.cantidad.toLong() }))
                    Text(stringResource(R.string.low_stock_count, bienes.count { it.cantidad <= 3 }))
                    Text(stringResource(R.string.results_count, resultados.size))
                }
            }

            if (resultados.isEmpty()) {
                item {
                    Text(
                        if (bienes.isEmpty()) stringResource(R.string.empty_inventory)
                        else stringResource(R.string.no_search_results)
                    )
                }
            }

            items(resultados, key = { it.id }) { bien ->
                TarjetaBien(
                    bien = bien,
                    alConsultar = { alConsultar(bien) },
                    alEditar = { alEditar(bien) },
                    alEliminar = { alEliminar(bien) }
                )
            }

            if (ultimoResumen.isNotEmpty()) {
                item { ResumenBien(ultimoResumen) }
            }
        }

        Button(
            onClick = alRegistrar,
            modifier = Modifier.align(Alignment.End).fillMaxWidth().padding(bottom = 8.dp),
            shape = RoundedCornerShape(12.dp)
        ) {
            Text(stringResource(R.string.add_item))
        }
    }
}

// Muestra los datos en la lista y mantiene los accesos directos a editar y eliminar.
@Composable
private fun TarjetaBien(
    bien: Bien,
    alConsultar: () -> Unit,
    alEditar: () -> Unit,
    alEliminar: () -> Unit
) {
    val descripcionDetalle = stringResource(R.string.open_details_for, bien.nombre)
    val descripcionEdicion = stringResource(R.string.edit_item_named, bien.nombre)
    val descripcionEliminacion = stringResource(R.string.delete_item_named, bien.nombre)
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = fondoTarjeta)
    ) {
        Column(Modifier.padding(horizontal = 14.dp, vertical = 8.dp)) {
            Text(bien.codigo, style = MaterialTheme.typography.labelLarge, color = moradoInventario)
            Text(bien.nombre, style = MaterialTheme.typography.titleMedium,
                modifier = Modifier.semantics { heading() })
            Text(stringResource(R.string.item_category_quantity, bien.categoria, bien.cantidad))
            Text(stringResource(R.string.donor_value, bien.donante))
            Text(stringResource(R.string.condition_value, bien.estado))
            Text(estadoStockTexto(bien.cantidad))
            TextButton(
                onClick = alConsultar,
                modifier = Modifier.semantics {
                    contentDescription = descripcionDetalle
                }
            ) { Text(stringResource(R.string.open_details)) }
            Row {
                TextButton(
                    onClick = alEditar,
                    modifier = Modifier.semantics {
                        contentDescription = descripcionEdicion
                    }
                ) { Text(stringResource(R.string.edit)) }
                TextButton(
                    onClick = alEliminar,
                    modifier = Modifier.semantics {
                        contentDescription = descripcionEliminacion
                    }
                ) { Text(stringResource(R.string.delete)) }
            }
        }
    }
}

// Abre una ficha con la información actual del bien seleccionado.
@Composable
private fun DetalleBien(bien: Bien, alEditar: () -> Unit, alEliminar: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize()
            .verticalScroll(rememberScrollState()).padding(22.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(bien.nombre, style = MaterialTheme.typography.headlineSmall)
        Text(stringResource(R.string.item_information))
        DatoDetalle(stringResource(R.string.code), bien.codigo)
        DatoDetalle(stringResource(R.string.quantity), stringResource(R.string.quantity_units, bien.cantidad))
        DatoDetalle(
            etiqueta = stringResource(R.string.optional_observations),
            valor = bien.observaciones.ifBlank { stringResource(R.string.no_observations) }
        )
        DatoDetalle(stringResource(R.string.condition_label), bien.estado)
        DatoDetalle(stringResource(R.string.stock_label), estadoStockTexto(bien.cantidad))

        // IMPORTANTE: datos relacionados que llegan de las tablas categorias y donantes.
        Text(stringResource(R.string.related_data), style = MaterialTheme.typography.titleMedium,
            modifier = Modifier.semantics { heading() })
        DatoDetalle(
            etiqueta = stringResource(R.string.category),
            valor = listOf(bien.categoria, bien.categoriaDescripcion)
                .filter { it.isNotBlank() }.joinToString("\n")
        )
        DatoDetalle(
            etiqueta = stringResource(R.string.donor),
            valor = listOf(bien.donante, bien.donanteTipo, bien.donanteContacto)
                .filter { it.isNotBlank() }.joinToString("\n")
        )

        Button(onClick = alEditar, modifier = Modifier.fillMaxWidth()) {
            Text(stringResource(R.string.edit_item))
        }
        OutlinedButton(onClick = alEliminar, modifier = Modifier.fillMaxWidth()) {
            Text(stringResource(R.string.delete_item))
        }
    }
}

// Presenta cada campo del detalle con su etiqueta.
@Composable
private fun DatoDetalle(etiqueta: String, valor: String) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = fondoTarjeta)
    ) {
        Column(Modifier.padding(14.dp)) {
            Text(etiqueta, style = MaterialTheme.typography.bodySmall)
            Text(valor, style = MaterialTheme.typography.titleMedium)
        }
    }
}

// IMPORTANTE: formulario de registro y edición del bien.
// La categoría y el donante se eligen de sus tablas y se guarda su id.
@Composable
fun FormularioBien(
    bienActual: Bien?,
    categorias: List<Categoria>,
    donantes: List<Donante>,
    alGuardar: (String, Int, Int, String, Int, String) -> Unit,
    alCancelar: () -> Unit
) {
    val idBien = bienActual?.id
    var nombre by rememberSaveable(idBien) {
        mutableStateOf(bienActual?.nombre.orEmpty())
    }
    var categoriaId by rememberSaveable(idBien) {
        mutableIntStateOf(bienActual?.categoriaId ?: 0)
    }
    var cantidadTexto by rememberSaveable(idBien) {
        mutableStateOf(bienActual?.cantidad?.toString().orEmpty())
    }
    var estadoBien by rememberSaveable(idBien) {
        mutableStateOf(bienActual?.estado ?: "Bueno")
    }
    var donanteId by rememberSaveable(idBien) {
        mutableIntStateOf(bienActual?.donanteId ?: 0)
    }
    var observaciones by rememberSaveable(idBien) {
        mutableStateOf(bienActual?.observaciones.orEmpty())
    }
    var intentoGuardar by rememberSaveable(idBien) { mutableStateOf(false) }

    // Los mensajes se actualizan al corregir los datos tras el primer intento.
    val errores = if (intentoGuardar) {
        validarBien(nombre, categoriaId, cantidadTexto, donanteId, observaciones)
    } else {
        ErroresBien()
    }

    Column(
        modifier = Modifier.fillMaxSize().imePadding()
            .verticalScroll(rememberScrollState()).padding(horizontal = 16.dp, vertical = 8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(
            text = if (bienActual == null) stringResource(R.string.register_title) else stringResource(R.string.edit_title),
            style = MaterialTheme.typography.headlineSmall,
            modifier = Modifier.semantics { heading() }
        )
        Text(
            text = bienActual?.let { stringResource(R.string.locked_code_value, it.codigo) }
                ?: stringResource(R.string.new_goods_code_hint),
            style = MaterialTheme.typography.bodyMedium
        )
        CampoBien(nombre, { nombre = it }, stringResource(R.string.item_name), errores.nombre)
        SelectorRegistro(
            titulo = stringResource(R.string.category),
            opciones = categorias.map { it.id to it.nombre },
            seleccionado = categoriaId,
            textoVacio = stringResource(R.string.no_categories_yet),
            error = errores.categoria,
            alSeleccionar = { categoriaId = it }
        )
        CampoBien(
            cantidadTexto,
            { cantidadTexto = it },
            stringResource(R.string.quantity),
            errores.cantidad,
            KeyboardType.Number
        )
        SelectorRegistro(
            titulo = stringResource(R.string.donor),
            opciones = donantes.map { it.id to it.nombre },
            seleccionado = donanteId,
            textoVacio = stringResource(R.string.no_donors_yet),
            error = errores.donante,
            alSeleccionar = { donanteId = it }
        )

        SelectorEstado(
            estado = estadoBien,
            estadoOriginal = bienActual?.estado,
            alSeleccionar = { estadoBien = it }
        )

        OutlinedTextField(
            value = observaciones,
            onValueChange = { observaciones = it },
            label = { Text(stringResource(R.string.optional_observations)) },
            minLines = 2,
            maxLines = 4,
            modifier = Modifier.fillMaxWidth(),
            isError = errores.observaciones.isNotEmpty(),
            supportingText = {
                Text(
                    errores.observaciones.ifBlank {
                        stringResource(R.string.observation_length, observaciones.length)
                    },
                    modifier = Modifier.semantics {
                        liveRegion = androidx.compose.ui.semantics.LiveRegionMode.Polite
                    }
                )
            }
        )

        BotonGuardarBien(
            texto = if (bienActual == null) stringResource(R.string.register) else stringResource(R.string.save_changes),
            alPulsar = {
                intentoGuardar = true
                val resultado = validarBien(nombre, categoriaId, cantidadTexto, donanteId, observaciones)

                if (resultado.esValido()) {
                    alGuardar(
                        nombre.trim(),
                        categoriaId,
                        cantidadTexto.trim().toInt(),
                        estadoBien,
                        donanteId,
                        observaciones.trim()
                    )
                }
            }
        )
        OutlinedButton(onClick = alCancelar, modifier = Modifier.fillMaxWidth()) {
            Text(stringResource(R.string.cancel))
        }
    }
}

// IMPORTANTE: menú desplegable para elegir un registro de otra tabla (categoría o donante).
// Cada opción es un par (id, nombre); al elegir se devuelve el id.
@Composable
private fun SelectorRegistro(
    titulo: String,
    opciones: List<Pair<Int, String>>,
    seleccionado: Int,
    textoVacio: String,
    error: String,
    alSeleccionar: (Int) -> Unit
) {
    var menuAbierto by remember { mutableStateOf(false) }
    val textoSeleccionar = stringResource(R.string.select_option, titulo.lowercase())
    val nombreActual = opciones.find { it.first == seleccionado }?.second ?: textoSeleccionar
    val descripcion = stringResource(R.string.select_option_current, titulo, nombreActual)

    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Text(titulo, style = MaterialTheme.typography.labelLarge)

        // Si la tabla está vacía se avisa en vez de mostrar un menú sin opciones.
        if (opciones.isEmpty()) {
            Text(textoVacio, style = MaterialTheme.typography.bodySmall)
        } else {
            Box(modifier = Modifier.fillMaxWidth()) {
                OutlinedButton(
                    onClick = { menuAbierto = true },
                    modifier = Modifier.fillMaxWidth().semantics {
                        role = Role.Button
                        contentDescription = descripcion
                    }
                ) {
                    Text(nombreActual)
                }

                DropdownMenu(
                    expanded = menuAbierto,
                    onDismissRequest = { menuAbierto = false }
                ) {
                    opciones.forEach { (id, nombre) ->
                        DropdownMenuItem(
                            text = { Text(nombre) },
                            onClick = {
                                alSeleccionar(id)
                                menuAbierto = false
                            }
                        )
                    }
                }
            }
        }

        if (error.isNotEmpty()) {
            Text(
                text = error,
                color = MaterialTheme.colorScheme.error,
                style = MaterialTheme.typography.bodySmall,
                modifier = Modifier.semantics {
                    liveRegion = androidx.compose.ui.semantics.LiveRegionMode.Polite
                }
            )
        }
    }
}

@Composable
private fun SelectorEstado(
    estado: String,
    estadoOriginal: String?,
    alSeleccionar: (String) -> Unit
) {
    var menuAbierto by remember { mutableStateOf(false) }
    val opciones = (ESTADOS_BIEN + listOfNotNull(estadoOriginal?.takeIf(String::isNotBlank))).distinct()
    val descripcion = stringResource(R.string.select_condition, estado)

    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Text(stringResource(R.string.condition_label), style = MaterialTheme.typography.labelLarge)
        Box(modifier = Modifier.fillMaxWidth()) {
            OutlinedButton(
                onClick = { menuAbierto = true },
                modifier = Modifier.fillMaxWidth().semantics {
                    role = Role.Button
                    contentDescription = descripcion
                }
            ) {
                Text(estado)
            }
            DropdownMenu(expanded = menuAbierto, onDismissRequest = { menuAbierto = false }) {
                opciones.forEach { opcion ->
                    DropdownMenuItem(
                        text = { Text(opcion) },
                        onClick = {
                            alSeleccionar(opcion)
                            menuAbierto = false
                        }
                    )
                }
            }
        }
    }
}

// Reutiliza el campo de texto y coloca su mensaje de error debajo.
@Composable
fun CampoBien(
    valor: String,
    alCambiar: (String) -> Unit,
    etiqueta: String,
    error: String,
    tipoTeclado: KeyboardType = KeyboardType.Text
) {
    OutlinedTextField(
        value = valor,
        onValueChange = alCambiar,
        label = { Text(etiqueta) },
        modifier = Modifier.fillMaxWidth(),
        singleLine = true,
        isError = error.isNotEmpty(),
        supportingText = {
            if (error.isNotEmpty()) Text(
                error,
                modifier = Modifier.semantics {
                    liveRegion = androidx.compose.ui.semantics.LiveRegionMode.Polite
                }
            )
        },
        keyboardOptions = KeyboardOptions(keyboardType = tipoTeclado)
    )
}

// Reutiliza el botón para registrar o guardar una edición.
@Composable
fun BotonGuardarBien(texto: String, alPulsar: () -> Unit) {
    Button(onClick = alPulsar, modifier = Modifier.fillMaxWidth()) {
        Text(texto)
    }
}

// Presenta por separado el resumen del último bien guardado.
@Composable
fun ResumenBien(resumen: String) {
    HorizontalDivider()
    Text(stringResource(R.string.last_entry))
    Text(resumen)
}

// Muestra los campos y el botón del inicio de sesión.
@Preview(
    name = "Inicio de sesión",
    showBackground = true,
    widthDp = 360,
    heightDp = 640
)
@Composable
private fun VistaPreviaAcceso() {
    MaterialTheme(colorScheme = lightColorScheme(primary = moradoInventario)) {
        Surface(modifier = Modifier.fillMaxSize()) {
            PantallaAcceso(ultimoUsuario = "", mensajeError = "", segundosBloqueo = 0, alIngresar = { _, _ -> })
        }
    }
}

// Muestra el formulario inicial con el selector y las observaciones.
@Preview(
    name = "Registro de bienes",
    showBackground = true,
    widthDp = 360,
    heightDp = 720
)
@Composable
private fun VistaPreviaRegistro() {
    MaterialTheme(colorScheme = lightColorScheme(primary = moradoInventario)) {
        Surface(modifier = Modifier.fillMaxSize()) {
            FormularioBien(
                bienActual = null,
                categorias = listOf(Categoria(1, "Ropa"), Categoria(2, "Alimentos")),
                donantes = listOf(Donante(1, "Comunidad San Juan")),
                alGuardar = { _, _, _, _, _, _ -> },
                alCancelar = {}
            )
        }
    }
}
