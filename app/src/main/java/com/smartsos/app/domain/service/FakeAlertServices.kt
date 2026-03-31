package com.smartsos.app.domain.service

import com.smartsos.app.data.model.Contact
import com.smartsos.app.data.model.UserLocation
import kotlinx.coroutines.delay

class FakeLocationProvider : LocationProvider {
    override suspend fun getCurrentLocation(): UserLocation {
        delay(500)
        return UserLocation(
            latitude = 12.9716,
            longitude = 77.5946,
            accuracyMeters = 18f
        )
    }

    override suspend fun getLastKnownLocation(): UserLocation = getCurrentLocation()
}

class FakeAlertRepository : AlertRepository {
    override suspend fun sendAlert(location: UserLocation?, contacts: List<Contact>): Result<Unit> {
        delay(800)
        return if (contacts.isNotEmpty()) {
            Result.success(Unit)
        } else {
            Result.failure(IllegalStateException("No emergency contacts configured"))
        }
    }
}

class FakeSmsSender : SmsSender {
    override suspend fun sendEmergencySms(contacts: List<Contact>, message: String): Result<Unit> {
        delay(700)
        return if (contacts.isNotEmpty() && message.isNotBlank()) {
            Result.success(Unit)
        } else {
            Result.failure(IllegalStateException("SMS payload is incomplete"))
        }
    }
}
