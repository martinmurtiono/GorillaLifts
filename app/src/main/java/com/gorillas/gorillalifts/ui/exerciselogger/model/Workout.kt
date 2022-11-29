package com.gorillas.gorillalifts.ui.exerciselogger.model

import android.os.Parcelable
import androidx.room.Entity
import androidx.room.PrimaryKey
import kotlinx.android.parcel.Parcelize

@Parcelize
@Entity(tableName = "workout_table")
data class Workout (
    @PrimaryKey(autoGenerate = true)
    val id: Int,
    val workout: String,
    val weight: Int,
    val numReps: Int,
    val numSets: Int,
    val date: String,
    val timestamp: Long,
    val unit: String
): Parcelable