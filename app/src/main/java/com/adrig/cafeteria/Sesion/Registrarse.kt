package com.adrig.cafeteria.Sesion

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.lifecycle.lifecycleScope
import com.adrig.cafeteria.databinding.FragmentRegistrarseBinding
import kotlinx.coroutines.launch

class Registrarse : Fragment() {

    private lateinit var binding: FragmentRegistrarseBinding
    private val viewModel: ViewModelRegistrarse by activityViewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentRegistrarseBinding.inflate(inflater, container, false)

        binding.btnRegistrarse.setOnClickListener {
            val email = binding.etEmail.text.toString().trim()
            val password = binding.etPassword.text.toString().trim()
            val confirmPassword = binding.etConfirmPassword.text.toString().trim()

            if (email.isEmpty() || password.isEmpty()) {
                Toast.makeText(requireContext(), "El correo y la contraseña no pueden estar vacíos", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (password == confirmPassword) {
                viewModel.registrarse(email, password)
            } else {
                Toast.makeText(requireContext(), "Las contraseñas no coinciden", Toast.LENGTH_SHORT).show()
            }
        }

        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.authState.collect {
                when (it) {
                    is AuthenticationState.Success -> {
                        Toast.makeText(requireContext(), "Registro correcto. Ahora inicia sesión.", Toast.LENGTH_LONG).show()
                        (activity as? Sesion)?.navigateToLogin()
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