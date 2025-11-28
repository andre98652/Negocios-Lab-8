package com.example.permisosapp.ui.dependencia

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.permisosapp.data.entity.DependenciaEntity

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DependenciaScreen(
    viewModel: DependenciaViewModel,
    onBack: () -> Unit
) {
    val dependencias by viewModel.dependencias.collectAsState()

    var codigo by remember { mutableStateOf("") }
    var nombre by remember { mutableStateOf("") }
    var estado by remember { mutableStateOf("A") }
    var idEditando by remember { mutableStateOf(0) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Dependencias") },
                navigationIcon = {
                    TextButton(onClick = onBack) {
                        Text("Atrás")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
        ) {

            // -------- FORMULARIO --------
            OutlinedTextField(
                value = codigo,
                onValueChange = { codigo = it },
                label = { Text("Código") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(Modifier.height(8.dp))

            OutlinedTextField(
                value = nombre,
                onValueChange = { nombre = it },
                label = { Text("Nombre") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(Modifier.height(8.dp))

            OutlinedTextField(
                value = estado,
                onValueChange = { estado = it },
                label = { Text("Estado (A/I/*)") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(Modifier.height(8.dp))

            Row {
                Button(
                    onClick = {
                        viewModel.guardar(codigo, nombre, estado, idEditando)
                        codigo = ""
                        nombre = ""
                        estado = "A"
                        idEditando = 0
                    }
                ) {
                    Text("Guardar")
                }

                Spacer(Modifier.width(8.dp))

                OutlinedButton(
                    onClick = {
                        codigo = ""
                        nombre = ""
                        estado = "A"
                        idEditando = 0
                    }
                ) {
                    Text("Cancelar")
                }
            }

            Spacer(Modifier.height(16.dp))

            Text("Listado (ordenado por nombre):")
            Spacer(Modifier.height(8.dp))

            LazyColumn {
                items(dependencias) { dep ->
                    DependenciaItem(
                        dependencia = dep,
                        onEditar = {
                            idEditando = dep.id
                            codigo = dep.codigo
                            nombre = dep.nombre
                            estado = dep.estadoRegistro
                        },
                        onInactivar = { viewModel.inactivar(dep.id) },
                        onReactivar = { viewModel.reactivar(dep.id) },
                        onEliminar = { viewModel.marcarEliminado(dep.id) }
                    )
                }
            }
        }
    }
}

@Composable
fun DependenciaItem(
    dependencia: DependenciaEntity,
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
            Text(text = "${dependencia.codigo} - ${dependencia.nombre}")
            Text(text = "Estado: ${dependencia.estadoRegistro}")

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
