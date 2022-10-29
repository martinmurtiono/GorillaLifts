package com.example.gymrat.data

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.util.*

@Entity(tableName = "workout_table")
data class Workout (
    @PrimaryKey(autoGenerate = true)
    val id: Int,
    val workout: String,
    val numReps: Int,
    val weight: Int,
    )