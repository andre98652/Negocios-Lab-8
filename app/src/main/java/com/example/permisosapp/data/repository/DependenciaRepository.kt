package com.example.permisosapp.data.repository

import com.example.permisosapp.data.dao.DependenciaDao
import com.example.permisosapp.data.entity.DependenciaEntity
import kotlinx.coroutines.flow.Flow

class DependenciaRepository(
    private val dao: DependenciaDao
) {

    fun getDependencias(): Flow<List<DependenciaEntity>> = dao.getAll()

    fun getActivas(): Flow<List<DependenciaEntity>> = dao.getActivas()

    suspend fun guardar(dep: DependenciaEntity) {
        if (dep.id == 0) {
            dao.insert(dep)
        } else {
            dao.update(dep)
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
