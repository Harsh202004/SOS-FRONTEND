package com.smartsos.app.presentation.viewmodel

import android.app.Application
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.smartsos.app.data.model.Contact
import com.smartsos.app.data.model.UserLocation
import com.smartsos.app.domain.service.AlertRepository
import com.smartsos.app.domain.service.LocationProvider
import com.smartsos.app.domain.service.RealAlertRepository
import com.smartsos.app.domain.service.RealLocationProvider
import com.smartsos.app.domain.service.RealSmsSender
import com.smartsos.app.domain.service.SmsSender
import kotlinx.coroutines.launch

data class SosUiState(
    val isSending: Boolean = false,
    val lastKnownLocation: UserLocation? = null,
    val statusMessage: String = "Ready",
    val lastAlertSucceeded: Boolean? = null
)

class HomeViewModel(application: Application) : AndroidViewModel(application) {

    private val locationProvider: RealLocationProvider = RealLocationProvider(application)
    private val alertRepository: RealAlertRepository = RealAlertRepository()
    private val smsSender: RealSmsSender = RealSmsSender(application)

    var uiState by mutableStateOf(SosUiState())
        private set

    fun triggerSos(contacts: List<Contact>) {
        if (uiState.isSending) return

        viewModelScope.launch {
            uiState = uiState.copy(
                isSending = true,
                statusMessage = "Capturing location and sending alert..."
            )

            val location = locationProvider.getCurrentLocation()
                ?: locationProvider.getLastKnownLocation()

            val firebaseResult = alertRepository.sendAlert(location, contacts)
            val finalResult = if (firebaseResult.isSuccess) {
                firebaseResult
            } else {
                smsSender.sendEmergencySms(contacts, buildSmsMessage(location))
            }

            uiState = if (finalResult.isSuccess) {
                uiState.copy(
                    isSending = false,
                    lastKnownLocation = location,
                    statusMessage = "Emergency alert sent successfully.",
                    lastAlertSucceeded = true
                )
            } else {
                uiState.copy(
                    isSending = false,
                    lastKnownLocation = location,
                    statusMessage = finalResult.exceptionOrNull()?.message
                        ?: "Alert failed. Check permissions and retry.",
                    lastAlertSucceeded = false
                )
            }
        }
    }

    private fun buildSmsMessage(location: UserLocation?): String {
        val link = location?.mapsLink() ?: "Location unavailable"
        return "SMART SOS ALERT: I may be in danger. My latest location: $link"
    }
}
