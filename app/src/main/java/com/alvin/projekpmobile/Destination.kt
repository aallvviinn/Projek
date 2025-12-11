package com.alvin.projekpmobile

// type: "rumahsakit", "puskesmas", "klinik"
data class Destination(
    val name: String,
    val location: String,
    val type: String,
    val rating: Float,
    val imageRes: Int,
    val lat: Double,
    val lng: Double
)
