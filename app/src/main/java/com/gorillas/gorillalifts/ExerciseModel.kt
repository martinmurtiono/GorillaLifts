package com.gorillas.gorillalifts

import androidx.annotation.DrawableRes

data class ExerciseModel(
    @DrawableRes val imageResourceId: Int,
    val name: String,
    val link: String

)