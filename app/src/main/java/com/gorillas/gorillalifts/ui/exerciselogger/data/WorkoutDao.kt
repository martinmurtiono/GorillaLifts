package com.gorillas.gorillalifts.ui.exerciselogger.data

import androidx.lifecycle.LiveData
import androidx.room.*
import com.gorillas.gorillalifts.ui.exerciselogger.model.Workout

// Proves methods that the rest of app will use to interact with data in workout table
@Dao
interface WorkoutDao {
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun addWorkout(workout: Workout)

    @Update
    suspend fun updateWorkout(workout: Workout)

    @Delete
    suspend fun deleteWorkout(workout: Workout)

    @Query("DELETE FROM workout_table")
    suspend fun deleteAllWorkouts()

    @Query("SELECT * FROM workout_table WHERE weight = '6' ORDER BY id ASC")
    fun readAllData(): LiveData<List<Workout>>
}