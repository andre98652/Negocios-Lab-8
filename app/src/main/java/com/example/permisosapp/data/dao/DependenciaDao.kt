package com.example.permisosapp.data.dao

import androidx.room.*
import com.example.permisosapp.data.entity.DependenciaEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface DependenciaDao {

    @Query("SELECT * FROM dependencia ORDER BY nombre ASC")
    fun getAll(): Flow<List<DependenciaEntity>>

    @Query("SELECT * FROM dependencia WHERE estadoRegistro = 'A' ORDER BY nombre ASC")
    fun getActivas(): Flow<List<DependenciaEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(dep: DependenciaEntity)

    @Update
    suspend fun update(dep: DependenciaEntity)

    @Delete
    suspend fun delete(dep: DependenciaEntity)

    @Query("UPDATE dependencia SET estadoRegistro = :nuevoEstado WHERE id = :id")
    suspend fun cambiarEstado(id: Int, nuevoEstado: String)
}
