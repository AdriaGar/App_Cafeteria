package com.adrig.cafeteria.Cafeteria

import ProductoAdapter
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import com.adrig.cafeteria.data.database.ProductoEntity
import com.adrig.cafeteria.databinding.FragmentPostresBinding

class Postres : Fragment() {

    lateinit var binding: FragmentPostresBinding
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentPostresBinding.inflate(inflater)

        val productos = listOf(
            ProductoEntity(9, "Tarta de queso", 4.50f, "Postres"),
            ProductoEntity(10, "Brownie", 3.80f, "Postres"),
            ProductoEntity(11, "Helado", 2.50f, "Postres")
        )

        binding.rvProductos.layoutManager = LinearLayoutManager(requireContext())
        binding.rvProductos.adapter = ProductoAdapter(productos)

        return binding.root
    }

}