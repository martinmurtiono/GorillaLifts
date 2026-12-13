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
import com.gorillas.gorillalifts.databinding.FragmentAddWorkoutBinding
import java.util.*

class addWorkoutFragment : Fragment() {
    private lateinit var mWorkoutViewModel: WorkoutViewModel

    private var mediaPlayer: MediaPlayer? = null

    private var _binding: FragmentAddWorkoutBinding? = null
    // Only valid between onCreateView and onDestroyView.
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        _binding = FragmentAddWorkoutBinding.inflate(inflater, container, false)

        mWorkoutViewModel = ViewModelProvider(this).get(WorkoutViewModel::class.java)

        binding.addWorkoutText.setText(currentExercise.curExercise)
        binding.addButton.setOnClickListener {
            insertDataToDatabase()
        }
        return binding.root
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    private fun insertDataToDatabase() {
        val sharedViewModel = ViewModelProvider(requireActivity())[SharedViewModel::class.java]
        val workout = binding.addWorkoutText.text.toString()
        val sets = binding.addSets.text
        val reps = binding.addReps.text
        val weight = binding.addWeight.text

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