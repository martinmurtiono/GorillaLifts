package com.example.gymrat.ui.exercises

import android.graphics.drawable.ClipDrawable.VERTICAL
import android.os.Bundle
import android.text.Layout
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.app.AppCompatActivity
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import com.example.gymrat.ExerciseAdapter
import com.example.gymrat.databinding.FragmentExercisesBinding
import com.example.gymrat.R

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