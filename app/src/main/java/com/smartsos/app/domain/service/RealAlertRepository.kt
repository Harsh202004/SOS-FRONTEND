package com.smartsos.app.domain.service

import com.google.firebase.firestore.FirebaseFirestore
import com.smartsos.app.data.model.Contact
import com.smartsos.app.data.model.UserLocation
import kotlinx.coroutines.tasks.await

class RealAlertRepository : AlertRepository {

    private val db: FirebaseFirestore? = try {
        FirebaseFirestore.getInstance()
    } catch (e: Exception) {
        null // Firebase not initialized
    }

    override suspend fun sendAlert(location: UserLocation?, contacts: List<Contact>): Result<Unit> {
        if (db == null) {
            // Firebase not available, return failure
            return Result.failure(Exception("Firebase not initialized"))
        }
        return try {
            val alertData = hashMapOf(
                "timestamp" to System.currentTimeMillis(),
                "location" to location?.let {
                    mapOf(
                        "latitude" to it.latitude,
                        "longitude" to it.longitude,
                        "accuracy" to it.accuracyMeters,
                        "mapsLink" to it.mapsLink()
                    )
                },
                "contacts" to contacts.map { contact ->
                    mapOf(
                        "id" to contact.id,
                        "name" to contact.name,
                        "phoneNumber" to contact.phoneNumber
                    )
                }
            )

            db.collection("alerts").add(alertData).await()
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
