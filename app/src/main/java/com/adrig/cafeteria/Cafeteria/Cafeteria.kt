package com.adrig.cafeteria.Cafeteria

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.updatePadding
import androidx.fragment.app.Fragment
import com.adrig.cafeteria.R
import com.adrig.cafeteria.databinding.ActivityCafeteriaBinding

class Cafeteria : AppCompatActivity() {

    private lateinit var binding: ActivityCafeteriaBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)
        binding = ActivityCafeteriaBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { view, windowInsets ->
            val insets = windowInsets.getInsets(WindowInsetsCompat.Type.systemBars())

            binding.appBarLayout.updatePadding(top = insets.top)

            binding.bottomNavigation.updatePadding(bottom = insets.bottom)

            windowInsets
        }

        binding.bottomNavigation.setOnItemSelectedListener { item ->
            var selectedFragment: Fragment? = null
            val title: String
            when (item.itemId) {
                R.id.nav_comidas -> {
                    selectedFragment = Comidas()
                    title = "Comidas"
                }
                R.id.nav_bebidas -> {
                    selectedFragment = Bebidas()
                    title = "Bebidas"
                }
                R.id.nav_postres -> {
                    selectedFragment = Postres()
                    title = "Postres"
                }
                R.id.nav_cesta -> {
                    selectedFragment = Cesta()
                    title = "Cesta"
                }
                else -> return@setOnItemSelectedListener false
            }
            supportFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, selectedFragment)
                .commit()
            binding.topAppBar.title = title
            true
        }

        if (savedInstanceState == null) {
            binding.bottomNavigation.selectedItemId = R.id.nav_comidas
            binding.topAppBar.title = "Comidas"
        }
    }
}