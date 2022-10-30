package com.example.gymrat

import com.example.gymrat.ExerciseModel
import com.example.gymrat.R

object Exercises {

    val exercises: List<ExerciseModel> = listOf(
        ExerciseModel(
            R.drawable.bench_press,
            "Bench Press",
            "https://www.youtube.com/watch?v=XSza8hVTlmM",

        ),
        ExerciseModel(
            R.drawable.overhead_press,
            "Shoulder Press",
            "https://www.youtube.com/watch?v=5yWaNOvgFCM",

        ),
        ExerciseModel(
            R.drawable.deadlift,
            "Deadlift",
            "https://www.youtube.com/watch?v=op9kVnSso6Q",

        )

    )
}