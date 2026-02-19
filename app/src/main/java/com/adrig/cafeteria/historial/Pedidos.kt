package com.adrig.cafeteria.historial

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.view.isVisible
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.adrig.cafeteria.data.repository.PedidosRepository
import com.adrig.cafeteria.databinding.FragmentPedidosBinding
import kotlinx.coroutines.launch

class Pedidos : Fragment() {

    private lateinit var binding: FragmentPedidosBinding
    private lateinit var viewModel: PedidosViewModel
    private lateinit var adapter: PedidosAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentPedidosBinding.inflate(inflater, container, false)

        val pedidosRepository = PedidosRepository()
        val viewModelFactory = PedidosViewModelFactory(pedidosRepository)
        viewModel = ViewModelProvider(this, viewModelFactory)[PedidosViewModel::class.java]

        adapter = PedidosAdapter(emptyList())
        binding.rvPedidos.layoutManager = LinearLayoutManager(requireContext())
        binding.rvPedidos.adapter = adapter

        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.pedidos.collect { pedidos ->
                binding.tvEmptyPedidos.isVisible = pedidos.isEmpty()
                binding.rvPedidos.isVisible = pedidos.isNotEmpty()
                adapter.actualizarPedidos(pedidos)
            }
        }

        return binding.root
    }
}