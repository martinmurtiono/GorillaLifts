package com.gorillas.gorillalifts.ui.exercises

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import com.gorillas.gorillalifts.ExerciseAdapter
import com.gorillas.gorillalifts.databinding.FragmentExercisesBinding

class ExercisesFragment : Fragment() {

    private var _binding: FragmentExercisesBinding? = null


    // This property is only valid between onCreateView and
    // onDestroyView.
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        val exercisesViewModel =
            ViewModelProvider(this).get(ExercisesViewModel::class.java)

        _binding = FragmentExercisesBinding.inflate(inflater, container, false)
        val root: View = binding.root
        binding.verticalRecyclerView.adapter = ExerciseAdapter(
            binding.verticalRecyclerView.context
        )
        binding.verticalRecyclerView.setHasFixedSize(true)
        return root



    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}