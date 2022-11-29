package com.gorillas.gorillalifts.ui.exerciselogger.fragments.add

import android.media.MediaPlayer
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
import com.gorillas.gorillalifts.SharedViewModel
import com.gorillas.gorillalifts.ui.exerciselogger.model.Workout
import com.gorillas.gorillalifts.ui.exerciselogger.viewmodel.WorkoutViewModel
import com.gorillas.gorillalifts.ui.exercises.currentExercise
import com.gorillas.gorillalifts.util.Util
import kotlinx.android.synthetic.main.fragment_add_workout.*
import kotlinx.android.synthetic.main.fragment_add_workout.view.*
import java.util.*

class addWorkoutFragment : Fragment() {
    private lateinit var mWorkoutViewModel: WorkoutViewModel

    private var mediaPlayer: MediaPlayer? = null

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        val view =  inflater.inflate(R.layout.fragment_add_workout, container, false)

        mWorkoutViewModel = ViewModelProvider(this).get(WorkoutViewModel::class.java)

        view.addWorkoutText.setText(currentExercise.curExercise)
        view.addButton.setOnClickListener {
            insertDataToDatabase()
        }
        return view
    }

    private fun insertDataToDatabase() {
        val sharedViewModel = ViewModelProvider(requireActivity())[SharedViewModel::class.java]
        val workout = addWorkoutText.text.toString()
        val sets = addSets.text
        val reps = addReps.text
        val weight = addWeight.text

        if(inputCheck(workout, sets, reps)){
            // Create Workout Object
            val cal = Calendar.getInstance()
            val workout = Workout(0, workout, Integer.parseInt(weight.toString()), Integer.parseInt(reps.toString()),
                Integer.parseInt(sets.toString()), Util().convertToString(cal), cal.timeInMillis, sharedViewModel.weightUnit)
            // pop sound
            mediaPlayer = MediaPlayer.create(this.context, R.raw.pop_sound)
            mediaPlayer?.start()

            // Add data to database
            mWorkoutViewModel.addWorkout(workout)
            Toast.makeText(requireContext(),  "Successfully added!", Toast.LENGTH_LONG).show()
            findNavController().navigate(R.id.action_addWorkoutFragment_to_navigation_exerciselogger)
        } else {
            Toast.makeText(requireContext(), "Please fill out all fields.", Toast.LENGTH_LONG).show()
        }
    }

    // Checks if inputs are empty
    private fun inputCheck(workout: String, sets: Editable, reps: Editable) : Boolean{
        return !(TextUtils.isEmpty(workout) || sets.isEmpty() || reps.isEmpty())
    }

}