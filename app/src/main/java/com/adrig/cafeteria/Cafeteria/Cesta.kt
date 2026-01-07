package com.adrig.cafeteria.Cafeteria

import ProductoAdapter
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import com.adrig.cafeteria.data.database.ProductoEntity
import com.adrig.cafeteria.databinding.FragmentCestaBinding

class Cesta : Fragment() {

    lateinit var binding: FragmentCestaBinding

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentCestaBinding.inflate(inflater)

        val productos = listOf(
            ProductoEntity(4, "Agua", 1.00f, "Bebidas"),
            ProductoEntity(5, "Bocadillo", 3.50f, "Comidas")
        )

        binding.rvProductos.layoutManager = LinearLayoutManager(requireContext())
        binding.rvProductos.adapter = ProductoAdapter(productos)

        return binding.root
    }

}