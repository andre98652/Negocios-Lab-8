package com.example.permisosapp.data.dao

import androidx.room.*
import com.example.permisosapp.data.entity.PermisoEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface PermisoDao {

    @Query("SELECT * FROM permiso ORDER BY fecha DESC")
    fun getAll(): Flow<List<PermisoEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(permiso: PermisoEntity)

    @Update
    suspend fun update(permiso: PermisoEntity)

    @Delete
    suspend fun delete(permiso: PermisoEntity)

    @Query("UPDATE permiso SET estadoRegistro = :nuevoEstado WHERE id = :id")
    suspend fun cambiarEstado(id: Int, nuevoEstado: String)
}
