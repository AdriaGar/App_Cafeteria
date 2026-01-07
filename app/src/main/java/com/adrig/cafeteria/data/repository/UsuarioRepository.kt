package com.adrig.cafeteria.data.repository

import com.adrig.cafeteria.data.database.UsuarioDao
import com.adrig.cafeteria.data.database.UsuarioEntity

class UsuarioRepository (private val dao : UsuarioDao) {
    suspend fun insert(usuario : UsuarioEntity) = dao.insert(usuario)
    suspend fun getUserByEmail(email : String) = dao.getUserByEmail(email)
}