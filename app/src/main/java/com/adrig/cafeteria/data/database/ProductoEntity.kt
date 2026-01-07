package com.adrig.cafeteria.data.database

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "Producto")
data class ProductoEntity (
    @PrimaryKey(autoGenerate = true) val id : Int,
    val nombre : String,
    val precio : Float,
    val seccion : String
)