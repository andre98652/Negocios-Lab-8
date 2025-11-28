package com.example.permisosapp.data.repository

import com.example.permisosapp.data.dao.TipoPermisoDao
import com.example.permisosapp.data.entity.TipoPermisoEntity
import kotlinx.coroutines.flow.Flow

class TipoPermisoRepository(
    private val dao: TipoPermisoDao
) {
    // Flow con todos los tipos de permiso (ordenados por nombre desde el DAO)
    fun getTipos(): Flow<List<TipoPermisoEntity>> = dao.getAll()

    // Guardar: si id = 0 -> insert, si no -> update
    suspend fun guardar(tipo: TipoPermisoEntity) {
        if (tipo.id == 0) {
            dao.insert(tipo)
        } else {
            dao.update(tipo)
        }
    }

    // Cambios de estado
    suspend fun eliminarLogico(id: Int) {
        dao.cambiarEstado(id, "*")
    }

    suspend fun inactivar(id: Int) {
        dao.cambiarEstado(id, "I")
    }

    suspend fun reactivar(id: Int) {
        dao.cambiarEstado(id, "A")
    }

    // Para cuando necesitemos solo activos desde otras pantallas
    fun getActivos(): Flow<List<TipoPermisoEntity>> = dao.getActivos()
}
