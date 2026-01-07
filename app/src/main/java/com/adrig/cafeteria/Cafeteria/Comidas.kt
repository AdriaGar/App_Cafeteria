package com.adrig.cafeteria.Cafeteria

import ProductoAdapter
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import com.adrig.cafeteria.R
import com.adrig.cafeteria.data.database.ProductoEntity
import com.adrig.cafeteria.databinding.FragmentComidasBinding

class Comidas : Fragment() {

    lateinit var binding : FragmentComidasBinding
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentComidasBinding.inflate(inflater)


        val productos = listOf(
            ProductoEntity(1, "Café", 1.50f, "Comidas"),
            ProductoEntity(2, "Croissant", 2.00f, "Comidas"),
            ProductoEntity(3, "Zumo", 2.50f, "Comidas")
        )

        binding.rvProductos.layoutManager = LinearLayoutManager(requireContext())
        binding.rvProductos.adapter = ProductoAdapter(productos)



        return binding.root
    }

}