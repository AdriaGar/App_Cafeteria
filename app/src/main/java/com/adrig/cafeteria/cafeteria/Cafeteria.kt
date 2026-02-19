package com.adrig.cafeteria.cafeteria

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.updatePadding
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import com.adrig.cafeteria.R
import com.adrig.cafeteria.Sesion.Sesion
import com.adrig.cafeteria.data.database.AppDatabase
import com.adrig.cafeteria.data.database.ProductoEntity
import com.adrig.cafeteria.databinding.ActivityCafeteriaBinding
import com.adrig.cafeteria.historial.Pedidos
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.google.firebase.auth.FirebaseAuth
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

class Cafeteria : AppCompatActivity() {

    private lateinit var binding: ActivityCafeteriaBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)
        binding = ActivityCafeteriaBinding.inflate(layoutInflater)
        setContentView(binding.root)

        lifecycleScope.launch(Dispatchers.IO) {
            val productoDao = AppDatabase.getDatabase(applicationContext).productoDao()

            if (productoDao.getAll().first().isEmpty()) {
                // Insertar nuevos datos de ejemplo solo si la base de datos está vacía
                // Comidas
                productoDao.insert(ProductoEntity(0, "Hamburguesa con queso", 6.5f, "Comidas"))
                productoDao.insert(ProductoEntity(0, "Bocadillo de tortilla", 4.0f, "Comidas"))
                productoDao.insert(ProductoEntity(0, "Ensalada César", 7.0f, "Comidas"))
                productoDao.insert(ProductoEntity(0, "Pizza Margarita", 8.0f, "Comidas"))
                productoDao.insert(ProductoEntity(0, "Croquetas de jamón", 5.0f, "Comidas"))

                // Bebidas
                productoDao.insert(ProductoEntity(0, "Refresco de cola", 2.5f, "Bebidas"))
                productoDao.insert(ProductoEntity(0, "Zumo de naranja natural", 3.0f, "Bebidas"))
                productoDao.insert(ProductoEntity(0, "Agua Mineral", 1.5f, "Bebidas"))
                productoDao.insert(ProductoEntity(0, "Café con leche", 1.8f, "Bebidas"))
                productoDao.insert(ProductoEntity(0, "Té verde", 1.6f, "Bebidas"))

                // Postres
                productoDao.insert(ProductoEntity(0, "Tarta de chocolate", 4.5f, "Postres"))
                productoDao.insert(ProductoEntity(0, "Flan de huevo", 3.0f, "Postres"))
                productoDao.insert(ProductoEntity(0, "Fruta de temporada", 2.5f, "Postres"))
                productoDao.insert(ProductoEntity(0, "Yogur griego", 2.0f, "Postres"))
            }
        }

        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { view, windowInsets ->
            val insets = windowInsets.getInsets(WindowInsetsCompat.Type.systemBars())
            binding.appBarLayout.updatePadding(top = insets.top)
            binding.bottomNavigation.updatePadding(bottom = insets.bottom)
            windowInsets
        }

        binding.topAppBar.setOnMenuItemClickListener { menuItem ->
            when (menuItem.itemId) {
                R.id.action_profile -> {
                    showLogoutDialog()
                    true
                }
                else -> false
            }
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
                R.id.nav_pedidos -> {
                    selectedFragment = Pedidos()
                    title = "Historial de Pedidos"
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

    private fun showLogoutDialog() {
        MaterialAlertDialogBuilder(this)
            .setTitle("Cerrar Sesión")
            .setMessage("¿Estás seguro de que quieres cerrar la sesión?")
            .setNegativeButton("Cancelar", null)
            .setPositiveButton("Cerrar Sesión") { _, _ ->
                FirebaseAuth.getInstance().signOut()
                val intent = Intent(this, Sesion::class.java)
                intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                startActivity(intent)
                finish()
            }
            .show()
    }
}