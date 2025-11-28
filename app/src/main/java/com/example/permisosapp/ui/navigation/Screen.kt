package com.example.permisosapp.ui.navigation

// Rutas de las pantallas
sealed class Screen(val route: String) {
    object Menu : Screen("menu")
    object TipoPermiso : Screen("tipo_permiso")
    object Dependencia : Screen("dependencia")

    object Trabajador : Screen("trabajador")

    object Permiso : Screen("permiso")
// luego agregaremos Trabajador, Dependencia, Permiso
}
