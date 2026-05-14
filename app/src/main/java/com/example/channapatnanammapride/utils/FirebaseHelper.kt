package com.example.channapatnanammapride.utils

import android.util.Log
import com.example.channapatnanammapride.data.model.Artisan
import com.example.channapatnanammapride.data.model.OrderItem
import com.example.channapatnanammapride.data.model.ToyProduct
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.SetOptions
import kotlinx.coroutines.tasks.await

object FirebaseHelper {
    private const val TAG = "FirebaseHelper"
    private val db: FirebaseFirestore? by lazy {
        try {
            FirebaseFirestore.getInstance()
        } catch (e: Exception) {
            Log.e(TAG, "Error getting Firebase instance", e)
            null
        }
    }

    suspend fun getToys(): List<ToyProduct> {
        val firestore = db ?: return emptyList()
        return try {
            val snapshot = firestore.collection("toys").get().await()
            snapshot.documents.mapNotNull { doc ->
                // Map Firestore document to ToyProduct manually since fields might differ
                ToyProduct(
                    name = doc.getString("name") ?: "",
                    price = doc.getString("price") ?: "",
                    stock = doc.getString("stock") ?: "",
                    imageUrl = doc.getString("imageUrl") ?: "",
                    color = androidx.compose.ui.graphics.Color.White, // Default color
                    isOutOfStock = doc.getBoolean("isOutOfStock") ?: false
                )
            }
        } catch (e: Exception) {
            Log.e(TAG, "Error fetching toys", e)
            emptyList()
        }
    }

    suspend fun placeOrder(order: OrderItem, userId: String) {
        val firestore = db ?: return
        try {
            firestore.collection("users").document(userId)
                .collection("orders").document(order.id)
                .set(order)
                .await()
        } catch (e: Exception) {
            Log.e(TAG, "Error placing order", e)
        }
    }

    suspend fun saveArtisan(artisan: Artisan) {
        val firestore = db ?: return
        try {
            firestore.collection("artisans").document(artisan.id)
                .set(artisan, SetOptions.merge())
                .await()
        } catch (e: Exception) {
            Log.e(TAG, "Error saving artisan", e)
        }
    }
    
    suspend fun getArtisans(): List<Artisan> {
        val firestore = db ?: return emptyList()
        return try {
            val snapshot = firestore.collection("artisans").get().await()
            snapshot.toObjects(Artisan::class.java)
        } catch (e: Exception) {
            Log.e(TAG, "Error fetching artisans", e)
            emptyList()
        }
    }
}
