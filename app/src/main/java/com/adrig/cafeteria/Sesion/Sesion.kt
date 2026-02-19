package com.adrig.cafeteria.Sesion

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.adrig.cafeteria.R
import com.adrig.cafeteria.databinding.ActivitySesionBinding

class Sesion : AppCompatActivity() {

    private lateinit var binding: ActivitySesionBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySesionBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.bottomNavigationSesion.setOnItemSelectedListener { item ->
            var selectedFragment: Fragment? = null
            val title: String
            when (item.itemId) {
                R.id.nav_iniciar_sesion -> {
                    selectedFragment = IniciarSesion()
                    title = "Iniciar Sesión"
                }
                R.id.nav_registrarse -> {
                    selectedFragment = Registrarse()
                    title = "Registrarse"
                }
                else -> return@setOnItemSelectedListener false
            }
            supportFragmentManager.beginTransaction()
                .replace(R.id.fragment_container_sesion, selectedFragment)
                .commit()
            binding.topAppBarSesion.title = title
            true
        }

        if (savedInstanceState == null) {
            binding.bottomNavigationSesion.selectedItemId = R.id.nav_iniciar_sesion
            binding.topAppBarSesion.title = "Iniciar Sesión"
        }
    }

    fun navigateToLogin() {
        binding.bottomNavigationSesion.selectedItemId = R.id.nav_iniciar_sesion
    }
}