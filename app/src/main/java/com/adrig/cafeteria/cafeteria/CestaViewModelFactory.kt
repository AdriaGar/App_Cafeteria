package com.adrig.cafeteria.cafeteria

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.adrig.cafeteria.data.repository.CestaRepository
import com.adrig.cafeteria.data.repository.PedidosRepository

class CestaViewModelFactory(
    private val cestaRepository: CestaRepository,
    private val pedidosRepository: PedidosRepository
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(CestaViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return CestaViewModel(cestaRepository, pedidosRepository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}