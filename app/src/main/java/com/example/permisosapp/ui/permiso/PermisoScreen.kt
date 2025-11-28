package com.example.permisosapp.ui.permiso

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.permisosapp.data.entity.DependenciaEntity
import com.example.permisosapp.data.entity.PermisoEntity
import com.example.permisosapp.data.entity.TrabajadorEntity
import com.example.permisosapp.data.entity.TipoPermisoEntity
import com.example.permisosapp.ui.components.AppTopBar   // 👈 asegúrate de tener este composable
import com.example.permisosapp.ui.components.EstadoChip // 👈 el mismo chip que usas en Trabajadores
import com.example.permisosapp.ui.dependencia.DependenciaViewModel
import com.example.permisosapp.ui.tippermiso.TipoPermisoViewModel
import com.example.permisosapp.ui.trabajador.TrabajadorViewModel
import java.time.LocalDate

@RequiresApi(Build.VERSION_CODES.O)
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PermisoScreen(
    viewModel: PermisoViewModel,
    trabajadorViewModel: TrabajadorViewModel,
    tipoPermisoViewModel: TipoPermisoViewModel,
    dependenciaViewModel: DependenciaViewModel,
    onBack: () -> Unit
) {
    val permisos by viewModel.permisos.collectAsState()

    val trabajadores by trabajadorViewModel.trabajadores.collectAsState()
    val trabajadoresActivos = trabajadores.filter { it.estadoRegistro == "A" }

    val tiposPermiso by tipoPermisoViewModel.tipos.collectAsState()
    val tiposPermisoActivos = tiposPermiso.filter { it.estadoRegistro == "A" }

    val dependencias by dependenciaViewModel.dependencias.collectAsState()

    // permiso seleccionado en la lista
    var permisoSeleccionado by remember { mutableStateOf<PermisoEntity?>(null) }

    // estado del diálogo de alta/edición
    var mostrarDialogo by remember { mutableStateOf(false) }
    var esEdicion by remember { mutableStateOf(false) }

    // campos del diálogo
    var dlgNumeroPermiso by remember { mutableStateOf("") }
    var dlgTrabajadorSel by remember { mutableStateOf<TrabajadorEntity?>(null) }
    var dlgTipoPermisoSel by remember { mutableStateOf<TipoPermisoEntity?>(null) }
    var dlgDependenciaCodigo by remember { mutableStateOf("") }
    var dlgFecha by remember { mutableStateOf(LocalDate.now().toString()) }
    var dlgHorasTexto by remember { mutableStateOf("") }
    var dlgEstado by remember { mutableStateOf("A") }

    // diálogos para seleccionar trabajador / tipo
    var mostrarDialogoTrabajador by remember { mutableStateOf(false) }
    var mostrarDialogoTipoPermiso by remember { mutableStateOf(false) }

    // texto bonito de dependencia (código + nombre)
    val dlgDependenciaTexto = remember(dlgDependenciaCodigo, dependencias) {
        if (dlgDependenciaCodigo.isNotBlank()) {
            val dep = dependencias.firstOrNull { it.codigo == dlgDependenciaCodigo }
            if (dep != null) "${dep.codigo} - ${dep.nombre}" else dlgDependenciaCodigo
        } else ""
    }

    fun abrirDialogoNuevo() {
        esEdicion = false
        dlgNumeroPermiso = ""
        dlgTrabajadorSel = null
        dlgTipoPermisoSel = null
        dlgDependenciaCodigo = ""
        dlgFecha = LocalDate.now().toString()
        dlgHorasTexto = ""
        dlgEstado = "A"
        mostrarDialogo = true
    }

    fun abrirDialogoEditar() {
        val p = permisoSeleccionado ?: return
        esEdicion = true
        dlgNumeroPermiso = p.numeroPermiso
        dlgTrabajadorSel = trabajadores.firstOrNull { it.codigo == p.trabajadorCodigo }
        dlgTipoPermisoSel = tiposPermiso.firstOrNull { it.codigo == p.tipoPermisoCodigo }
        dlgDependenciaCodigo = p.dependenciaCodigo
        dlgFecha = p.fecha
        dlgHorasTexto = p.horas.toString()
        dlgEstado = p.estadoRegistro
        mostrarDialogo = true
    }

    fun guardarDesdeDialogo() {
        val trabajador = dlgTrabajadorSel
        val tipo = dlgTipoPermisoSel
        val horas = dlgHorasTexto.toIntOrNull() ?: 0

        if (dlgNumeroPermiso.isBlank() || trabajador == null || tipo == null) return

        val id = if (esEdicion) permisoSeleccionado?.id ?: 0 else 0

        viewModel.guardar(
            numeroPermiso = dlgNumeroPermiso,
            trabajadorCodigo = trabajador.codigo,
            tipoPermisoCodigo = tipo.codigo,
            dependenciaCodigo = dlgDependenciaCodigo,
            fecha = dlgFecha,
            horas = horas,
            estado = dlgEstado,
            id = id
        )

        mostrarDialogo = false
        permisoSeleccionado = null
    }

    Scaffold(
        topBar = {
            AppTopBar(
                title = "Registro de permisos",
                showBack = true,
                onBack = onBack
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .padding(16.dp)
        ) {

            // ---- Tarjeta cabecera ----
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surface
                ),
                elevation = CardDefaults.cardElevation(2.dp)
            ) {
                Column(Modifier.padding(16.dp)) {
                    Text("Registro de permiso", fontWeight = FontWeight.Bold)
                    Text(
                        "Módulo transaccional",
                        style = MaterialTheme.typography.bodySmall
                    )
                    Text(
                        "Ejemplo de formulario para registrar un permiso de un trabajador.",
                        style = MaterialTheme.typography.bodySmall
                    )
                }
            }

            Spacer(Modifier.height(16.dp))

            Text(
                "LISTADO DE PERMISOS",
                fontWeight = FontWeight.SemiBold,
                style = MaterialTheme.typography.labelLarge
            )

            Spacer(Modifier.height(8.dp))

            // ---- Lista de permisos ----
            LazyColumn(
                modifier = Modifier.weight(1f, fill = true)
            ) {
                items(permisos) { permiso ->
                    val trab = trabajadores.firstOrNull { it.codigo == permiso.trabajadorCodigo }
                    val tipo = tiposPermiso.firstOrNull { it.codigo == permiso.tipoPermisoCodigo }
                    val dep = dependencias.firstOrNull { it.codigo == permiso.dependenciaCodigo }

                    val trabajadorTexto = trab?.let { "${it.codigo} - ${it.nombres}" }
                        ?: permiso.trabajadorCodigo
                    val tipoTexto = tipo?.let { "${it.codigo} - ${it.nombre}" }
                        ?: permiso.tipoPermisoCodigo
                    val depTexto = dep?.let { "${it.codigo} - ${it.nombre}" }
                        ?: permiso.dependenciaCodigo

                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp)
                            .clickable { permisoSeleccionado = permiso },
                        elevation = CardDefaults.cardElevation(1.dp)
                    ) {
                        Column(Modifier.padding(12.dp)) {
                            Text(
                                "N° ${permiso.numeroPermiso}",
                                fontWeight = FontWeight.SemiBold
                            )
                            Text("Trabajador: $trabajadorTexto",
                                style = MaterialTheme.typography.bodySmall)
                            Text("Tipo: $tipoTexto",
                                style = MaterialTheme.typography.bodySmall)
                            Text("Dependencia: $depTexto",
                                style = MaterialTheme.typography.bodySmall)
                            Text(
                                "Fecha: ${permiso.fecha}  •  Horas: ${permiso.horas}",
                                style = MaterialTheme.typography.bodySmall
                            )
                            Spacer(Modifier.height(4.dp))
                            EstadoChip(permiso.estadoRegistro)
                        }
                    }
                }
            }

            Spacer(Modifier.height(8.dp))

            // ---- Botonera inferior ----
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 8.dp)
            ) {
                // Fila 1
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Button(
                        onClick = { abrirDialogoNuevo() },
                        modifier = Modifier.weight(1f)
                    ) {
                        Text("Adicionar")
                    }

                    OutlinedButton(
                        onClick = { if (permisoSeleccionado != null) abrirDialogoEditar() },
                        modifier = Modifier.weight(1f)
                    ) {
                        Text("Modificar")
                    }

                    OutlinedButton(
                        onClick = {
                            permisoSeleccionado?.let {
                                viewModel.marcarEliminado(it.id)
                                permisoSeleccionado = null
                            }
                        },
                        modifier = Modifier.weight(1f)
                    ) {
                        Text("Eliminar")
                    }
                }

                Spacer(Modifier.height(8.dp))

                // Fila 2
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    OutlinedButton(
                        onClick = {
                            permisoSeleccionado?.let {
                                viewModel.inactivar(it.id)
                            }
                        },
                        modifier = Modifier.weight(1f)
                    ) {
                        Text("Inactivar")
                    }

                    OutlinedButton(
                        onClick = {
                            permisoSeleccionado?.let {
                                viewModel.reactivar(it.id)
                            }
                        },
                        modifier = Modifier.weight(1f)
                    ) {
                        Text("Reactivar")
                    }

                    OutlinedButton(
                        onClick = {
                            // Aquí podrías implementar búsqueda más adelante
                        },
                        modifier = Modifier.weight(1f)
                    ) {
                        Text("Buscar")
                    }
                }
            }
        }

        // ---------- DIÁLOGO PRINCIPAL (alta/edición) ----------
        if (mostrarDialogo) {
            AlertDialog(
                onDismissRequest = { mostrarDialogo = false },
                title = {
                    Text(if (esEdicion) "Modificar permiso" else "Nuevo permiso")
                },
                text = {
                    Column {
                        OutlinedTextField(
                            value = dlgNumeroPermiso,
                            onValueChange = { dlgNumeroPermiso = it },
                            label = { Text("N° de permiso") },
                            modifier = Modifier.fillMaxWidth()
                        )

                        Spacer(Modifier.height(8.dp))

                        // Trabajador
                        OutlinedTextField(
                            value = dlgTrabajadorSel?.let { "${it.codigo} - ${it.nombres}" } ?: "",
                            onValueChange = {},
                            label = { Text("Trabajador") },
                            modifier = Modifier.fillMaxWidth(),
                            readOnly = true,
                            trailingIcon = {
                                TextButton(onClick = { mostrarDialogoTrabajador = true }) {
                                    Text("Buscar")
                                }
                            }
                        )

                        Spacer(Modifier.height(8.dp))

                        // Tipo de permiso
                        OutlinedTextField(
                            value = dlgTipoPermisoSel?.let { "${it.codigo} - ${it.nombre}" } ?: "",
                            onValueChange = {},
                            label = { Text("Tipo de permiso") },
                            modifier = Modifier.fillMaxWidth(),
                            readOnly = true,
                            trailingIcon = {
                                TextButton(onClick = { mostrarDialogoTipoPermiso = true }) {
                                    Text("Buscar")
                                }
                            }
                        )

                        Spacer(Modifier.height(8.dp))

                        // Dependencia (automática desde trabajador)
                        OutlinedTextField(
                            value = dlgDependenciaTexto,
                            onValueChange = {},
                            label = { Text("Dependencia") },
                            modifier = Modifier.fillMaxWidth(),
                            readOnly = true
                        )

                        Spacer(Modifier.height(8.dp))

                        OutlinedTextField(
                            value = dlgFecha,
                            onValueChange = { dlgFecha = it },
                            label = { Text("Fecha (yyyy-MM-dd)") },
                            modifier = Modifier.fillMaxWidth(),
                            placeholder = { Text("2025-11-28") }
                        )

                        Spacer(Modifier.height(8.dp))

                        OutlinedTextField(
                            value = dlgHorasTexto,
                            onValueChange = { dlgHorasTexto = it.filter { ch -> ch.isDigit() } },
                            label = { Text("Horas") },
                            modifier = Modifier.fillMaxWidth()
                        )

                        Spacer(Modifier.height(8.dp))

                        OutlinedTextField(
                            value = dlgEstado,
                            onValueChange = { dlgEstado = it },
                            label = { Text("Estado (A/I/*)") },
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                },
                confirmButton = {
                    TextButton(onClick = { guardarDesdeDialogo() }) {
                        Text("Guardar")
                    }
                },
                dismissButton = {
                    TextButton(onClick = { mostrarDialogo = false }) {
                        Text("Cancelar")
                    }
                }
            )
        }

        // ---------- DIÁLOGO SELECCIÓN TRABAJADOR ----------
        if (mostrarDialogoTrabajador) {
            AlertDialog(
                onDismissRequest = { mostrarDialogoTrabajador = false },
                title = { Text("Seleccionar trabajador") },
                text = {
                    Column {
                        if (trabajadoresActivos.isEmpty()) {
                            Text("No hay trabajadores activos.")
                        } else {
                            LazyColumn {
                                items(trabajadoresActivos) { trab ->
                                    Text(
                                        text = "${trab.codigo} - ${trab.nombres}",
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .clickable {
                                                dlgTrabajadorSel = trab
                                                dlgDependenciaCodigo = trab.dependenciaCodigo ?: ""
                                                mostrarDialogoTrabajador = false
                                            }
                                            .padding(8.dp)
                                    )
                                }
                            }
                        }
                    }
                },
                confirmButton = {
                    TextButton(onClick = { mostrarDialogoTrabajador = false }) {
                        Text("Cerrar")
                    }
                }
            )
        }

        // ---------- DIÁLOGO SELECCIÓN TIPO PERMISO ----------
        if (mostrarDialogoTipoPermiso) {
            AlertDialog(
                onDismissRequest = { mostrarDialogoTipoPermiso = false },
                title = { Text("Seleccionar tipo de permiso") },
                text = {
                    Column {
                        if (tiposPermisoActivos.isEmpty()) {
                            Text("No hay tipos de permiso activos.")
                        } else {
                            LazyColumn {
                                items(tiposPermisoActivos) { tipo ->
                                    Text(
                                        text = "${tipo.codigo} - ${tipo.nombre}",
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .clickable {
                                                dlgTipoPermisoSel = tipo
                                                mostrarDialogoTipoPermiso = false
                                            }
                                            .padding(8.dp)
                                    )
                                }
                            }
                        }
                    }
                },
                confirmButton = {
                    TextButton(onClick = { mostrarDialogoTipoPermiso = false }) {
                        Text("Cerrar")
                    }
                }
            )
        }
    }
}


@Composable
fun PermisoItem(
    permiso: PermisoEntity,
    onEditar: () -> Unit,
    onInactivar: () -> Unit,
    onReactivar: () -> Unit,
    onEliminar: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp)
            .clickable { onEditar() }
    ) {
        Column(modifier = Modifier.padding(8.dp)) {
            Text(text = "N° ${permiso.numeroPermiso}")
            Text(text = "Trabajador: ${permiso.trabajadorCodigo}")
            Text(text = "Tipo: ${permiso.tipoPermisoCodigo}")
            Text(text = "Dep.: ${permiso.dependenciaCodigo}")
            Text(text = "Fecha: ${permiso.fecha} - Horas: ${permiso.horas}")
            Text(text = "Estado: ${permiso.estadoRegistro}")

            Spacer(Modifier.height(4.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                TextButton(onClick = onEditar) { Text("Modificar") }
                TextButton(onClick = onInactivar) { Text("Inactivar") }
                TextButton(onClick = onReactivar) { Text("Reactivar") }
                TextButton(onClick = onEliminar) { Text("Eliminar *") }
            }
        }
    }
}
