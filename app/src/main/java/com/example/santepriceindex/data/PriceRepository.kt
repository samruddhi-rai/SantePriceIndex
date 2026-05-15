package com.example.santepriceindex.data

import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.snapshots
import com.google.firebase.firestore.toObjects
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class PriceRepository {
    private val firestore = FirebaseFirestore.getInstance()

    /**
     * Fetches daily prices from Firestore in real-time.
     * Expects a collection named "mandi_prices".
     */
    fun getDailyMandiPrices(): Flow<List<MandiItem>> {
        return firestore.collection("mandi_prices")
            .snapshots()
            .map { snapshot ->
                snapshot.toObjects<MandiItem>()
            }
    }

    /**
     * Helper method to upload mock data to Firestore (for initial setup)
     * You can call this once from an Activity to populate your database.
     */
    fun uploadMockData() {
        val collection = firestore.collection("mandi_prices")
        MockData.items.forEach { item ->
            collection.document(item.name).set(item)
        }
    }
}
