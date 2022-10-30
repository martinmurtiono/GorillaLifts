package com.example.gymrat.ui.exerciselogger.fragments.update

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
import androidx.navigation.fragment.navArgs
import com.example.gymrat.R
import com.example.gymrat.ui.exerciselogger.model.Workout
import com.example.gymrat.ui.exerciselogger.viewmodel.WorkoutViewModel
import kotlinx.android.synthetic.main.fragment_update_workout.*
import kotlinx.android.synthetic.main.fragment_update_workout.view.*

class updateWorkoutFragment : Fragment() {

    private val args by navArgs<updateWorkoutFragmentArgs>()

    private lateinit var mWorkoutViewModel: WorkoutViewModel

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        val view = inflater.inflate(R.layout.fragment_update_workout, container, false)

        mWorkoutViewModel = ViewModelProvider(this).get(WorkoutViewModel::class.java)

        view.updateWorkout.setText(args.currentWorkout.workout)
        view.updateWeight.setText(args.currentWorkout.weight.toString())
        view.updateReps.setText(args.currentWorkout.numReps.toString())

        view.updateButton.setOnClickListener{
            updateItem()
        }
        return view
    }

    private fun updateItem(){
        val workout = updateWorkout.text.toString()
        val weight = Integer.parseInt(updateWeight.text.toString())
        val reps = Integer.parseInt(updateReps.text.toString())

        if(inputCheck(workout, updateWeight.text, updateReps.text)){
            // Creates Workout Objects
            val updatedWorkout = Workout(args.currentWorkout.id, workout, weight, reps)
            // Update Current Workout
            mWorkoutViewModel.updateWorkout(updatedWorkout)
            Toast.makeText(requireContext(), "Updated Successfully", Toast.LENGTH_SHORT).show()
            //Navigate Back
            findNavController().navigate(R.id.action_updateWorkoutFragment_to_navigation_exerciselogger)
        } else {
            Toast.makeText(requireContext(), "Please fill out all fields", Toast.LENGTH_SHORT).show()
        }
    }
    // Checks if inputs are empty
    private fun inputCheck(workout: String, weight: Editable, reps: Editable) : Boolean{
        return !(TextUtils.isEmpty(workout) && weight.isEmpty() && reps.isEmpty())
    }
}

