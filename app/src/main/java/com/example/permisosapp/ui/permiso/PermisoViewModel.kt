package com.example.permisosapp.ui.permiso

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.permisosapp.data.PermisosDatabase
import com.example.permisosapp.data.entity.PermisoEntity
import com.example.permisosapp.data.repository.PermisoRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class PermisoViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: PermisoRepository

    val permisos: StateFlow<List<PermisoEntity>>

    init {
        val db = PermisosDatabase.getInstance(application)
        val dao = db.permisoDao()
        repository = PermisoRepository(dao)

        permisos = repository.getPermisos()
            .stateIn(
                viewModelScope,
                SharingStarted.WhileSubscribed(5000),
                emptyList()
            )
    }

    fun guardar(
        numeroPermiso: String,
        trabajadorCodigo: String,
        tipoPermisoCodigo: String,
        dependenciaCodigo: String,
        fecha: String,
        horas: Int,
        estado: String,
        id: Int = 0
    ) {
        viewModelScope.launch {
            val permiso = PermisoEntity(
                id = id,
                numeroPermiso = numeroPermiso,
                trabajadorCodigo = trabajadorCodigo,
                tipoPermisoCodigo = tipoPermisoCodigo,
                dependenciaCodigo = dependenciaCodigo,
                fecha = fecha,
                horas = horas,
                estadoRegistro = if (estado.isBlank()) "A" else estado
            )
            repository.guardar(permiso)
        }
    }

    fun marcarEliminado(id: Int) {
        viewModelScope.launch {
            repository.eliminarLogico(id)
        }
    }

    fun inactivar(id: Int) {
        viewModelScope.launch {
            repository.inactivar(id)
        }
    }

    fun reactivar(id: Int) {
        viewModelScope.launch {
            repository.reactivar(id)
        }
    }
}
