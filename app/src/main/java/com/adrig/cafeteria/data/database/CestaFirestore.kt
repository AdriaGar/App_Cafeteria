package com.adrig.cafeteria.data.database

import com.google.firebase.firestore.DocumentId

data class CestaFirestore(
    @DocumentId val id: String? = null, // Para almacenar el ID del documento de Firestore
    val productoId: Int = 0,
    val nombre: String = "",
    val precio: Float = 0.0f,
    var cantidad: Int = 0
)
