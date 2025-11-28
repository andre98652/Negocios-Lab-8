package com.example.permisosapp.ui.navigation

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.permisosapp.ui.menu.MainMenuScreen
import com.example.permisosapp.ui.tippermiso.TipoPermisoScreen
import com.example.permisosapp.ui.tippermiso.TipoPermisoViewModel
import com.example.permisosapp.ui.dependencia.DependenciaScreen
import com.example.permisosapp.ui.dependencia.DependenciaViewModel
import com.example.permisosapp.ui.trabajador.TrabajadorScreen
import com.example.permisosapp.ui.trabajador.TrabajadorViewModel
import com.example.permisosapp.ui.permiso.PermisoScreen
import com.example.permisosapp.ui.permiso.PermisoViewModel

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun PermisosNavHost(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = Screen.Menu.route
    ) {
        // Menú principal
        composable(Screen.Menu.route) {
            MainMenuScreen(
                onGoTipoPermiso = { navController.navigate(Screen.TipoPermiso.route) },
                onGoDependencia = { navController.navigate(Screen.Dependencia.route) },
                onGoTrabajador = { navController.navigate(Screen.Trabajador.route) },
                onGoPermiso = { navController.navigate(Screen.Permiso.route) }
            )
        }

        // Pantalla de Tipos de Permiso
        composable(Screen.TipoPermiso.route) {
            val vm: TipoPermisoViewModel = viewModel()
            TipoPermisoScreen(
                viewModel = vm,
                onBack = { navController.popBackStack() }
            )
        }

        composable(Screen.Dependencia.route) {
            val vm: DependenciaViewModel = viewModel()
            DependenciaScreen(
                viewModel = vm,
                onBack = { navController.popBackStack() }
            )
        }

        composable(Screen.Trabajador.route) {
            val trabVM: TrabajadorViewModel = viewModel()
            val depVM: DependenciaViewModel = viewModel()

            TrabajadorScreen(
                viewModel = trabVM,
                dependenciaViewModel = depVM,
                onBack = { navController.popBackStack() }
            )
        }


        composable(Screen.Permiso.route) {
            val permVM: PermisoViewModel = viewModel()
            val trabVM: TrabajadorViewModel = viewModel()
            val tipoVM: TipoPermisoViewModel = viewModel()
            val depVM: DependenciaViewModel = viewModel()   // 👈 NUEVO

            PermisoScreen(
                viewModel = permVM,
                trabajadorViewModel = trabVM,
                tipoPermisoViewModel = tipoVM,
                dependenciaViewModel = depVM,               // 👈 NUEVO
                onBack = { navController.popBackStack() }
            )
        }






    }
}
