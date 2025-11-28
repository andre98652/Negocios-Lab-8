package com.example.permisosapp.ui.dependencia

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.permisosapp.data.PermisosDatabase
import com.example.permisosapp.data.entity.DependenciaEntity
import com.example.permisosapp.data.repository.DependenciaRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class DependenciaViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: DependenciaRepository

    val dependencias: StateFlow<List<DependenciaEntity>>

    init {
        val db = PermisosDatabase.getInstance(application)
        val dao = db.dependenciaDao()
        repository = DependenciaRepository(dao)

        dependencias = repository.getDependencias()
            .stateIn(
                viewModelScope,
                SharingStarted.WhileSubscribed(5000),
                emptyList()
            )
    }

    fun guardar(codigo: String, nombre: String, estado: String, id: Int = 0) {
        viewModelScope.launch {
            val dep = DependenciaEntity(
                id = id,
                codigo = codigo,
                nombre = nombre,
                estadoRegistro = if (estado.isBlank()) "A" else estado
            )
            repository.guardar(dep)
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
