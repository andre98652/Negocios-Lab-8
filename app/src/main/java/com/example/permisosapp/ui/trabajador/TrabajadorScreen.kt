package com.example.permisosapp.ui.trabajador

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
import com.example.permisosapp.data.entity.TrabajadorEntity
import com.example.permisosapp.ui.components.AppTopBar
import com.example.permisosapp.ui.components.EstadoChip
import com.example.permisosapp.ui.dependencia.DependenciaViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TrabajadorScreen(
    viewModel: TrabajadorViewModel,
    dependenciaViewModel: DependenciaViewModel,
    onBack: () -> Unit
) {
    val trabajadores by viewModel.trabajadores.collectAsState()
    val dependencias by dependenciaViewModel.dependencias.collectAsState()
    val dependenciasActivas = dependencias.filter { it.estadoRegistro == "A" }

    // trabajador actualmente seleccionado en la lista (para modificar / inactivar / eliminar)
    var trabajadorSeleccionado by remember { mutableStateOf<TrabajadorEntity?>(null) }

    // estado del diálogo de alta/edición
    var mostrarDialogo by remember { mutableStateOf(false) }
    var esEdicion by remember { mutableStateOf(false) }

    // campos del diálogo
    var dlgCodigo by remember { mutableStateOf("") }
    var dlgNombres by remember { mutableStateOf("") }
    var dlgDependenciaSel by remember { mutableStateOf<DependenciaEntity?>(null) }
    var dlgEstado by remember { mutableStateOf("A") }

    // sub-diálogo para elegir dependencia dentro del diálogo principal
    var mostrarDialogoDependencia by remember { mutableStateOf(false) }

    fun abrirDialogoNuevo() {
        esEdicion = false
        dlgCodigo = ""
        dlgNombres = ""
        dlgDependenciaSel = null
        dlgEstado = "A"
        mostrarDialogo = true
    }

    fun abrirDialogoEditar() {
        val t = trabajadorSeleccionado ?: return
        esEdicion = true
        dlgCodigo = t.codigo
        dlgNombres = t.nombres
        dlgDependenciaSel = dependencias.firstOrNull { it.codigo == t.dependenciaCodigo }
        dlgEstado = t.estadoRegistro
        mostrarDialogo = true
    }

    fun guardarDesdeDialogo() {
        if (dlgCodigo.isBlank() || dlgNombres.isBlank()) return

        val id = if (esEdicion) trabajadorSeleccionado?.id ?: 0 else 0

        viewModel.guardar(
            codigo = dlgCodigo,
            nombres = dlgNombres,
            dependenciaCodigo = dlgDependenciaSel?.codigo,
            estado = dlgEstado,
            id = id
        )

        mostrarDialogo = false
        trabajadorSeleccionado = null
    }

    Scaffold(
        topBar = {
            AppTopBar(
                title = "Trabajadores",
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

            // ---- Tarjeta de cabecera ----
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surface
                ),
                elevation = CardDefaults.cardElevation(2.dp)
            ) {
                Column(Modifier.padding(16.dp)) {
                    Text("Trabajadores", fontWeight = FontWeight.Bold)
                    Text(
                        "Listado (ordenado por apellido)",
                        style = MaterialTheme.typography.bodySmall
                    )
                    Text(
                        "Ejemplo de cómo se vería el mantenimiento de trabajadores.",
                        style = MaterialTheme.typography.bodySmall
                    )
                }
            }

            Spacer(Modifier.height(16.dp))

            Text(
                "LISTADO",
                fontWeight = FontWeight.SemiBold,
                style = MaterialTheme.typography.labelLarge
            )

            Spacer(Modifier.height(8.dp))

            // ---- Lista de trabajadores ----
            LazyColumn(
                modifier = Modifier.weight(1f, fill = true)
            ) {
                items(trabajadores) { trab ->
                    val depNombre = dependencias
                        .firstOrNull { it.codigo == trab.dependenciaCodigo }
                        ?.nombre ?: "-"

                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp)
                            .clickable {
                                trabajadorSeleccionado = trab
                            },
                        elevation = CardDefaults.cardElevation(1.dp)
                    ) {
                        Column(Modifier.padding(12.dp)) {
                            Text(
                                "${trab.codigo} - ${trab.nombres}",
                                fontWeight = FontWeight.SemiBold
                            )
                            Text(
                                "Dependencia: $depNombre",
                                style = MaterialTheme.typography.bodySmall
                            )
                            Spacer(Modifier.height(4.dp))
                            EstadoChip(trab.estadoRegistro)
                        }
                    }
                }
            }

            Spacer(Modifier.height(8.dp))

            // ---- Botones inferiores ----
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 8.dp)
            ) {
                // Fila 1: Adicionar / Modificar / Eliminar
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
                        onClick = { if (trabajadorSeleccionado != null) abrirDialogoEditar() },
                        modifier = Modifier.weight(1f)
                    ) {
                        Text("Modificar")
                    }

                    OutlinedButton(
                        onClick = {
                            trabajadorSeleccionado?.let {
                                viewModel.marcarEliminado(it.id)
                                trabajadorSeleccionado = null
                            }
                        },
                        modifier = Modifier.weight(1f)
                    ) {
                        Text("Eliminar")
                    }
                }

                Spacer(Modifier.height(8.dp))

                // Fila 2: Inactivar / Reactivar / Buscar
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    OutlinedButton(
                        onClick = {
                            trabajadorSeleccionado?.let {
                                viewModel.inactivar(it.id)
                            }
                        },
                        modifier = Modifier.weight(1f)
                    ) {
                        Text("Inactivar")
                    }

                    OutlinedButton(
                        onClick = {
                            trabajadorSeleccionado?.let {
                                viewModel.reactivar(it.id)
                            }
                        },
                        modifier = Modifier.weight(1f)
                    ) {
                        Text("Reactivar")
                    }

                    OutlinedButton(
                        onClick = {
                            // aquí podrías implementar búsqueda más adelante
                        },
                        modifier = Modifier.weight(1f)
                    ) {
                        Text("Buscar")
                    }
                }
            }
        }

        // ---- Diálogo de alta / edición ----
        if (mostrarDialogo) {
            AlertDialog(
                onDismissRequest = { mostrarDialogo = false },
                title = {
                    Text(if (esEdicion) "Modificar trabajador" else "Nuevo trabajador")
                },
                text = {
                    Column {
                        OutlinedTextField(
                            value = dlgCodigo,
                            onValueChange = { dlgCodigo = it },
                            label = { Text("Código") },
                            modifier = Modifier.fillMaxWidth()
                        )

                        Spacer(Modifier.height(8.dp))

                        OutlinedTextField(
                            value = dlgNombres,
                            onValueChange = { dlgNombres = it },
                            label = { Text("Nombres") },
                            modifier = Modifier.fillMaxWidth()
                        )

                        Spacer(Modifier.height(8.dp))

                        // Dependencia (selector de activas)
                        OutlinedTextField(
                            value = dlgDependenciaSel?.let { "${it.codigo} - ${it.nombre}" } ?: "",
                            onValueChange = {},
                            label = { Text("Dependencia") },
                            modifier = Modifier.fillMaxWidth(),
                            readOnly = true,
                            trailingIcon = {
                                TextButton(onClick = { mostrarDialogoDependencia = true }) {
                                    Text("Seleccionar")
                                }
                            }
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

        // ---- Diálogo de selección de dependencia (dentro del otro diálogo) ----
        if (mostrarDialogoDependencia) {
            AlertDialog(
                onDismissRequest = { mostrarDialogoDependencia = false },
                title = { Text("Seleccionar dependencia") },
                text = {
                    Column {
                        if (dependenciasActivas.isEmpty()) {
                            Text("No hay dependencias activas.")
                        } else {
                            LazyColumn {
                                items(dependenciasActivas) { dep ->
                                    Text(
                                        text = "${dep.codigo} - ${dep.nombre}",
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .clickable {
                                                dlgDependenciaSel = dep
                                                mostrarDialogoDependencia = false
                                            }
                                            .padding(8.dp)
                                    )
                                }
                            }
                        }
                    }
                },
                confirmButton = {
                    TextButton(onClick = { mostrarDialogoDependencia = false }) {
                        Text("Cerrar")
                    }
                }
            )
        }
    }
}


@Composable
fun TrabajadorItem(
    trabajador: TrabajadorEntity,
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
            Text(text = "${trabajador.codigo} - ${trabajador.nombres}")
            Text(text = "Dep.: ${trabajador.dependenciaCodigo ?: "-"}")
            Text(text = "Estado: ${trabajador.estadoRegistro}")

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



