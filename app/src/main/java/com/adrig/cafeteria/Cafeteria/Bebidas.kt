package com.adrig.cafeteria.Cafeteria

import ProductoAdapter
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import com.adrig.cafeteria.data.database.ProductoEntity
import com.adrig.cafeteria.databinding.FragmentBebidasBinding


class Bebidas : Fragment() {

    lateinit var binding : FragmentBebidasBinding
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentBebidasBinding.inflate(inflater)

        val productos = listOf(
            ProductoEntity(6, "Coca-Cola", 1.80f, "Bebidas"),
            ProductoEntity(7, "Fanta", 1.80f, "Bebidas"),
            ProductoEntity(8, "Café con Leche", 1.60f, "Bebidas")
        )

        binding.rvProductos.layoutManager = LinearLayoutManager(requireContext())
        binding.rvProductos.adapter = ProductoAdapter(productos)

        return binding.root
    }
}