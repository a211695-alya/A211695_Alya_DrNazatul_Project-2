package com.example.a211695_docnazatulaini_project2.data

//define struktur table

import androidx.room.Entity
import androidx.room.PrimaryKey

//create table nama ride_history
@Entity(tableName = "ride_history")
data class RideEntity(

    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val from: String,
    val to: String,
    val rideType: String,
    val fare: String,
    val payment: String
)
