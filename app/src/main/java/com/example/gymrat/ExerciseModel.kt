package com.example.gymrat

import androidx.annotation.DrawableRes

data class ExerciseModel(
    @DrawableRes val imageResourceId: Int,
    val name: String,
    val link: String

)