package com.example.a211695_docnazatulaini_project2

import android.annotation.SuppressLint
import android.content.Context
import com.google.android.gms.location.LocationServices

class LocationHelper(
    private val context: Context
) {
    private val fusedLocationClient =
        LocationServices.getFusedLocationProviderClient(context)

    @SuppressLint("MissingPermission")
    fun getCurrentLocation(
        onLocationResult: (String) -> Unit
    ) {

        fusedLocationClient.lastLocation
            .addOnSuccessListener { location ->
                if (location != null) {
                    val text =
                        "${location.latitude}, ${location.longitude}"
                    onLocationResult(text)
                }
            }
    }
}
