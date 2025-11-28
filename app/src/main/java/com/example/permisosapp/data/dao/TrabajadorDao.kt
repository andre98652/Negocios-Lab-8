package com.example.permisosapp.data.dao

import androidx.room.*
import com.example.permisosapp.data.entity.TrabajadorEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface TrabajadorDao {

    @Query("SELECT * FROM trabajador ORDER BY nombres ASC")
    fun getAll(): Flow<List<TrabajadorEntity>>

    @Query("SELECT * FROM trabajador WHERE estadoRegistro = 'A' ORDER BY nombres ASC")
    fun getActivos(): Flow<List<TrabajadorEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(trabajador: TrabajadorEntity)

    @Update
    suspend fun update(trabajador: TrabajadorEntity)

    @Delete
    suspend fun delete(trabajador: TrabajadorEntity)

    @Query("UPDATE trabajador SET estadoRegistro = :nuevoEstado WHERE id = :id")
    suspend fun cambiarEstado(id: Int, nuevoEstado: String)
}
