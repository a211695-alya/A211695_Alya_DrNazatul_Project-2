package com.example.a211695_docnazatulaini_project2.repository

import com.example.a211695_docnazatulaini_project2.data.RideDao
import com.example.a211695_docnazatulaini_project2.data.RideEntity

class RideRepository(
    private val rideDao: RideDao //repository simpan DAO object utk access database
) {

    //repository pass data yg diambil dari DAO
    val allRides = rideDao.getAllRides() //get all ride history from dao

    suspend fun insertRide(ride: RideEntity) { //insert ride into dao
        rideDao.insertRide(ride) //call DAO insert function
    }
    suspend fun deleteRide(ride: RideEntity) {
        rideDao.deleteRide(ride)
    }
    suspend fun updateRide(ride: RideEntity) {
        rideDao.updateRide(ride)
    }
}