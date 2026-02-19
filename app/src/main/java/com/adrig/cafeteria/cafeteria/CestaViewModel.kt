package com.adrig.cafeteria.cafeteria

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.adrig.cafeteria.data.database.CestaFirestore
import com.adrig.cafeteria.data.database.ProductoEntity
import com.adrig.cafeteria.data.models.Pedido
import com.adrig.cafeteria.data.repository.CestaRepository
import com.adrig.cafeteria.data.repository.PedidosRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class CestaViewModel(
    private val cestaRepository: CestaRepository,
    private val pedidosRepository: PedidosRepository
) : ViewModel() {

    private val _cestaItems = MutableStateFlow<List<CestaFirestore>>(emptyList())
    val cestaItems: StateFlow<List<CestaFirestore>> = _cestaItems.asStateFlow()

    private val _total = MutableStateFlow(0.0)
    val total: StateFlow<Double> = _total.asStateFlow()

    init {
        refreshCesta()
    }

    fun agregarProducto(producto: ProductoEntity) {
        viewModelScope.launch {
            val nuevoItem = CestaFirestore(
                productoId = producto.id,
                nombre = producto.nombre,
                precio = producto.precio,
                cantidad = 1
            )
            cestaRepository.addProducto(nuevoItem)
            refreshCesta()
        }
    }

    fun aumentarCantidad(item: CestaFirestore) {
        viewModelScope.launch {
            val updatedItem = item.copy(cantidad = item.cantidad + 1)
            cestaRepository.updateProducto(updatedItem)
            refreshCesta()
        }
    }

    fun disminuirCantidad(item: CestaFirestore) {
        viewModelScope.launch {
            if (item.cantidad > 1) {
                val updatedItem = item.copy(cantidad = item.cantidad - 1)
                cestaRepository.updateProducto(updatedItem)
            } else {
                cestaRepository.deleteProducto(item)
            }
            refreshCesta()
        }
    }

    fun realizarPedido() {
        viewModelScope.launch {
            val itemsActuales = _cestaItems.value
            if (itemsActuales.isNotEmpty()) {
                val totalPedido = _total.value
                val nuevoPedido = Pedido(items = itemsActuales, total = totalPedido)
                pedidosRepository.crearPedido(nuevoPedido)
                cestaRepository.vaciarCesta()
                refreshCesta()
            }
        }
    }

    private fun refreshCesta() {
        viewModelScope.launch {
            cestaRepository.getCesta().collect {
                _cestaItems.value = it
                _total.value = it.sumOf { item -> (item.precio * item.cantidad).toDouble() }
            }
        }
    }
}