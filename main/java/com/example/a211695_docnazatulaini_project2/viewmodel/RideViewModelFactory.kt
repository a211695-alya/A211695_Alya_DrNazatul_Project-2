package com.example.a211695_docnazatulaini_project2.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.a211695_docnazatulaini_project2.repository.RideRepository

//create viewmodel object manually
class RideViewModelFactory(
    private val repository: RideRepository) : ViewModelProvider.Factory {
    //override create function
    override fun <T : ViewModel> create(modelClass: Class<T>): T {

        //check requested VM type
        if (modelClass.isAssignableFrom(RideViewModel::class.java)) {

            //create RideViewModel object
            @Suppress("UNCHECKED_CAST")
            return RideViewModel(repository) as T
        }
        //error kalau salah VM type
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}