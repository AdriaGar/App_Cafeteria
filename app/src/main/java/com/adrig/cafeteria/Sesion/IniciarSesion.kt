package com.adrig.cafeteria.Sesion

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.fragment.findNavController
import com.adrig.cafeteria.R
import com.adrig.cafeteria.databinding.FragmentIniciarSesionBinding

class IniciarSesion : Fragment() {

    lateinit var binding : FragmentIniciarSesionBinding
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentIniciarSesionBinding.inflate(inflater)

        binding.tvRegistro.setOnClickListener {
            findNavController().navigate(R.id.action_iniciarSesion_to_registrarse, null)
        }

        return binding.root
    }

}