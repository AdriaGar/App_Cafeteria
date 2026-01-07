package com.adrig.cafeteria.Sesion

import android.app.Application
import android.util.Log
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.adrig.cafeteria.data.database.AppDatabase
import com.adrig.cafeteria.data.database.UsuarioEntity
import com.adrig.cafeteria.data.repository.UsuarioRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class ViewModelRegistrarse  (application : Application) : AndroidViewModel(application){
    private val db = AppDatabase.getDatabase(application)
    private val usuarioRepo = UsuarioRepository(db.usuarioDao())

    fun registrarUsuario(usuario: String, correo: String, contraseña: String, callback: (Boolean) -> Unit) {
        viewModelScope.launch {
            try {
                usuarioRepo.insert(UsuarioEntity(correo, usuario, contraseña))
                Log.d("DB", "Usuario insertado: $usuario / $correo")
                withContext(Dispatchers.Main) { callback(true) }
            } catch (e: Exception) {
                Log.e("DB_ERROR", "Error al insertar usuario: ${e.localizedMessage}")
                withContext(Dispatchers.Main) { callback(false) }
            }
        }
    }

}