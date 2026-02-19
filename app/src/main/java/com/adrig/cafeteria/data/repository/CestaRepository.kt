package com.adrig.cafeteria.data.repository

import com.adrig.cafeteria.data.database.CestaFirestore
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.CollectionReference
import com.google.firebase.firestore.ktx.firestore
import com.google.firebase.ktx.Firebase
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.tasks.await

class CestaRepository {

    private val db = Firebase.firestore
    private val auth = FirebaseAuth.getInstance()

    private fun getCestaCollection(): CollectionReference? {
        val userId = auth.currentUser?.uid
        return userId?.let { db.collection("users").document(it).collection("cesta") }
    }

    fun getCesta(): Flow<List<CestaFirestore>> = flow {
        val collection = getCestaCollection()
        if (collection != null) {
            val snapshot = collection.get().await()
            val cesta = snapshot.toObjects(CestaFirestore::class.java)
            emit(cesta)
        } else {
            emit(emptyList()) // Emit empty list if user is not logged in
        }
    }

    suspend fun addProducto(cestaItem: CestaFirestore) {
        val collection = getCestaCollection() ?: return
        val existingItemQuery = collection.whereEqualTo("productoId", cestaItem.productoId).get().await()

        if (existingItemQuery.isEmpty) {
            collection.add(cestaItem).await()
        } else {
            val docId = existingItemQuery.documents.first().id
            val existingItem = existingItemQuery.documents.first().toObject(CestaFirestore::class.java)
            if (existingItem != null) {
                val newQuantity = existingItem.cantidad + cestaItem.cantidad
                collection.document(docId).update("cantidad", newQuantity).await()
            }
        }
    }

    suspend fun updateProducto(cestaItem: CestaFirestore) {
        cestaItem.id?.let {
            getCestaCollection()?.document(it)?.set(cestaItem)?.await()
        }
    }

    suspend fun deleteProducto(cestaItem: CestaFirestore) {
        cestaItem.id?.let {
            getCestaCollection()?.document(it)?.delete()?.await()
        }
    }

    suspend fun vaciarCesta() {
        val collection = getCestaCollection() ?: return
        val snapshot = collection.get().await()
        val batch = db.batch()
        for (document in snapshot.documents) {
            batch.delete(document.reference)
        }
        batch.commit().await()
    }
}