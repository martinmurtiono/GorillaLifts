package com.example.gymrat.ui.exerciselogger.data

import androidx.lifecycle.LiveData
import androidx.room.*
import com.example.gymrat.ui.exerciselogger.model.Workout

@Dao
interface WorkoutDao {
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    fun addWorkout(workout: Workout)

    @Update
    // not have suspend allows this to work
    fun updateWorkout(workout: Workout)

    @Query("SELECT * FROM workout_table ORDER BY id ASC")
    fun readAllData(): LiveData<List<Workout>>
}