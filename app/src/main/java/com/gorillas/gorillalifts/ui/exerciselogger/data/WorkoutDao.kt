package com.gorillas.gorillalifts.ui.exerciselogger.data

import androidx.lifecycle.LiveData
import androidx.room.*
import com.gorillas.gorillalifts.ui.exerciselogger.model.Workout

// Proves methods that the rest of app will use to interact with data in workout table
@Dao
interface WorkoutDao {

    @Query("SELECT * FROM workout_table WHERE date = :date ORDER BY timestamp DESC")
    fun getWorkout(date: String): LiveData<List<Workout>>

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun addWorkout(workout: Workout)

    @Update
    suspend fun updateWorkout(workout: Workout)

    @Delete
    suspend fun deleteWorkout(workout: Workout)

    @Query("DELETE FROM workout_table")
    suspend fun deleteAllWorkouts()

    @Query("SELECT * FROM workout_table ORDER BY id ASC")

    @Query("SELECT * FROM workout_table ORDER BY timestamp DESC")

    fun readAllData(): LiveData<List<Workout>>
}