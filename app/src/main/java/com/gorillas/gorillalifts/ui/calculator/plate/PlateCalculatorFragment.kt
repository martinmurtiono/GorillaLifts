package com.gorillas.gorillalifts.ui.calculator.plate

import android.os.Bundle
import android.util.TypedValue
import android.view.Gravity
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.Space
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import com.gorillas.gorillalifts.R
import com.gorillas.gorillalifts.databinding.FragmentCalculatorPlateBinding
import kotlinx.android.synthetic.main.fragment_calculator_plate.*

class PlateCalculatorFragment : Fragment() {

    private var _binding: FragmentCalculatorPlateBinding? = null

    // This property is only valid between onCreateView and
    // onDestroyView.
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentCalculatorPlateBinding.inflate(inflater, container, false)
        val root: View = binding.root

        val plateCalculatorViewModel =
            ViewModelProvider(this)[PlateCalculatorViewModel::class.java]

        binding.inputBarbellWeight.setText("45")

        // If the viewModel is populated, set the views for plates without new calculation
        if (plateCalculatorViewModel.plates.isNotEmpty()) {
            createPlateImageViews(plateCalculatorViewModel.plates)
        }

        // Handle calculate button
        binding.plateBtnCalculate.setOnClickListener {
            // Clear any views if press button again for new calculation
            if (plateCalculatorViewModel.plates.isNotEmpty()) {
                clearViews()
            }

            val barbellWeightString = binding.inputBarbellWeight.text.toString()
            val totalWeightString = binding.inputTotalWeight.text.toString()

            // Input values
            if (barbellWeightString.isEmpty() || totalWeightString.isEmpty()) {
                Toast.makeText(
                    context,
                    "Enter a valid value.",
                    Toast.LENGTH_LONG
                ).show()
            } else {
                val barbellWeight = barbellWeightString.toInt()
                val totalWeight = totalWeightString.toInt()

                if (barbellWeight > 9999 || totalWeight > 9999) {
                    Toast.makeText(
                        context,
                        "Please enter a lower value.",
                        Toast.LENGTH_LONG
                    ).show()
                } else {
                    val plates = calculatePlates(barbellWeight, totalWeight)
                    plateCalculatorViewModel.plates = plates
                    createPlateImageViews(plates)
                }
            }
        }

        return root
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    // Function to calculate the number of plates on one side of a barbell, returns a list of ints representing plate weight
    private fun calculatePlates(barbell: Int, total: Int): MutableList<Int> {
        val plates = mutableListOf<Int>()
        var sideWeight = (total - barbell) / 2
        repeat(sideWeight / 45) {
            plates.add(45)
        }
        sideWeight %= 45
        repeat(sideWeight / 35) {
            plates.add(35)
        }
        sideWeight %= 35
        repeat(sideWeight / 25) {
            plates.add(25)
        }
        sideWeight %= 25
        repeat(sideWeight / 10) {
            plates.add(10)
        }
        sideWeight %= 10
        repeat(sideWeight / 5) {
            plates.add(5)
        }
        sideWeight %= 5
        if (sideWeight > 0)
            plates.add(2)
        plates.sortDescending()
        return plates
    }

    // Creates the image and weight text for a given list of plates.
    private fun createPlateImageViews(plates: MutableList<Int>) {
        val plateImageLayout = binding.plateImageLayout
        val plateWeightLayout = binding.plateWeightLayout

        // For some reason Kotlin doesn't automatically translate pixel to DP so this is required... dumb
        val PLATE_WIDTH = TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, 31.2F, resources.displayMetrics)
        val SPACER_WIDTH = TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, 8F, resources.displayMetrics)

        for (plate in plates) {
            // Plate ImageView Attributes
            val plateImage = ImageView(context)
            plateImage.layoutParams = ViewGroup.LayoutParams(PLATE_WIDTH.toInt(), ViewGroup.LayoutParams.WRAP_CONTENT)

            // Plate TextView(Weight) Attributes
            val plateWeight = TextView(context)
            plateWeight.layoutParams = ViewGroup.LayoutParams(PLATE_WIDTH.toInt(), ViewGroup.LayoutParams.WRAP_CONTENT)
            plateWeight.gravity = Gravity.CENTER
            plateWeight.textSize = 20F

            // Spacer Attributes
            val imageSpace = Space(context)
            imageSpace.layoutParams = ViewGroup.LayoutParams(SPACER_WIDTH.toInt(), ViewGroup.LayoutParams.WRAP_CONTENT)
            val weightSpace = Space(context)
            weightSpace.layoutParams = ViewGroup.LayoutParams(SPACER_WIDTH.toInt(), ViewGroup.LayoutParams.WRAP_CONTENT)

            when (plate) {
                45 -> {
                    plateImage.setImageResource(R.drawable.plate_45lb_20kg)
                    plateWeight.text = "45"
                }
                35 -> {
                    plateImage.setImageResource(R.drawable.plate_35lb_15kg)
                    plateWeight.text = "35"
                }
                25 -> {
                    plateImage.setImageResource(R.drawable.plate_25lb_10kg)
                    plateWeight.text = "25"
                }
                10 -> {
                    plateImage.setImageResource(R.drawable.plate_10lb_5kg)
                    plateWeight.text = "10"
                }
                5 -> {
                    plateImage.setImageResource(R.drawable.plate_5lb_2_5kg)
                    plateWeight.text = "5"
                }
                2 -> {
                    plateImage.setImageResource(R.drawable.plate_2_5lb_1kg)
                    plateWeight.text = "2.5"
                }
            }
            plateImageLayout.addView(plateImage)
            plateImageLayout.addView(imageSpace)
            plateWeightLayout.addView(plateWeight)
            plateWeightLayout.addView(weightSpace)
        }
    }

    // Clears all the Image/TextViews for the plate calculator
    private fun clearViews() {
        binding.plateImageLayout.removeAllViews()
        binding.plateWeightLayout.removeAllViews()
    }

}
