package com.example.gymrat.ui.exerciselogger

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import com.example.gymrat.databinding.FragmentExerciseloggerBinding

class ExerciseLoggerFragment : Fragment() {

    private var _binding: FragmentExerciseloggerBinding? = null

    // This property is only valid between onCreateView and
    // onDestroyView.
    private val binding get() = _binding!!

    private lateinit var bindingS: FragmentExerciseloggerBinding

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        /*val exerciseLoggerViewModel =
            ViewModelProvider(this).get(ExerciseLoggerViewModel::class.java)

        _binding = FragmentExerciseloggerBinding.inflate(inflater, container, false)
        val root: View = binding.root

        val textView: TextView = binding.textHome
        exerciseLoggerViewModel.text.observe(viewLifecycleOwner) {
            textView.text = it
        }
        return root*/
        bindingS = FragmentExerciseloggerBinding.inflate(layoutInflater)
        return bindingS.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        bindingS.addButton.setOnClickListener {
            bindingS.exampleDisplayMessage.text = "PLOT HOLE ! "
        }
    }


    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}