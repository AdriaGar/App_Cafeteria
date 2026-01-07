package com.adrig.cafeteria.data.database

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "Usuario")
data class UsuarioEntity (
    @PrimaryKey val email : String,
    val nombre : String,
    val contraseña : String
)