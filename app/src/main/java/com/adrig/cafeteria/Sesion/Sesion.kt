package com.adrig.cafeteria.Sesion

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.adrig.cafeteria.databinding.ActivitySesionBinding

class Sesion : AppCompatActivity() {
    lateinit var binding : ActivitySesionBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySesionBinding.inflate(layoutInflater)
        setContentView(binding.root)
    }
}