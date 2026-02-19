package com.adrig.cafeteria.historial

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.adrig.cafeteria.R
import com.adrig.cafeteria.data.models.Pedido
import java.text.SimpleDateFormat
import java.util.Locale

class PedidosAdapter(
    private var pedidos: List<Pedido>
) : RecyclerView.Adapter<PedidosAdapter.PedidoViewHolder>() {

    inner class PedidoViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val fecha: TextView = view.findViewById(R.id.tvFechaPedido)
        val numeroArticulos: TextView = view.findViewById(R.id.tvNumeroArticulos)
        val total: TextView = view.findViewById(R.id.tvTotalPedido)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PedidoViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_pedido, parent, false)
        return PedidoViewHolder(view)
    }

    override fun onBindViewHolder(holder: PedidoViewHolder, position: Int) {
        val pedido = pedidos[position]
        val sdf = SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault())
        holder.fecha.text = pedido.timestamp?.let { sdf.format(it) } ?: "Fecha no disponible"
        holder.numeroArticulos.text = "Artículos: ${pedido.items.sumOf { it.cantidad }}"
        holder.total.text = String.format(Locale.getDefault(), "Total: %.2f €", pedido.total)
    }

    override fun getItemCount(): Int = pedidos.size

    fun actualizarPedidos(nuevosPedidos: List<Pedido>) {
        pedidos = nuevosPedidos
        notifyDataSetChanged()
    }
}