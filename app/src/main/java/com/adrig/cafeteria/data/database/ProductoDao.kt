package com.adrig.cafeteria.data.database

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update

@Dao
interface ProductoDao {

@Insert
suspend fun insert(producto : ProductoEntity)

@Query("SELECT * FROM Producto WHERE seccion = :seccion")
suspend fun getProductoBySeccion(seccion : String) : ProductoEntity?

@Update
suspend fun updateProducto(producto: ProductoEntity)

@Delete
suspend fun deleteProducto(producto: ProductoEntity)

}
