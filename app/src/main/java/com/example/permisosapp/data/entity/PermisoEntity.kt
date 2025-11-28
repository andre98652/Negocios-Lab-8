package com.example.permisosapp.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "permiso")
data class PermisoEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val numeroPermiso: String,      // N° de permiso
    val trabajadorCodigo: String,   // FK lógica a Trabajador (codigo)
    val tipoPermisoCodigo: String,  // FK lógica a TipoPermiso (codigo)
    val dependenciaCodigo: String,  // FK lógica a Dependencia (codigo)
    val fecha: String,              // lo manejaremos como String "yyyy-MM-dd"
    val horas: Int,                 // cantidad de horas de permiso
    val estadoRegistro: String = "A"
)
