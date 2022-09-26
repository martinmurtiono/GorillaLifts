package com.example.gymrat.ui.calculator.rep

import android.R
import android.os.Bundle
import android.view.LayoutInflater
import android.view.MenuItem
import android.view.View
import android.view.ViewGroup
import android.widget.EditText
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.fragment.findNavController
import com.example.gymrat.databinding.FragmentCalculatorRepBinding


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

        binding.repBtnCalculate.setOnClickListener {
            val weightString: String = binding.inputWeight.text.toString()
            val numRepsString = binding.inputRepAmount.text.toString()
            if (weightString.isEmpty() || numRepsString.isEmpty()) {
                //TODO: error message or something
            } else {
                val weight = Integer.parseInt(weightString)
                val numReps = Integer.parseInt(numRepsString)

                binding.recyclerViewRep.adapter = RepCalculatorAdapter(
                    context, calculate(weight, numReps)
                )
            }

        }

        return root
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    fun calculate(weight: Int, numReps: Int): List<RepItemModel> {
        val arrayOfReps = arrayOf(1, 2, 4, 6, 8, 10, 12 ,16, 20, 24, 30)
        val maxWeight: Double = weight * 36.0 / (37.0 - numReps)
        val list = mutableListOf<RepItemModel>()
        for(reps in arrayOfReps) {
            val percent: Int = 100 - (arrayOfReps.indexOf(reps) * 5)
            val weightForReps: Double = maxWeight * percent * .01
            list.add(RepItemModel(percent, String.format("%.1f", weightForReps).toDouble(), reps))
        }
        return list
    }
}