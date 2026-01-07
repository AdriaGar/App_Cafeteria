package com.adrig.cafeteria.data.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [UsuarioEntity::class, ProductoEntity::class, CestaEntity::class], version = 3)
abstract class AppDatabase : RoomDatabase(){
    abstract fun usuarioDao(): UsuarioDao
    abstract fun productoDao() : ProductoDao
    abstract fun cestaDao(): CestaDao

    companion object {
        @Volatile private var INSTANCE:AppDatabase? = null

        fun getDatabase(context : Context): AppDatabase {
            return INSTANCE ?: synchronized(this){
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "cafeteria_db"
                ).fallbackToDestructiveMigration()
                 .build()

                INSTANCE = instance
                instance
            }
        }
    }
}