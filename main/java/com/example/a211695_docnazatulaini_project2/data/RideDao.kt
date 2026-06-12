package com.example.a211695_docnazatulaini_project2.data

//handle insert,read,update,delete
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Delete
import androidx.room.Update
import androidx.room.Query

import kotlinx.coroutines.flow.Flow
@Dao
interface RideDao {

    @Insert //insert data into database
    suspend fun insertRide(ride: RideEntity)
    @Delete
    suspend fun deleteRide(ride: RideEntity)
    @Update
    suspend fun updateRide(ride: RideEntity)

    //DAO ambik data dari database
    @Query("SELECT * FROM ride_history ORDER BY id DESC")
    fun getAllRides(): Flow<List<RideEntity>>
}