package com.gorillas.gorillalifts.ui.calculator.rep

import android.os.Bundle
import android.view.Gravity
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TableRow
import android.widget.TextView
import android.widget.Toast
import androidx.core.view.setPadding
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

        //TODO: calculate automatically without pressing a button whenever both fields are filled
        if (repCalculatorViewModel.weight != 0.0 && repCalculatorViewModel.numReps != 0.0) {
            val list = calculate(repCalculatorViewModel.weight, repCalculatorViewModel.numReps)
            populateTable(list)
        }

        // Handle calculate button
        binding.repBtnCalculate.setOnClickListener {
            // Clear rows if already calculated
            if (binding.repTable.childCount > 1) {
                binding.repTable.removeViews(1, binding.repTable.childCount - 1)
            }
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
                // Input Values
                repCalculatorViewModel.weight = weightString.toDouble()
                repCalculatorViewModel.numReps = numRepsString.toDouble()

                if (repCalculatorViewModel.numReps > 30 || repCalculatorViewModel.numReps < 1) {
                    Toast.makeText(
                        context,
                        "Please enter a rep value between 1-30.",
                        Toast.LENGTH_LONG
                    ).show()
                } else {
                    val list = calculate(repCalculatorViewModel.weight, repCalculatorViewModel.numReps)
                    populateTable(list)
                }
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
    private fun calculate(weight: Double, numReps: Double): List<RepItemModel> {
        val arrayOfReps = arrayOf(1, 2, 4, 6, 8, 10, 12 ,16, 20, 24, 30)
        val maxWeight: Double = if (numReps < 10) {
            weight * (36.0 / (37.0 - numReps))
        } else {
            weight * (1 + (numReps / 30))
        }
        val list = mutableListOf<RepItemModel>()
        for(reps in arrayOfReps) {
            val percent: Int = 100 - (arrayOfReps.indexOf(reps) * 5)
            val weightForReps: Double = maxWeight * percent * .01
            list.add(RepItemModel(percent, String.format("%.1f", weightForReps).toDouble(), reps))
        }
        return list
    }

    // Populates the table by making each row of the table
    private fun populateTable(list: List<RepItemModel>) {
        val table = binding.repTable
        table.setColumnStretchable(0, true)

        // I hate this, but there is no easy way to make new table rows...
        for (item in list) {
            val row = TableRow(context)
            val percent = TextView(context)
            val weight = TextView(context)
            val reps = TextView(context)
            percent.text = item.percent.toString() + "%"
            percent.textSize = 16F
            percent.setPadding(10)
            percent.gravity = Gravity.CENTER_HORIZONTAL
            row.addView(percent)
            weight.text = item.weight.toString()
            weight.textSize = 16F
            weight.setPadding(10)
            weight.gravity = Gravity.CENTER_HORIZONTAL
            row.addView(weight)
            reps.text = item.numReps.toString()
            reps.textSize = 16F
            reps.setPadding(10)
            reps.gravity = Gravity.CENTER_HORIZONTAL
            row.addView(reps)
            table.addView(row)
        }
    }
}