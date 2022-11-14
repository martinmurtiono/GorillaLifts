package com.gorillas.gorillalifts.ui.exerciselogger.fragments.add

import android.os.Bundle
import android.text.Editable
import android.text.TextUtils
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.fragment.findNavController
import com.gorillas.gorillalifts.R
import com.gorillas.gorillalifts.ui.exerciselogger.model.Workout
import com.gorillas.gorillalifts.ui.exerciselogger.viewmodel.WorkoutViewModel
import kotlinx.android.synthetic.main.fragment_add_workout.*
import kotlinx.android.synthetic.main.fragment_add_workout.view.*
import java.util.*

class addWorkoutFragment : Fragment() {

    private lateinit var mWorkoutViewModel: WorkoutViewModel

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        val view =  inflater.inflate(R.layout.fragment_add_workout, container, false)

        mWorkoutViewModel = ViewModelProvider(this).get(WorkoutViewModel::class.java)

        view.addButton.setOnClickListener {
            insertDataToDatabase()
        }
        return view
    }

    private fun insertDataToDatabase() {
        val workout = addWorkout.text.toString()
        val weight = addWeight.text
        val reps = addReps.text
        val time = Calendar.getInstance().getTime()

        if(inputCheck(workout, weight, reps)){
            // Create Workout Object
            val workout = Workout(0, workout, Integer.parseInt(weight.toString()), Integer.parseInt(reps.toString()), time)
            // Add data to database
            mWorkoutViewModel.addWorkout(workout)
            Toast.makeText(requireContext(),  "Successfully added!", Toast.LENGTH_LONG).show()
            findNavController().navigate(R.id.action_addWorkoutFragment_to_navigation_exerciselogger)
        } else {
            Toast.makeText(requireContext(), "Please fill out all fields", Toast.LENGTH_LONG).show()
        }
    }

    // Checks if inputs are empty
    private fun inputCheck(workout: String, weight: Editable, reps: Editable) : Boolean{
        return !(TextUtils.isEmpty(workout) && weight.isEmpty() && reps.isEmpty())
    }

}