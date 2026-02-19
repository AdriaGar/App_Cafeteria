package com.adrig.cafeteria.cafeteria

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.CheckBox
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.adrig.cafeteria.R
import com.adrig.cafeteria.data.database.ProductoEntity
import com.google.protobuf.LazyStringArrayList
import java.util.Locale

class ProductoAdapter(
    onSelectionChanged1: LazyStringArrayList,
    private val onSelectionChanged: (Int) -> Unit
) : ListAdapter<ProductoEntity, ProductoAdapter.ProductoViewHolder>(DiffCallback()) {

    private val selectedItems = mutableSetOf<ProductoEntity>()

    class ProductoViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val nombre: TextView = view.findViewById(R.id.tvNombreProducto)
        val precio: TextView = view.findViewById(R.id.tvPrecioProducto)
        val checkBox: CheckBox = view.findViewById(R.id.cbSelector)

        init {
            itemView.setOnClickListener {
                checkBox.isChecked = !checkBox.isChecked
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ProductoViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_producto, parent, false)
        return ProductoViewHolder(view)
    }

    override fun onBindViewHolder(holder: ProductoViewHolder, position: Int) {
        val producto = getItem(position)
        holder.nombre.text = producto.nombre
        holder.precio.text = String.format(Locale.getDefault(), "%.2f €", producto.precio)

        holder.checkBox.setOnCheckedChangeListener(null) // Evitar que el listener se dispare al reciclar
        holder.checkBox.isChecked = selectedItems.contains(producto)

        holder.checkBox.setOnCheckedChangeListener { _, isChecked ->
            if (isChecked) {
                selectedItems.add(producto)
            } else {
                selectedItems.remove(producto)
            }
            onSelectionChanged(selectedItems.size)
        }
    }

    fun getSelectedItems(): Set<ProductoEntity> = selectedItems

    fun clearSelection() {
        selectedItems.clear()
        notifyDataSetChanged() // notifyDataSetChanged is acceptable here as we are clearing the entire selection
    }

    class DiffCallback : DiffUtil.ItemCallback<ProductoEntity>() {
        override fun areItemsTheSame(oldItem: ProductoEntity, newItem: ProductoEntity): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: ProductoEntity, newItem: ProductoEntity): Boolean {
            return oldItem == newItem
        }
    }
}
