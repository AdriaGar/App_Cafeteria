package com.adrig.cafeteria.Cafeteria

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.adrig.cafeteria.data.database.CestaDao

class CestaViewModelFactory(private val cestaDao: CestaDao) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(CestaViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return CestaViewModel(cestaDao) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}