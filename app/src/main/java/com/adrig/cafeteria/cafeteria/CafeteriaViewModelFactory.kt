package com.adrig.cafeteria.cafeteria

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.adrig.cafeteria.data.database.ProductoDao

class CafeteriaViewModelFactory(private val productoDao: ProductoDao) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(CafeteriaViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return CafeteriaViewModel(productoDao) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}