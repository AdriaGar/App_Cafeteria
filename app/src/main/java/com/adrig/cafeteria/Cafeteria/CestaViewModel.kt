package com.adrig.cafeteria.Cafeteria

import androidx.lifecycle.ViewModel
import androidx.lifecycle.asLiveData
import androidx.lifecycle.map
import androidx.lifecycle.viewModelScope
import com.adrig.cafeteria.data.database.CestaDao
import com.adrig.cafeteria.data.database.CestaEntity
import com.adrig.cafeteria.data.database.ProductoEntity
import kotlinx.coroutines.launch

class CestaViewModel(private val cestaDao: CestaDao) : ViewModel() {

    val todosLosItems = cestaDao.getAll().asLiveData()

    val total = todosLosItems.map {
        it.sumOf { item -> (item.precio * item.cantidad).toDouble() }
    }

    fun agregarProducto(producto: ProductoEntity) {
        viewModelScope.launch {
            val itemExistente = cestaDao.getItemByProductoId(producto.id)
            if (itemExistente != null) {
                itemExistente.cantidad++
                cestaDao.update(itemExistente)
            } else {
                val nuevoItem = CestaEntity(
                    productoId = producto.id,
                    nombre = producto.nombre,
                    precio = producto.precio,
                    cantidad = 1
                )
                cestaDao.insert(nuevoItem)
            }
        }
    }

    fun aumentarCantidad(item: CestaEntity) {
        viewModelScope.launch {
            item.cantidad++
            cestaDao.update(item)
        }
    }

    fun disminuirCantidad(item: CestaEntity) {
        viewModelScope.launch {
            if (item.cantidad > 1) {
                item.cantidad--
                cestaDao.update(item)
            } else {
                cestaDao.delete(item)
            }
        }
    }

    fun vaciarCesta() {
        viewModelScope.launch {
            cestaDao.deleteAll()
        }
    }
}