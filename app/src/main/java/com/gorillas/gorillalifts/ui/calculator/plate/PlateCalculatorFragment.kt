package com.gorillas.gorillalifts.ui.calculator.plate

import android.content.Context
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
import com.gorillas.gorillalifts.SharedViewModel
import com.gorillas.gorillalifts.databinding.FragmentCalculatorPlateBinding
import com.gorillas.gorillalifts.util.Util

class PlateCalculatorFragment : Fragment() {
    var p55: String = ""
    var p45: String = ""
    var p35: String = ""
    var p25: String = ""
    var p10: String = ""
    var p5: String = ""
    var p2p5: String = ""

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
        val sharedViewModel = ViewModelProvider(requireActivity())[SharedViewModel::class.java]

        // Initialize the plate values
        context?.let { setPlateWeights(sharedViewModel, it) }

        binding.inputBarbellWeight.setText(p45)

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
    private fun calculatePlates(barbell: Int, total: Int): MutableList<String> {
        val plateCalculatorViewModel =
            ViewModelProvider(this)[PlateCalculatorViewModel::class.java]
        val sharedViewModel = ViewModelProvider(requireActivity())[SharedViewModel::class.java]

        val plates = mutableListOf<String>()
        var sideWeight = (total - barbell) / 2

        if (sharedViewModel.has55) {
            repeat(sideWeight / p55.toInt()) {
                plates.add(p55)
            }
            sideWeight %= p55.toInt()
        }
        if (sharedViewModel.has45) {
            repeat(sideWeight / p45.toInt()) {
                plates.add(p45)
            }
            sideWeight %= p45.toInt()
        }
        if (sharedViewModel.has35) {
            repeat(sideWeight / p35.toInt()) {
                plates.add(p35)
            }
            sideWeight %= p35.toInt()
        }
        if (sharedViewModel.has25) {
            repeat(sideWeight / p25.toInt()) {
                plates.add(p25)
            }
            sideWeight %= p25.toInt()
        }
        if (sharedViewModel.has10) {
            repeat(sideWeight / p10.toInt()) {
                plates.add(p10)
            }
            sideWeight %= p10.toInt()
        }
        if (sharedViewModel.has5) {
            repeat((sideWeight.toFloat()/ p5.toFloat()).toInt()) {
                plates.add(p5)
            }
            sideWeight %= p5.toFloat().toInt()
        }
        if (sharedViewModel.has2p5) {
            repeat((sideWeight.toFloat()/ p2p5.toFloat()).toInt()) {
                plates.add(p2p5)
            }
        }
        return plates
    }

    // Creates the image and weight text for a given list of plates.
    private fun createPlateImageViews(plates: MutableList<String>) {
        val plateCalculatorViewModel =
            ViewModelProvider(this)[PlateCalculatorViewModel::class.java]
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
                p55 -> {
                    plateImage.setImageResource(R.drawable.plate_55lb_25kg)
                    plateWeight.text = p55
                }
                p45 -> {
                    plateImage.setImageResource(R.drawable.plate_45lb_20kg)
                    plateWeight.text = p45
                }
                p35 -> {
                    plateImage.setImageResource(R.drawable.plate_35lb_15kg)
                    plateWeight.text = p35
                }
                p25 -> {
                    plateImage.setImageResource(R.drawable.plate_25lb_10kg)
                    plateWeight.text = p25
                }
                p10 -> {
                    plateImage.setImageResource(R.drawable.plate_10lb_5kg)
                    plateWeight.text = p10
                }
                p5 -> {
                    plateImage.setImageResource(R.drawable.plate_5lb_2_5kg)
                    plateWeight.text = p5
                }
                p2p5 -> {
                    plateImage.setImageResource(R.drawable.plate_2_5lb_1kg)
                    plateWeight.text = p2p5
                }
            }
            plateImageLayout.addView(plateImage)
            plateImageLayout.addView(imageSpace)
            plateWeightLayout.addView(plateWeight)
            plateWeightLayout.addView(weightSpace)
        }
    }

    fun setPlateWeights(sharedViewModel: SharedViewModel, context: Context) {
        val weightUnit = sharedViewModel.weightUnit
        p55 = Util().getWeight(context.getString(R.string.plate55), weightUnit)
        p45 = Util().getWeight(context.getString(R.string.plate45), weightUnit)
        p35 = Util().getWeight(context.getString(R.string.plate35), weightUnit)
        p25 = Util().getWeight(context.getString(R.string.plate25), weightUnit)
        p10 = Util().getWeight(context.getString(R.string.plate10), weightUnit)
        p5 = Util().getWeight(context.getString(R.string.plate5), weightUnit)
        p2p5 = Util().getWeight(context.getString(R.string.plate2p5), weightUnit)
    }

    // Clears all the Image/TextViews for the plate calculator
    private fun clearViews() {
        binding.plateImageLayout.removeAllViews()
        binding.plateWeightLayout.removeAllViews()
    }

}
