package com.adrig.cafeteria.cafeteria

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.view.isVisible
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.adrig.cafeteria.data.database.AppDatabase
import com.adrig.cafeteria.data.repository.CestaRepository
import com.adrig.cafeteria.data.repository.PedidosRepository
import com.adrig.cafeteria.databinding.FragmentComidasBinding
import com.google.protobuf.LazyStringArrayList.emptyList
import kotlin.collections.emptyList

class Comidas : Fragment() {

    private lateinit var binding: FragmentComidasBinding
    private lateinit var cafeteriaViewModel: CafeteriaViewModel
    private lateinit var cestaViewModel: CestaViewModel
    private lateinit var adapter: ProductoAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentComidasBinding.inflate(inflater, container, false)

        val appDatabase = AppDatabase.getDatabase(requireContext())
        val cafeteriaViewModelFactory = CafeteriaViewModelFactory(appDatabase.productoDao())
        cafeteriaViewModel = ViewModelProvider(this, cafeteriaViewModelFactory)[CafeteriaViewModel::class.java]

        val cestaRepository = CestaRepository()
        val pedidosRepository = PedidosRepository()
        val cestaViewModelFactory = CestaViewModelFactory(cestaRepository, pedidosRepository)
        cestaViewModel = ViewModelProvider(requireActivity(), cestaViewModelFactory)[CestaViewModel::class.java]

        adapter = ProductoAdapter(emptyList()) { selectionCount ->
            binding.btnAddToCart.isVisible = selectionCount > 0
        }
        binding.rvProductos.layoutManager = LinearLayoutManager(requireContext())
        binding.rvProductos.adapter = adapter

        cafeteriaViewModel.getProductosPorSeccion("Comidas").observe(viewLifecycleOwner) { productos ->
            adapter.submitList(productos)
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