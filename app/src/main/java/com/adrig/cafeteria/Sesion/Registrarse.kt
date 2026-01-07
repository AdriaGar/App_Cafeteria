package com.adrig.cafeteria.Sesion

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import com.adrig.cafeteria.R
import com.adrig.cafeteria.databinding.FragmentRegistrarseBinding
import kotlin.toString

class Registrarse : Fragment() {
    lateinit var binding : FragmentRegistrarseBinding
    private val viewModel : ViewModelRegistrarse by activityViewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        binding = FragmentRegistrarseBinding.inflate(inflater)

        binding.btnRegistro.setOnClickListener {
            val nombre = binding.etNombre.text.toString()
            val correo = binding.etCorreo.text.toString()
            val contraseña  = binding.etPassword.text.toString()

            if (comprovarCampos(nombre, correo, contraseña)) {
                viewModel.registrarUsuario(nombre, correo, contraseña) { success ->
                    if (success) {
                        findNavController().navigate(R.id.action_registrarse_to_iniciarSesion)
                    }
                }

            }
        }



        return binding.root
    }

    private fun comprovarCampos(nombre : String, correo : String, contraseña : String): Boolean {
        if (nombre.isEmpty()) Toast.makeText(context, "Nombre de usuario no puede estar vacio", Toast.LENGTH_SHORT).show()
        else if (correo.isEmpty()) Toast.makeText(context, "Correo electronico no puede estar vacio", Toast.LENGTH_SHORT).show()
        else if (contraseña.isEmpty()) Toast.makeText(context, "Contraseña no puede estar vacio", Toast.LENGTH_SHORT).show()
        else return true

        return false
    }
}


