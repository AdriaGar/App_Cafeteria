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
import com.adrig.cafeteria.databinding.FragmentBebidasBinding

class Bebidas : Fragment() {

    private lateinit var binding: FragmentBebidasBinding
    private lateinit var cafeteriaViewModel: CafeteriaViewModel
    private lateinit var cestaViewModel: CestaViewModel
    private lateinit var adapter: ProductoAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentBebidasBinding.inflate(inflater, container, false)

        val appDatabase = AppDatabase.getDatabase(requireContext())
        val cafeteriaViewModelFactory = CafeteriaViewModelFactory(appDatabase.productoDao())
        cafeteriaViewModel = ViewModelProvider(this, cafeteriaViewModelFactory)[CafeteriaViewModel::class.java]

        val cestaViewModelFactory = CestaViewModelFactory(appDatabase.cestaDao())
        cestaViewModel = ViewModelProvider(requireActivity(), cestaViewModelFactory)[CestaViewModel::class.java]

        adapter = ProductoAdapter(emptyList()) { selectionCount ->
            binding.btnAddToCart.isVisible = selectionCount > 0
        }
        binding.rvProductos.layoutManager = LinearLayoutManager(requireContext())
        binding.rvProductos.adapter = adapter

        cafeteriaViewModel.getProductosPorSeccion("Bebidas").observe(viewLifecycleOwner) {
            adapter.actualizarProductos(it)
        }

        binding.btnAddToCart.setOnClickListener {
            adapter.getSelectedItems().forEach {
                cestaViewModel.agregarProducto(it)
            }
            adapter.clearSelection()
            binding.btnAddToCart.isVisible = false
        }

        return binding.root
    }
}