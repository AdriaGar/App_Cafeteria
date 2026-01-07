package com.adrig.cafeteria.Sesion

import android.app.Application
import android.util.Log
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.adrig.cafeteria.data.database.AppDatabase
import com.adrig.cafeteria.data.database.UsuarioEntity
import com.adrig.cafeteria.data.repository.UsuarioRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class ViewModelIniciarSesion (application: Application) : AndroidViewModel(application) {
    private val db = AppDatabase.getDatabase(application)
    private val usuarioRepo = UsuarioRepository(db.usuarioDao())

    fun inicioSesion(correo: String, contraseña: String, callback: (Boolean) -> Unit) {
        viewModelScope.launch {
            try {
                val usuario = usuarioRepo.getUserByEmail(correo)
                val exito = usuario?.contraseña == contraseña
                withContext(Dispatchers.Main) {
                    callback(exito)
                }
            } catch (e: Exception) {
                Log.e("DB_ERROR", "Error login: ${e.localizedMessage}")
                withContext(Dispatchers.Main) {
                    callback(false)
                }
            }
        }
    }


}