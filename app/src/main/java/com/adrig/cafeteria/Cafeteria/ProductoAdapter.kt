package com.adrig.cafeteria.Cafeteria

import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.adrig.cafeteria.R
import com.adrig.cafeteria.data.database.ProductoEntity

class ProductoAdapter(
    private var lista: List<ProductoEntity>,
    private val onSelectionChanged: (Int) -> Unit
) : RecyclerView.Adapter<ProductoAdapter.ProductoViewHolder>() {

    private val selectedItems = mutableSetOf<ProductoEntity>()

    inner class ProductoViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val nombre: TextView = view.findViewById(R.id.tvNombre)
        val precio: TextView = view.findViewById(R.id.tvPrecio)

        init {
            itemView.setOnClickListener {
                val producto = lista[adapterPosition]
                if (selectedItems.contains(producto)) {
                    selectedItems.remove(producto)
                    itemView.setBackgroundColor(Color.TRANSPARENT)
                } else {
                    selectedItems.add(producto)
                    itemView.setBackgroundColor(ContextCompat.getColor(itemView.context, R.color.selected_item_color))
                }
                onSelectionChanged(selectedItems.size)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ProductoViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_producto, parent, false)
        return ProductoViewHolder(view)
    }

    override fun onBindViewHolder(holder: ProductoViewHolder, position: Int) {
        val producto = lista[position]
        holder.nombre.text = producto.nombre
        holder.precio.text = "${producto.precio} €"

        if (selectedItems.contains(producto)) {
            holder.itemView.setBackgroundColor(ContextCompat.getColor(holder.itemView.context, R.color.selected_item_color))
        } else {
            holder.itemView.setBackgroundColor(Color.TRANSPARENT)
        }
    }

    override fun getItemCount(): Int = lista.size

    fun actualizarProductos(nuevaLista: List<ProductoEntity>) {
        lista = nuevaLista
        notifyDataSetChanged()
    }

    fun getSelectedItems(): Set<ProductoEntity> = selectedItems

    fun clearSelection() {
        selectedItems.clear()
        notifyDataSetChanged()
    }
}