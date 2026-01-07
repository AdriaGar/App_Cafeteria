package com.adrig.cafeteria.Sesion

import android.content.Context
import android.content.Intent
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import com.adrig.cafeteria.Cafeteria.Cafeteria
import com.adrig.cafeteria.R
import com.adrig.cafeteria.databinding.FragmentIniciarSesionBinding

class IniciarSesion : Fragment() {

    lateinit var binding : FragmentIniciarSesionBinding
    private val viewModel : ViewModelIniciarSesion by activityViewModels()
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentIniciarSesionBinding.inflate(inflater)
        cargarSesion()

        binding.tvRegistro.setOnClickListener {
            findNavController().navigate(R.id.action_iniciarSesion_to_registrarse, null)
        }

        binding.btnLogin.setOnClickListener {
            val correo = binding.etCorreo.text.toString()
            val contraseña = binding.etPassword.text.toString()

            if (comprovarCampos(correo, contraseña)) {
                viewModel.inicioSesion(correo, contraseña) { exito ->
                    if (exito) {
                        Toast.makeText(context, "Login correcto", Toast.LENGTH_SHORT).show()
                        val intent = Intent(requireContext(), Cafeteria::class.java)
                        startActivity(intent)
                    } else {
                        Toast.makeText(context, "Usuario o contraseña incorrectos", Toast.LENGTH_SHORT).show()
                    }
                }
                guardarSesion()
            }
        }



        return binding.root
    }

    private fun comprovarCampos(correo : String, contraseña : String): Boolean {
        if (correo.isEmpty()) Toast.makeText(context, "Correo electronico no puede estar vacio", Toast.LENGTH_SHORT).show()
        else if (contraseña.isEmpty()) Toast.makeText(context, "Contraseña no puede estar vacio", Toast.LENGTH_SHORT).show()
        else return true

        return false
    }

    private fun guardarSesion() {
        val prefs = requireContext()
            .getSharedPreferences("sesion", Context.MODE_PRIVATE)

        val recordar = binding.cbRecordar.isChecked

        prefs.edit()
            .putBoolean("logueado", recordar)
            .putString("email", binding.etCorreo.text.toString())
            .apply()
    }

    private fun cargarSesion() {
        val prefs = requireContext()
            .getSharedPreferences("sesion", Context.MODE_PRIVATE)

        if (prefs.getBoolean("logueado", false)) {
            val intent = Intent(requireContext(), Cafeteria::class.java)
            startActivity(intent)
        }
    }



}