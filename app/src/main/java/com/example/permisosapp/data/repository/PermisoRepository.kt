package com.example.permisosapp.data.repository

import com.example.permisosapp.data.dao.PermisoDao
import com.example.permisosapp.data.entity.PermisoEntity
import kotlinx.coroutines.flow.Flow

class PermisoRepository(
    private val dao: PermisoDao
) {

    fun getPermisos(): Flow<List<PermisoEntity>> = dao.getAll()

    suspend fun guardar(permiso: PermisoEntity) {
        if (permiso.id == 0) {
            dao.insert(permiso)
        } else {
            dao.update(permiso)
        }
    }

    suspend fun eliminarLogico(id: Int) {
        dao.cambiarEstado(id, "*")
    }

    suspend fun inactivar(id: Int) {
        dao.cambiarEstado(id, "I")
    }

    suspend fun reactivar(id: Int) {
        dao.cambiarEstado(id, "A")
    }
}
