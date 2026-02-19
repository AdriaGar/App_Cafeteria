package com.adrig.cafeteria.data.repository

import com.adrig.cafeteria.data.database.ProductoDao
import com.adrig.cafeteria.data.database.ProductoEntity

class ProductoRepository (private val dao : ProductoDao) {
    suspend fun getAll() = dao.getAll()
    suspend fun insert(producto : ProductoEntity) = dao.insert(producto)
    suspend fun getProductoBySeccion(seccion : String) = dao.getProductosBySeccion(seccion)
    suspend fun updaetProducto(producto : ProductoEntity) = dao.updateProducto(producto)
    suspend fun deleteProducto(producto: ProductoEntity) = dao.deleteProducto(producto)
}