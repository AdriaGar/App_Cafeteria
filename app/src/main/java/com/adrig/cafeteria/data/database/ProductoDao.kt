package com.adrig.cafeteria.data.database

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface ProductoDao {

    @Query("SELECT * FROM Producto")
    fun getAll() : Flow<List<ProductoEntity>>

    @Insert
    suspend fun insert(producto : ProductoEntity)

    @Query("SELECT * FROM Producto WHERE seccion = :seccion")
    fun getProductosBySeccion(seccion : String) : Flow<List<ProductoEntity>>

    @Update
    suspend fun updateProducto(producto: ProductoEntity)

    @Delete
    suspend fun deleteProducto(producto: ProductoEntity)

    @Query("DELETE FROM Producto")
    suspend fun deleteAll()

}
