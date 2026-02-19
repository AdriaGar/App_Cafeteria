package com.adrig.cafeteria.data.models

import com.adrig.cafeteria.data.database.CestaFirestore
import com.google.firebase.firestore.DocumentId
import com.google.firebase.firestore.ServerTimestamp
import java.util.Date

data class Pedido(
    @DocumentId val id: String? = null,
    val items: List<CestaFirestore> = emptyList(),
    @ServerTimestamp val timestamp: Date? = null,
    val total: Double = 0.0
)
