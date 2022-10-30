package com.gorillas.gorillalifts.ui.calculator.rep

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import com.gorillas.gorillalifts.databinding.FragmentCalculatorRepBinding

class RepCalculatorFragment : Fragment() {

    private var _binding: FragmentCalculatorRepBinding? = null

    // This property is only valid between onCreateView and
    // onDestroyView.
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentCalculatorRepBinding.inflate(inflater, container, false)
        val root: View = binding.root

        val repCalculatorViewModel =
            ViewModelProvider(this)[RepCalculatorViewModel::class.java]

        if (repCalculatorViewModel.weight != 0 && repCalculatorViewModel.numReps != 0) {
            calculate(repCalculatorViewModel.weight, repCalculatorViewModel.numReps)
        }

        // Handle calculate button
        binding.repBtnCalculate.setOnClickListener {
            val weightString: String = binding.inputWeight.text.toString()
            val numRepsString = binding.inputRepAmount.text.toString()
            // Throw error toast message if the inputs are empty and tried to press
            if (weightString.isEmpty() || numRepsString.isEmpty()) {
                Toast.makeText(
                    context,
                    "Enter a valid value.",
                    Toast.LENGTH_LONG
                ).show()
            } else {
                repCalculatorViewModel.weight = Integer.parseInt(weightString)
                repCalculatorViewModel.numReps = Integer.parseInt(numRepsString)
                calculate(repCalculatorViewModel.weight, repCalculatorViewModel.numReps)
            }
        }
        return root
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    // Calculates the table of percentages, weights, and repetitions based on a given weight
    // and number of reps
    //TODO: calculate automatically without pressing a button whenever both fields are filled
    private fun calculate(weight: Int, numReps: Int) {
        val arrayOfReps = arrayOf(1, 2, 4, 6, 8, 10, 12 ,16, 20, 24, 30)
        val maxWeight: Double = weight * 36.0 / (37.0 - numReps)
        val list = mutableListOf<RepItemModel>()
        for(reps in arrayOfReps) {
            val percent: Int = 100 - (arrayOfReps.indexOf(reps) * 5)
            val weightForReps: Double = maxWeight * percent * .01
            list.add(RepItemModel(percent, String.format("%.1f", weightForReps).toDouble(), reps))
        }
        binding.recyclerViewRep.adapter = RepCalculatorAdapter(
            context, list
        )
    }
}