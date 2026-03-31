package com.smartsos.app.domain.service

import com.smartsos.app.data.model.Contact

interface SmsSender {
    suspend fun sendEmergencySms(contacts: List<Contact>, message: String): Result<Unit>
}
