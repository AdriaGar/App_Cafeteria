package com.adrig.cafeteria.data.repository

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.adrig.cafeteria.Sesion.Sesion
import com.adrig.cafeteria.data.database.UsuarioDao
import com.adrig.cafeteria.data.database.UsuarioEntity
import com.adrig.cafeteria.databinding.ActivityMainBinding

class UsuarioRepository (private val dao : UsuarioDao) {
    suspend fun insert(usuario : UsuarioEntity) = dao.insert(usuario)
    suspend fun getUserByEmail(email : String) = dao.getUserByEmail(email)
}

class MainActivity : AppCompatActivity() {

    lateinit var binding : ActivityMainBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val intent = Intent(this, Sesion::class.java)
        startActivity(intent)
    }
}