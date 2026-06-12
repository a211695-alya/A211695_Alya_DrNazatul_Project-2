package com.example.a211695_docnazatulaini_project2.api

import retrofit2.http.GET
import retrofit2.http.Query

interface WeatherApiService {

    @GET("v1/forecast")
    suspend fun getWeather(

        @Query("latitude")
        latitude: Double,

        @Query("longitude")
        longitude: Double,

        @Query("current_weather")
        currentWeather: Boolean = true

    ): WeatherResponse
}
