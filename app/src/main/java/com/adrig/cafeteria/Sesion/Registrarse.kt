package com.adrig.cafeteria.Sesion

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.navigation.fragment.findNavController
import com.adrig.cafeteria.R
import com.adrig.cafeteria.databinding.FragmentRegistrarseBinding
import kotlin.toString

class Registrarse : Fragment() {
    lateinit var binding : FragmentRegistrarseBinding

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentRegistrarseBinding.inflate(inflater)

        binding.btnRegistro.setOnClickListener {
            if (comprovarCampos()) {
                findNavController().navigate(R.id.action_registrarse_to_iniciarSesion, null)
            }
        }



        return binding.root
    }

    private fun comprovarCampos(): Boolean {
        var exito = false
        if (binding.etNombre.text.toString().isEmpty()) Toast.makeText(context, "Nombre de usuario no puede estar vacio", Toast.LENGTH_SHORT).show()
        else if (binding.etCorreo.text.toString().isEmpty()) Toast.makeText(context, "Correo electronico no puede estar vacio", Toast.LENGTH_SHORT).show()
        else if (binding.etPassword.text.toString().isEmpty()) Toast.makeText(context, "Contraseña no puede estar vacio", Toast.LENGTH_SHORT).show()
        else exito = true

        return exito

    }
}


