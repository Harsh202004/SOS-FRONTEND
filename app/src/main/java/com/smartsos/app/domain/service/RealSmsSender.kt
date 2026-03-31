package com.smartsos.app.domain.service

import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.telephony.SmsManager
import com.smartsos.app.data.model.Contact
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class RealSmsSender(private val context: Context) : SmsSender {

    private val smsManager = SmsManager.getDefault()

    override suspend fun sendEmergencySms(contacts: List<Contact>, message: String): Result<Unit> {
        return withContext(Dispatchers.IO) {
            try {
                contacts.forEach { contact ->
                    val sentIntent = PendingIntent.getBroadcast(
                        context,
                        0,
                        Intent("SMS_SENT"),
                        PendingIntent.FLAG_IMMUTABLE
                    )

                    smsManager.sendTextMessage(
                        contact.phoneNumber,
                        null,
                        message,
                        sentIntent,
                        null
                    )
                }
                Result.success(Unit)
            } catch (e: Exception) {
                Result.failure(e)
            }
        }
    }
}
