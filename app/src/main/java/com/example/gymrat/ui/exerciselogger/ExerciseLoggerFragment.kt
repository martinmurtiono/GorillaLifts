package com.example.gymrat.ui.exerciselogger

import android.app.AlertDialog
import android.content.Context
import android.content.DialogInterface
import android.os.Bundle
import android.text.InputType
import android.text.Layout
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.gymrat.R
import com.example.gymrat.data.WorkoutViewModel
import com.example.gymrat.databinding.FragmentExerciseloggerBinding
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.google.android.material.snackbar.Snackbar
import kotlinx.android.synthetic.main.fragment_exerciselogger.view.*

class ExerciseLoggerFragment : Fragment() {

    private lateinit var mWorkoutViewModel: WorkoutViewModel

    private var _binding: FragmentExerciseloggerBinding? = null

    // This property is only valid between onCreateView and
    // onDestroyView.
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        val exerciseLoggerViewModel =
            ViewModelProvider(this).get(ExerciseLoggerViewModel::class.java)

        _binding = FragmentExerciseloggerBinding.inflate(inflater, container, false)
        val root: View = binding.root

        // RecyclerView
        val adapter = ExerciseLoggerAdapter()
        val recyclerView = root.loggerRecycler
        recyclerView.adapter = adapter
        recyclerView.layoutManager = LinearLayoutManager(requireContext())

        //WorkoutViewModel
        mWorkoutViewModel = ViewModelProvider(this).get(WorkoutViewModel::class.java)
        mWorkoutViewModel.readAllData.observe(viewLifecycleOwner, Observer { workout ->
            adapter.setData(workout)
        })


        root.fab.setOnClickListener{
            findNavController().navigate(R.id.action_navigation_exerciselogger_to_addWorkoutFragment)
        }
//        // listener for fab
//        binding.fab.setOnClickListener {
//            showAddDialog()
//            //binding.exampleDisplayMessage.text = "PLOTHOLE"
//        }
        return root
    }

    // also need to add null functionality
//    private fun showAddDialog() {
//        val layout = LinearLayout(context)
//        layout.orientation = LinearLayout.HORIZONTAL
//
//        val builder: androidx.appcompat.app.AlertDialog.Builder = androidx.appcompat.app.AlertDialog.Builder(requireContext())
//
//        builder.setTitle("Add Workout")
//        //builder.setMessage("Enter the number of reps")
//        //builder.setView(R.layout.add_workout_layout)
//        // Workout textbox and input
//        val workoutInput = EditText(context)
//        workoutInput.setHint("Workout Name")
//        workoutInput.inputType = InputType.TYPE_CLASS_TEXT
//
//        layout.addView(workoutInput)
//
//        val repInput = EditText(context)
//        repInput.setHint("Number of Reps")
//        repInput.inputType = InputType.TYPE_CLASS_NUMBER
//
//        layout.addView(repInput)
//
//        layout.setPadding(50, 40, 50, 10)
//
//        builder.setView(layout)
//
//        builder.setPositiveButton("Done", DialogInterface.OnClickListener { dialog, which ->
//            //val text = findViewById(R.id.first_section).text
//            //val stringInTextField = R.id.workout.toString()
//            //binding.firstSection.text = stringInTextField
//            binding.firstSection.text = workoutInput.text.toString()
//            binding.secondSection.text = repInput.text.toString()
//            //dialog.dismiss()
//            //throw IllegalStateException("Activity cannot be null")
//        })
//
//        builder.setNegativeButton("Cancel", DialogInterface.OnClickListener { dialog, which ->
//            dialog.dismiss()
//        })
//
//        val alertDialog: androidx.appcompat.app.AlertDialog = builder.create()
//        alertDialog.show()
//    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}