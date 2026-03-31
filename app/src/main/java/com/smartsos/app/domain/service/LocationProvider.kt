package com.smartsos.app.domain.service

import com.smartsos.app.data.model.UserLocation

interface LocationProvider {
    suspend fun getCurrentLocation(): UserLocation?
    suspend fun getLastKnownLocation(): UserLocation?
}
