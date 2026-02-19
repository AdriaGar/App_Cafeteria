package com.adrig.cafeteria.Sesion

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.lifecycle.lifecycleScope
import com.adrig.cafeteria.cafeteria.Cafeteria
import com.adrig.cafeteria.databinding.FragmentIniciarSesionBinding
import kotlinx.coroutines.launch

class IniciarSesion : Fragment() {

    private lateinit var binding: FragmentIniciarSesionBinding
    private val viewModel: ViewModelRegistrarse by activityViewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentIniciarSesionBinding.inflate(inflater, container, false)

        binding.btnIniciarSesion.setOnClickListener {
            val email = binding.etEmail.text.toString().trim()
            val password = binding.etPassword.text.toString().trim()

            if (email.isEmpty() || password.isEmpty()) {
                Toast.makeText(requireContext(), "El correo y la contraseña no pueden estar vacíos", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            viewModel.iniciarSesion(email, password)
        }

        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.authState.collect {
                when (it) {
                    is AuthenticationState.Success -> {
                        Toast.makeText(requireContext(), "Inicio de sesión correcto", Toast.LENGTH_SHORT).show()
                        val intent = Intent(requireActivity(), Cafeteria::class.java)
                        intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                        startActivity(intent)
                        requireActivity().finish()
                    }
                    is AuthenticationState.Error -> {
                        Toast.makeText(requireContext(), "Error: ${it.message}", Toast.LENGTH_SHORT).show()
                    }
                    is AuthenticationState.Loading -> {
                        // Aquí se podría mostrar una barra de progreso
                    }
                    else -> Unit
                }
            }
        }

        return binding.root
    }
}