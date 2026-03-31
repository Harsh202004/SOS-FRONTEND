package com.smartsos.app.data.model

data class UserLocation(
    val latitude: Double,
    val longitude: Double,
    val accuracyMeters: Float? = null
) {
    fun mapsLink(): String = "https://maps.google.com/?q=$latitude,$longitude"
}
