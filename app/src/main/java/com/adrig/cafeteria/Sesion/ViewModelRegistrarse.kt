package com.adrig.cafeteria.Sesion

import android.app.Application
import com.adrig.cafeteria.data.database.AppDatabase
import com.adrig.cafeteria.data.database.UsuarioEntity
import com.adrig.cafeteria.data.repository.UsuarioRepository

class ViewModelRegistrarse (application : Application){
    private val db = AppDatabase.getDatabase(application)
    private val usuarioRepo = UsuarioRepository(db.usuarioDao())

    suspend fun registrarUsuario(usuario : String, correo : String, contraseña : String){
        usuarioRepo.insert(UsuarioEntity(correo, usuario, contraseña))
    }
}