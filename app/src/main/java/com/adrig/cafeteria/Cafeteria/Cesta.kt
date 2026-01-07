package com.adrig.cafeteria.Cafeteria

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.view.isVisible
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.adrig.cafeteria.data.database.AppDatabase
import com.adrig.cafeteria.data.database.CestaEntity
import com.adrig.cafeteria.databinding.FragmentCestaBinding

class Cesta : Fragment(), CestaAdapter.OnItemInteractionListener {

    private lateinit var binding: FragmentCestaBinding
    private lateinit var viewModel: CestaViewModel

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentCestaBinding.inflate(inflater, container, false)

        val cestaDao = AppDatabase.getDatabase(requireContext()).cestaDao()
        val viewModelFactory = CestaViewModelFactory(cestaDao)
        viewModel = ViewModelProvider(requireActivity(), viewModelFactory)[CestaViewModel::class.java]

        val adapter = CestaAdapter(emptyList(), this)
        binding.rvProductos.layoutManager = LinearLayoutManager(requireContext())
        binding.rvProductos.adapter = adapter

        viewModel.todosLosItems.observe(viewLifecycleOwner) { items ->
            val isCestaVacia = items.isNullOrEmpty()
            binding.tvEmptyCesta.isVisible = isCestaVacia
            binding.rvProductos.isVisible = !isCestaVacia
            binding.totalSection.isVisible = !isCestaVacia
            adapter.actualizarItems(items)
        }

        viewModel.total.observe(viewLifecycleOwner) {
            binding.tvTotal.text = String.format("Total: %.2f €", it)
        }

        binding.btnPedir.setOnClickListener {
            viewModel.vaciarCesta()
        }

        return binding.root
    }

    override fun onIncreaseQuantity(item: CestaEntity) {
        viewModel.aumentarCantidad(item)
    }

    override fun onDecreaseQuantity(item: CestaEntity) {
        viewModel.disminuirCantidad(item)
    }
}