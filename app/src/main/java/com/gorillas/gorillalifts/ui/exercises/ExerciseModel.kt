package com.gorillas.gorillalifts.ui.exercises

import androidx.annotation.DrawableRes

data class ExerciseModel(
    @DrawableRes val imageResourceId: Int,
    val name: String,
    val link: String,
    val group: String,
    val desc: String

)