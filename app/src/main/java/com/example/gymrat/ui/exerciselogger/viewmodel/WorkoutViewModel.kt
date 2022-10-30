package com.example.gymrat.ui.exerciselogger.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.viewModelScope
import com.example.gymrat.ui.exerciselogger.data.WorkoutDatabase
import com.example.gymrat.ui.exerciselogger.repository.WorkoutRepository
import com.example.gymrat.ui.exerciselogger.model.Workout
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
    fun addWorkout(workout: Workout){
        viewModelScope.launch (Dispatchers.IO){
            repository.addWorkout(workout)
        }
    }

    fun updateWorkout(workout:Workout){
        viewModelScope.launch (Dispatchers.IO){
            repository.updateWorkout(workout)
        }
    }

    fun deleteWorkout(workout: Workout){
        viewModelScope.launch (Dispatchers.IO){
            repository.deleteWorkout(workout)
        }
    }

    fun deleteAllWorkouts(){
        viewModelScope.launch (Dispatchers.IO){
            repository.deleteAllWorkouts()
        }
    }
}