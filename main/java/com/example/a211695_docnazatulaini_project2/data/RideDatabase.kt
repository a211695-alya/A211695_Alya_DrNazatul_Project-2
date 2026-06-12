package com.example.a211695_docnazatulaini_project2.data

//hold database yg mengandungi table dri entity
import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

///declare room database
@Database(
    entities = [RideEntity::class],
    version = 1
)

abstract class RideDatabase : RoomDatabase() { //create room database class
    abstract fun rideDao(): RideDao //connect database with DAO
    companion object {
        @Volatile
        private var INSTANCE: RideDatabase? = null
        fun getDatabase(context: Context): RideDatabase { //get database object

            return INSTANCE ?: synchronized(this) {
                //build SQLite database
                val instance = Room.databaseBuilder(
                    context.applicationContext, //app context
                    RideDatabase::class.java, //database class
                    "ride_database" //SQLite database name
                ).build() //create database

                INSTANCE = instance //save created database obj
                instance //return database object
            }
        }
    }
}