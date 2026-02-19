package com.adrig.cafeteria.cafeteria

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.adrig.cafeteria.R
import com.adrig.cafeteria.data.database.CestaFirestore

class CestaAdapter(
    private var items: List<CestaFirestore>,
    private val listener: OnItemInteractionListener
) : RecyclerView.Adapter<CestaAdapter.CestaViewHolder>() {

    interface OnItemInteractionListener {
        fun onIncreaseQuantity(item: CestaFirestore)
        fun onDecreaseQuantity(item: CestaFirestore)
    }

    inner class CestaViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val nombre: TextView = view.findViewById(R.id.tvNombreCesta)
        val precio: TextView = view.findViewById(R.id.tvPrecioCesta)
        val cantidad: TextView = view.findViewById(R.id.tvQuantity)
        val btnIncrease: ImageButton = view.findViewById(R.id.btnIncrease)
        val btnDecrease: ImageButton = view.findViewById(R.id.btnDecrease)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CestaViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_cesta, parent, false)
        return CestaViewHolder(view)
    }

    override fun onBindViewHolder(holder: CestaViewHolder, position: Int) {
        val item = items[position]
        holder.nombre.text = item.nombre
        holder.precio.text = String.format("%.2f €", item.precio * item.cantidad)
        holder.cantidad.text = item.cantidad.toString()

        holder.btnIncrease.setOnClickListener {
            listener.onIncreaseQuantity(item)
        }

        holder.btnDecrease.setOnClickListener {
            listener.onDecreaseQuantity(item)
        }
    }

    override fun getItemCount(): Int = items.size

    fun actualizarItems(nuevosItems: List<CestaFirestore>) {
        items = nuevosItems
        notifyDataSetChanged()
    }
}