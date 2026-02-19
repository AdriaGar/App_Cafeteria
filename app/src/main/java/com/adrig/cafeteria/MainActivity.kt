package com.adrig.cafeteria

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.adrig.cafeteria.Sesion.Sesion
import com.adrig.cafeteria.cafeteria.Cafeteria
import com.google.firebase.auth.FirebaseAuth

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val auth = FirebaseAuth.getInstance()
        if (auth.currentUser != null) {
            // Usuario ya ha iniciado sesión, ir a la Cafeteria
            startActivity(Intent(this, Cafeteria::class.java))
        } else {
            // Usuario no ha iniciado sesión, ir a la pantalla de Sesion
            startActivity(Intent(this, Sesion::class.java))
        }
        finish()
    }
}