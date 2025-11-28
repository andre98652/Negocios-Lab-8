package com.example.permisosapp.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "trabajador")
data class TrabajadorEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val codigo: String,
    val nombres: String,
    val dependenciaCodigo: String?, // lo podemos relacionar con Dependencia
    val estadoRegistro: String = "A"
)
