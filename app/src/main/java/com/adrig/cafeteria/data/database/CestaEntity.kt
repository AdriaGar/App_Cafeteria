package com.adrig.cafeteria.data.database

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "Cesta")
data class CestaEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val productoId: Int,
    val nombre: String,
    val precio: Float,
    var cantidad: Int
)
