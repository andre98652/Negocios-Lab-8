package com.example.permisosapp.ui.trabajador

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.permisosapp.data.PermisosDatabase
import com.example.permisosapp.data.entity.TrabajadorEntity
import com.example.permisosapp.data.repository.TrabajadorRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class TrabajadorViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: TrabajadorRepository

    val trabajadores: StateFlow<List<TrabajadorEntity>>

    init {
        val db = PermisosDatabase.getInstance(application)
        val dao = db.trabajadorDao()
        repository = TrabajadorRepository(dao)

        trabajadores = repository.getTrabajadores()
            .stateIn(
                viewModelScope,
                SharingStarted.WhileSubscribed(5000),
                emptyList()
            )
    }

    fun guardar(
        codigo: String,
        nombres: String,
        dependenciaCodigo: String?,
        estado: String,
        id: Int = 0
    ) {
        viewModelScope.launch {
            val trab = TrabajadorEntity(
                id = id,
                codigo = codigo,
                nombres = nombres,
                dependenciaCodigo = dependenciaCodigo,
                estadoRegistro = if (estado.isBlank()) "A" else estado
            )
            repository.guardar(trab)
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
