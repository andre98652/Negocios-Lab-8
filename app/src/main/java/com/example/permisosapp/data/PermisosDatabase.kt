package com.example.permisosapp.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.permisosapp.data.dao.TipoPermisoDao
import com.example.permisosapp.data.entity.DependenciaEntity
import com.example.permisosapp.data.entity.PermisoEntity
import com.example.permisosapp.data.entity.TipoPermisoEntity
import com.example.permisosapp.data.entity.TrabajadorEntity
import com.example.permisosapp.data.dao.DependenciaDao
import com.example.permisosapp.data.dao.TrabajadorDao
import com.example.permisosapp.data.dao.PermisoDao

@Database(
    entities = [
        TipoPermisoEntity::class,
        TrabajadorEntity::class,
        DependenciaEntity::class,
        PermisoEntity::class
    ],
    version = 1
)
abstract class PermisosDatabase : RoomDatabase() {

    // Aquí declaramos los DAOs
    abstract fun tipoPermisoDao(): TipoPermisoDao

    abstract fun dependenciaDao(): DependenciaDao

    abstract fun trabajadorDao(): TrabajadorDao

    abstract fun permisoDao(): PermisoDao
    companion object {
        @Volatile
        private var INSTANCE: PermisosDatabase? = null

        fun getInstance(context: Context): PermisosDatabase {
            return INSTANCE ?: synchronized(this) {
                Room.databaseBuilder(
                    context.applicationContext,
                    PermisosDatabase::class.java,
                    "permisos_db"  // nombre del archivo de BD
                ).build().also { db ->
                    INSTANCE = db
                }
            }
        }
    }
}
