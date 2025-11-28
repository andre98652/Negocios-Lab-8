package com.example.permisosapp.ui.tippermiso

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.permisosapp.data.PermisosDatabase
import com.example.permisosapp.data.entity.TipoPermisoEntity
import com.example.permisosapp.data.repository.TipoPermisoRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class TipoPermisoViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: TipoPermisoRepository

    // StateFlow con la lista de tipos de permiso
    val tipos: StateFlow<List<TipoPermisoEntity>>

    init {
        // Obtenemos la instancia de la BD
        val db = PermisosDatabase.getInstance(application)
        val dao = db.tipoPermisoDao()

        repository = TipoPermisoRepository(dao)

        // Convertimos el Flow del repository en StateFlow para usarlo cómodo en Compose
        tipos = repository.getTipos()
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(5000),
                initialValue = emptyList()
            )
    }

    // Guardar (crear o editar)
    fun guardar(codigo: String, nombre: String, estado: String, id: Int = 0) {
        viewModelScope.launch {
            val tipo = TipoPermisoEntity(
                id = id,
                codigo = codigo,
                nombre = nombre,
                estadoRegistro = if (estado.isBlank()) "A" else estado
            )
            repository.guardar(tipo)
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
