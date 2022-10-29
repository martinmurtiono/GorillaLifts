package com.example.gymrat.data

import androidx.lifecycle.LiveData

class WorkoutRepository(private val workoutDao: WorkoutDao) {
    val readAllData: LiveData<List<Workout>> = workoutDao.readAllData()
    suspend fun addWorkout(workout: Workout) {
        workoutDao.addWorkout(workout)
    }
}