package com.gorillas.gorillalifts.ui.exerciselogger.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.viewModelScope
import com.gorillas.gorillalifts.ui.exerciselogger.data.WorkoutDatabase
import com.gorillas.gorillalifts.ui.exerciselogger.repository.WorkoutRepository
import com.gorillas.gorillalifts.ui.exerciselogger.model.Workout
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
    fun getWorkout(date: String): LiveData<List<Workout>> {
        return repository.getWorkout(date)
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