package com.example.permisosapp.data.repository

import com.example.permisosapp.data.dao.TrabajadorDao
import com.example.permisosapp.data.entity.TrabajadorEntity
import kotlinx.coroutines.flow.Flow

class TrabajadorRepository(
    private val dao: TrabajadorDao
) {

    fun getTrabajadores(): Flow<List<TrabajadorEntity>> = dao.getAll()

    fun getActivos(): Flow<List<TrabajadorEntity>> = dao.getActivos()

    suspend fun guardar(trabajador: TrabajadorEntity) {
        if (trabajador.id == 0) {
            dao.insert(trabajador)
        } else {
            dao.update(trabajador)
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
