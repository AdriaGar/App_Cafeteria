package com.adrig.cafeteria.historial

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.adrig.cafeteria.data.repository.PedidosRepository

class PedidosViewModelFactory(private val repository: PedidosRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(PedidosViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return PedidosViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}