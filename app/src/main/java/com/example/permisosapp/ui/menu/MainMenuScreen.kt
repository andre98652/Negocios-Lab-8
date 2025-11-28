// ui/menu/MainMenuScreen.kt
package com.example.permisosapp.ui.menu

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.permisosapp.ui.*
import com.example.permisosapp.ui.theme.BluePrimary
import androidx.compose.foundation.layout.RowScope
import com.example.permisosapp.ui.components.AppTopBar

@Composable
fun MainMenuScreen(
    onGoTipoPermiso: () -> Unit,
    onGoDependencia: () -> Unit,
    onGoTrabajador: () -> Unit,
    onGoPermiso: () -> Unit
) {
    Scaffold(
        topBar = {
            AppTopBar(
                title = "Permisos del Personal",
                showBack = false
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .padding(16.dp)
        ) {

            // Tarjeta principal con texto
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surface
                ),
                elevation = CardDefaults.cardElevation(4.dp),
                shape = MaterialTheme.shapes.medium
            ) {
                Column(
                    modifier = Modifier.padding(16.dp)
                ) {
                    Text(
                        "Soluciones Móviles S.A.C.",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        "Módulo de permisos (Prototipo Android)",
                        fontSize = 14.sp
                    )
                    Spacer(Modifier.height(8.dp))
                    Text(
                        "Seleccione una opción para administrar la información relacionada a permisos del personal.",
                        fontSize = 13.sp
                    )
                }
            }

            Spacer(Modifier.height(24.dp))

            Text(
                text = "MANTENIMIENTOS",
                fontWeight = FontWeight.SemiBold,
                fontSize = 13.sp
            )

            Spacer(Modifier.height(16.dp))

            // Botones en 2x2 como el mockup
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    MenuButton(
                        text = "Trabajadores",
                        primary = true,
                        onClick = onGoTrabajador
                    )
                    MenuButton(
                        text = "Tipos de permiso",
                        primary = true,
                        onClick = onGoTipoPermiso
                    )
                }

                Spacer(Modifier.height(12.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    MenuButton(
                        text = "Dependencias",
                        primary = false,
                        onClick = onGoDependencia
                    )
                    MenuButton(
                        text = "Permisos",
                        primary = false,
                        onClick = onGoPermiso
                    )
                }
            }
        }
    }
}


@Composable
private fun RowScope.MenuButton(
    text: String,
    primary: Boolean,
    onClick: () -> Unit
) {
    val bg = if (primary) BluePrimary else MaterialTheme.colorScheme.secondary
    Button(
        onClick = onClick,
        modifier = Modifier
            .weight(1f)
            .height(56.dp),
        shape = MaterialTheme.shapes.large,
        colors = ButtonDefaults.buttonColors(
            containerColor = bg,
            contentColor = MaterialTheme.colorScheme.onPrimary
        )
    ) {
        Text(text)
    }
}
