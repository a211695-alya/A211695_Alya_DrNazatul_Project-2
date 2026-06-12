package com.example.a211695_docnazatulaini_project2.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import com.example.a211695_docnazatulaini_project2.data.RideEntity
import com.example.a211695_docnazatulaini_project2.data.RideUiState
import com.example.a211695_docnazatulaini_project2.repository.RideRepository
import kotlinx.coroutines.launch
import com.example.a211695_docnazatulaini_project2.api.RetrofitInstance
import com.google.firebase.firestore.FirebaseFirestore

class RideViewModel(
    private val repository: RideRepository) : ViewModel() { //viewmodel connect ui dgn repository
    private val firestore = FirebaseFirestore.getInstance()
    var uiState by mutableStateOf(RideUiState()) //store temporary ui data
        private set
    var temperature by mutableStateOf("--")
        private set

    var windSpeed by mutableStateOf("--")
        private set

    //VM get ride history dari repository
    val rideHistory = repository.allRides
        //convert flow to StateFlow (so,compose boleh observe data realtime)
        .stateIn(
            scope = viewModelScope, //guna coroutine scope dlm VM
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    //update trip info
    fun updateRide(from: String, to: String) {

        val distanceKm = (2..15).random().toDouble()

        uiState = uiState.copy(
            from = from,
            to = to,
            distance = distanceKm
        )
    }
    //calculate fare price
    private fun calculateFare(
        distanceKm: Double,
        rideType: String
    ): String {

        val baseFare = when (rideType) {

            "Comfort" -> 8.0
            "6-Seater" -> 12.0
            else -> 5.0
        }
        val ratePerKm = 0.8
        val totalFare = baseFare + (distanceKm * ratePerKm)
        return "RM%.2f".format(totalFare)
    }
    //simpan selected ride type
    fun selectRide(type: String) {

        val newFare = calculateFare(
            uiState.distance,
            type
        )
        uiState = uiState.copy(
            rideType = type,
            fare = newFare
        )
    }
    //simpan payment method
    fun updatePayment(method: String) {
        uiState = uiState.copy(
            payment = method
        )
    }
    //save ride into database
    fun saveRideToHistory() {
        //create ride object
        val ride = RideEntity(
            from = uiState.from,
            to = uiState.to,
            rideType = uiState.rideType,
            fare = uiState.fare,
            payment = uiState.payment
        )
        //run coroutine
        viewModelScope.launch {
            //save into database
            repository.insertRide(ride)
        }
    }
    fun deleteRide(ride: RideEntity) {
        viewModelScope.launch {
            repository.deleteRide(ride)
        }
    }
    fun updateRideHistory(ride: RideEntity) {
        viewModelScope.launch {
            repository.updateRide(ride)
        }
    }
    fun saveRideToCloud() {
        val rideData = hashMapOf(
            "from" to uiState.from,
            "to" to uiState.to,
            "rideType" to uiState.rideType,
            "fare" to uiState.fare,
            "payment" to uiState.payment
        )
        firestore.collection("rides")
            .add(rideData)
    }
    fun loadWeather() {
        viewModelScope.launch {

            try {
                val weather =
                    RetrofitInstance.api.getWeather(
                        latitude = 2.9264,
                        longitude = 101.6964
                    )
                temperature =
                    weather.current_weather.temperature.toString()

                windSpeed =
                    weather.current_weather.windspeed.toString()
            } catch (e: Exception) {

                temperature = "Error"
                windSpeed = "Error"
            }
        }
    }
}