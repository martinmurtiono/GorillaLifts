package com.example.gymrat.data

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class WorkoutViewModel(application: Application): AndroidViewModel(application) {
    val readAllData: LiveData<List<Workout>>
    private val repository: WorkoutRepository
    init{
        val workoutDao = WorkoutDatabase.getDatabase(application).workoutDao()
        repository = WorkoutRepository(workoutDao)
        readAllData = repository.readAllData
    }
    fun addWorkout(workout:Workout){
        viewModelScope.launch (Dispatchers.IO){
            repository.addWorkout(workout)
        }
    }
}