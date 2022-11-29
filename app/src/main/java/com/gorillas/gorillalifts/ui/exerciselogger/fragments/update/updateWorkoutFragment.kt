package com.gorillas.gorillalifts.ui.exerciselogger.fragments.update

import android.app.AlertDialog
import android.media.MediaPlayer
import android.os.Bundle
import android.text.Editable
import android.text.TextUtils
import android.view.*
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import com.gorillas.gorillalifts.R
import com.gorillas.gorillalifts.SharedViewModel
import com.gorillas.gorillalifts.ui.exerciselogger.model.Workout
import com.gorillas.gorillalifts.ui.exerciselogger.viewmodel.WorkoutViewModel
import com.gorillas.gorillalifts.util.Util
import kotlinx.android.synthetic.main.fragment_update_workout.*
import kotlinx.android.synthetic.main.fragment_update_workout.view.*

class updateWorkoutFragment : Fragment() {

    private val args by navArgs<updateWorkoutFragmentArgs>()

    private var mediaPlayer: MediaPlayer? = null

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
        view.updateSets.setText(args.currentWorkout.numSets.toString())
        view.updateDate.setText(args.currentWorkout.date)

        view.updateButton.setOnClickListener{
            updateItem()
        }

        //Add menu
        setHasOptionsMenu(true)
        return view
    }

    private fun updateItem(){
        val workout = updateWorkout.text.toString()
        val sets = Integer.parseInt(updateSets.text.toString())
        val reps = Integer.parseInt(updateReps.text.toString())
        val weight = Integer.parseInt(updateWeight.text.toString())
        if (!Util().isValidDate(updateDate.text.toString())) {
            Toast.makeText(requireContext(), "Please enter a valid date in MM/DD/YYYY format.", Toast.LENGTH_LONG).show()
            return
        }
        val cal = Util().convertToCalendar(updateDate.text.toString())
        if(inputCheck(workout, updateSets.text, updateReps.text, updateWeight.text)){
            // Creates Workout Objects
            val updatedWorkout = Workout(args.currentWorkout.id, workout, weight, reps, sets, Util().convertToString(cal), cal.timeInMillis, args.currentWorkout.unit)
            mediaPlayer = MediaPlayer.create(this.context, R.raw.pop_sound)
            mediaPlayer?.start()
            // Update Current Workout
            mWorkoutViewModel.updateWorkout(updatedWorkout)
            Toast.makeText(requireContext(), "Updated Successfully!", Toast.LENGTH_SHORT).show()
            //Navigate Back
            findNavController().navigate(R.id.action_updateWorkoutFragment_to_navigation_exerciselogger)
        } else {
            Toast.makeText(requireContext(), "Please fill out all fields.", Toast.LENGTH_SHORT).show()
        }
    }
    // Checks if inputs are empty
    private fun inputCheck(workout: String, sets: Editable, reps: Editable, weight: Editable) : Boolean{
        return !(TextUtils.isEmpty(workout) || sets.isEmpty() || reps.isEmpty() || weight.isEmpty())
    }

    override fun onCreateOptionsMenu(menu: Menu, inflater: MenuInflater) {
        inflater.inflate(R.menu.delete_menu, menu)
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        if(item.itemId == R.id.menu_delete) {
            deleteWorkout()
        }
        return super.onOptionsItemSelected(item)
    }
    private fun deleteWorkout() {
        val builder = AlertDialog.Builder(requireContext()
        )
        builder.setPositiveButton("Yes"){ _, _->
            // Pop sound
            mediaPlayer = MediaPlayer.create(this.context, R.raw.pop_sound)
            mediaPlayer?.start()
            mWorkoutViewModel.deleteWorkout(args.currentWorkout)
            Toast.makeText(requireContext(), "Successfully deleted: ${args.currentWorkout.workout}", Toast.LENGTH_SHORT).show()
            findNavController().navigate(R.id.action_updateWorkoutFragment_to_navigation_exerciselogger)
        }
        builder.setNegativeButton("No"){ _, _-> }
        builder.setTitle("Delete ${args.currentWorkout.workout}?")
        builder.setMessage("Are you sure you want to delete ${args.currentWorkout.workout}?")
        builder.create().show()
    }
}

