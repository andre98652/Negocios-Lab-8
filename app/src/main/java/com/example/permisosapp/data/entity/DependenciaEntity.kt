package com.example.permisosapp.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "dependencia")
data class DependenciaEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val codigo: String,      // ej. DEP01
    val nombre: String,      // ej. Informática
    val estadoRegistro: String = "A"
)
