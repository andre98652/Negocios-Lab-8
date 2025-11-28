package com.example.permisosapp.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

// Representa la tabla TIPO_PERMISO en la base de datos
@Entity(tableName = "tipo_permiso")
data class TipoPermisoEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,          // clave primaria autogenerada
    val codigo: String,       // código del tipo de permiso (ej. TP01)
    val nombre: String,       // nombre (ej. Licencia con goce)
    val estadoRegistro: String = "A" // A=Activo, I=Inactivo, *=Eliminado
)
