package com.adrig.cafeteria.data.database

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface UsuarioDao {

    @Insert
    suspend fun insert(usuario : UsuarioEntity)

    @Query("SELECT * FROM Usuario WHERE email = :email")
    suspend fun getUserByEmail(email : String) : UsuarioEntity?
}