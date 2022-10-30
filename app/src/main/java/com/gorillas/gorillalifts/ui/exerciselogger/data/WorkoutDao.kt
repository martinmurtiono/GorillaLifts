package com.gorillas.gorillalifts.ui.exerciselogger.data

import androidx.lifecycle.LiveData
import androidx.room.*
import com.gorillas.gorillalifts.ui.exerciselogger.model.Workout

@Dao
interface WorkoutDao {
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    fun addWorkout(workout: Workout)

    @Update
    // not have suspend allows this to work
    fun updateWorkout(workout: Workout)

    @Delete
    // not have suspend allows this to work
    fun deleteWorkout(workout: Workout)

    @Query("DELETE FROM workout_table")
    // not have suspend allows this to work AND NEED TO FIND OUT WHY
    fun deleteAllWorkouts()

    @Query("SELECT * FROM workout_table ORDER BY id ASC")
    fun readAllData(): LiveData<List<Workout>>
}