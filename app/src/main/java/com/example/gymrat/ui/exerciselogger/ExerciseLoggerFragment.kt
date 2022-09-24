package com.example.gymrat.ui.exerciselogger

import android.app.AlertDialog
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import com.example.gymrat.R
import com.example.gymrat.databinding.FragmentExerciseloggerBinding
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.google.android.material.snackbar.Snackbar

class ExerciseLoggerFragment : Fragment() {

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

        // listener for fab
/*        binding.fab.setOnClickListener {
            // dialog box
            val dialogBuilder = AlertDialog.Builder(requireContext())
            dialogBuilder.setTitle("Enter the number of reps")
            // makes sure view is using the correct layout
            val view = layoutInflater.inflate(R.layout.add_alert_layout,null)
            dialogBuilder.setView(view)
            // creates the dialog box
            val alertDialog = dialogBuilder.create()
            alertDialog.show()

            //binding.exampleDisplayMessage.text = "PLOTHOLE"
        }*/
        return root
    }


    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}