package com.gorillas.gorillalifts.ui.exerciselogger.repository

import androidx.lifecycle.LiveData
import com.gorillas.gorillalifts.ui.exerciselogger.data.WorkoutDao
import com.gorillas.gorillalifts.ui.exerciselogger.model.Workout

// Abstracts access to multiple data sources
class WorkoutRepository(private val workoutDao: WorkoutDao) {
    val readAllData: LiveData<List<Workout>> = workoutDao.readAllData()
    suspend fun addWorkout(workout: Workout) {
        workoutDao.addWorkout(workout)
    }

    suspend fun updateWorkout(workout: Workout){
        workoutDao.updateWorkout(workout)
    }

    suspend fun deleteWorkout(workout: Workout){
        workoutDao.deleteWorkout(workout)
    }

    suspend fun deleteAllWorkouts(){
        workoutDao.deleteAllWorkouts()
    }
}
