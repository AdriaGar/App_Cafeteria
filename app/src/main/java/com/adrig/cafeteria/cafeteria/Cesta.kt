package com.adrig.cafeteria.cafeteria

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.core.view.isVisible
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.adrig.cafeteria.data.database.CestaFirestore
import com.adrig.cafeteria.data.repository.CestaRepository
import com.adrig.cafeteria.data.repository.PedidosRepository
import com.adrig.cafeteria.databinding.FragmentCestaBinding
import kotlinx.coroutines.launch

class Cesta : Fragment(), CestaAdapter.OnItemInteractionListener {

    private lateinit var binding: FragmentCestaBinding
    private lateinit var viewModel: CestaViewModel

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentCestaBinding.inflate(inflater, container, false)

        val cestaRepository = CestaRepository()
        val pedidosRepository = PedidosRepository()
        val viewModelFactory = CestaViewModelFactory(cestaRepository, pedidosRepository)
        viewModel = ViewModelProvider(requireActivity(), viewModelFactory)[CestaViewModel::class.java]

        val adapter = CestaAdapter(emptyList(), this)
        binding.rvProductos.layoutManager = LinearLayoutManager(requireContext())
        binding.rvProductos.adapter = adapter

        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.cestaItems.collect { items ->
                val isCestaVacia = items.isNullOrEmpty()
                binding.tvEmptyCesta.isVisible = isCestaVacia
                binding.rvProductos.isVisible = !isCestaVacia
                binding.totalSection.isVisible = !isCestaVacia
                adapter.actualizarItems(items)
            }
        }

        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.total.collect {
                binding.tvTotal.text = String.format("Total: %.2f €", it)
            }
        }

        binding.btnPedir.setOnClickListener {
            viewModel.realizarPedido()
            Toast.makeText(requireContext(), "¡Pedido realizado con éxito!", Toast.LENGTH_SHORT).show()
        }

        return binding.root
    }

    override fun onIncreaseQuantity(item: CestaFirestore) {
        viewModel.aumentarCantidad(item)
    }

    override fun onDecreaseQuantity(item: CestaFirestore) {
        viewModel.disminuirCantidad(item)
    }
}