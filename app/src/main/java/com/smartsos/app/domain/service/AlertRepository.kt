package com.smartsos.app.domain.service

import com.smartsos.app.data.model.Contact
import com.smartsos.app.data.model.UserLocation

interface AlertRepository {
    suspend fun sendAlert(location: UserLocation?, contacts: List<Contact>): Result<Unit>
}
