package com.adrig.cafeteria.Cafeteria

import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.asLiveData
import com.adrig.cafeteria.data.database.ProductoDao
import com.adrig.cafeteria.data.database.ProductoEntity

class CafeteriaViewModel(private val productoDao: ProductoDao) : ViewModel() {

    fun getProductosPorSeccion(seccion: String): LiveData<List<ProductoEntity>> {
        return productoDao.getProductosBySeccion(seccion).asLiveData()
    }
}