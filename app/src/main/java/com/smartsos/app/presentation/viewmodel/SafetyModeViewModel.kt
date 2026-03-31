package com.smartsos.app.presentation.viewmodel

import android.app.Application
import android.content.Intent
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import com.smartsos.app.domain.service.SafetyModeService

class SafetyModeViewModel(application: Application) : AndroidViewModel(application) {
    var isSafetyModeEnabled by mutableStateOf(false)
        private set

    var sensitivityLabel by mutableStateOf("Medium")
        private set

    fun toggleSafetyMode(enabled: Boolean) {
        isSafetyModeEnabled = enabled
        val intent = Intent(getApplication(), SafetyModeService::class.java)
        if (enabled) {
            getApplication<Application>().startForegroundService(intent)
        } else {
            getApplication<Application>().stopService(intent)
        }
    }

    fun updateSensitivity(value: Float) {
        sensitivityLabel = when {
            value < 0.34f -> "Low"
            value < 0.67f -> "Medium"
            else -> "High"
        }
    }
}
