package com.example.permisosapp.data.dao

import androidx.room.*
import com.example.permisosapp.data.entity.TipoPermisoEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface TipoPermisoDao {

    // Obtener todos los tipos de permiso, ordenados por nombre
    @Query("SELECT * FROM tipo_permiso ORDER BY nombre ASC")
    fun getAll(): Flow<List<TipoPermisoEntity>>

    // Obtener solo los activos (A), para cuando estemos seleccionando desde Permisos
    @Query("SELECT * FROM tipo_permiso WHERE estadoRegistro = 'A' ORDER BY nombre ASC")
    fun getActivos(): Flow<List<TipoPermisoEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(tipo: TipoPermisoEntity)

    @Update
    suspend fun update(tipo: TipoPermisoEntity)

    @Delete
    suspend fun delete(tipo: TipoPermisoEntity)

    // Para inactivar/reactivar/eliminar lógicamente
    @Query("UPDATE tipo_permiso SET estadoRegistro = :nuevoEstado WHERE id = :id")
    suspend fun cambiarEstado(id: Int, nuevoEstado: String)
}
