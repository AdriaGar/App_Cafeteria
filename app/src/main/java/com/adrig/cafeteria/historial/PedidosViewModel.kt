package com.adrig.cafeteria.historial

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.adrig.cafeteria.data.models.Pedido
import com.adrig.cafeteria.data.repository.PedidosRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class PedidosViewModel(private val pedidosRepository: PedidosRepository) : ViewModel() {

    private val _pedidos = MutableStateFlow<List<Pedido>>(emptyList())
    val pedidos: StateFlow<List<Pedido>> = _pedidos.asStateFlow()

    init {
        viewModelScope.launch {
            pedidosRepository.getPedidos().collect {
                _pedidos.value = it
            }
        }
    }
}