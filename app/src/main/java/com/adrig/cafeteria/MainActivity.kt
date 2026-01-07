package com.adrig.cafeteria

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.adrig.cafeteria.Sesion.Sesion
import com.adrig.cafeteria.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    lateinit var binding : ActivityMainBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        val splashScreen = installSplashScreen()
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Mantener la splash screen visible hasta que decidamos lo contrario
        splashScreen.setKeepOnScreenCondition { true }

        val intent = Intent(this, Sesion::class.java)
        startActivity(intent)
        finish() // Finalizar MainActivity para que no se pueda volver a ella
    }
}