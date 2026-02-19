package com.adrig.cafeteria.data.repository

import com.adrig.cafeteria.data.models.Pedido
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.CollectionReference
import com.google.firebase.firestore.Query
import com.google.firebase.firestore.ktx.firestore
import com.google.firebase.ktx.Firebase
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.tasks.await

class PedidosRepository {

    private val db = Firebase.firestore
    private val auth = FirebaseAuth.getInstance()

    private fun getPedidosCollection(): CollectionReference? {
        val userId = auth.currentUser?.uid
        return userId?.let { db.collection("users").document(it).collection("pedidos") }
    }

    fun getPedidos(): Flow<List<Pedido>> = flow {
        val collection = getPedidosCollection()
        if (collection != null) {
            val snapshot = collection.orderBy("timestamp", Query.Direction.DESCENDING).get().await()
            val pedidos = snapshot.toObjects(Pedido::class.java)
            emit(pedidos)
        } else {
            emit(emptyList()) // Emit empty list if user is not logged in
        }
    }

    suspend fun crearPedido(pedido: Pedido) {
        getPedidosCollection()?.add(pedido)?.await()
    }
}