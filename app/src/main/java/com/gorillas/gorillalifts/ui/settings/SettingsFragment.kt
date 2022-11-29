package com.gorillas.gorillalifts.ui.settings

import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.CheckBox
import android.widget.RadioButton
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import com.gorillas.gorillalifts.R
import com.gorillas.gorillalifts.SharedViewModel
import com.gorillas.gorillalifts.databinding.FragmentSettingsBinding
import com.gorillas.gorillalifts.ui.calculator.plate.PlateCalculatorFragment
import com.gorillas.gorillalifts.util.Util


class SettingsFragment: Fragment() {
    private var _binding: FragmentSettingsBinding? = null

    // This property is only valid between onCreateView and
    // onDestroyView.
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentSettingsBinding.inflate(inflater, container, false)
        val root: View = binding.root

        val sharedViewModel = ViewModelProvider(requireActivity())[SharedViewModel::class.java]

        // Set weight measurement views to match the settings
        if (sharedViewModel.weightUnit == getString(R.string.lbs)) {
            binding.RBlbs.isChecked = true
            binding.RBkg.isChecked = false
        } else {
            binding.RBlbs.isChecked = false
            binding.RBkg.isChecked = true
        }

        // Set weight plate views to match the settings
        setWeightPlates(sharedViewModel)

        // Set listeners for the settings
        setListeners()

        return root
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    // Function to set the text of the plates to match the settings.
    private fun setWeightPlates(sharedViewModel: SharedViewModel) {
        binding.CB55.isChecked = sharedViewModel.has55
        binding.CB55.text = "${Util().getWeight(getString(R.string.plate55), sharedViewModel.weightUnit)} ${sharedViewModel.weightUnit}"
        binding.CB45.isChecked = sharedViewModel.has45
        binding.CB45.text = "${Util().getWeight(getString(R.string.plate45), sharedViewModel.weightUnit)} ${sharedViewModel.weightUnit}"
        binding.CB35.isChecked = sharedViewModel.has35
        binding.CB35.text = "${Util().getWeight(getString(R.string.plate35), sharedViewModel.weightUnit)} ${sharedViewModel.weightUnit}"
        binding.CB25.isChecked = sharedViewModel.has25
        binding.CB25.text = "${Util().getWeight(getString(R.string.plate25), sharedViewModel.weightUnit)} ${sharedViewModel.weightUnit}"
        binding.CB10.isChecked = sharedViewModel.has10
        binding.CB10.text = "${Util().getWeight(getString(R.string.plate10), sharedViewModel.weightUnit)} ${sharedViewModel.weightUnit}"
        binding.CB5.isChecked = sharedViewModel.has5
        binding.CB5.text = "${Util().getWeight(getString(R.string.plate5), sharedViewModel.weightUnit)} ${sharedViewModel.weightUnit}"
        binding.CB2p5.isChecked = sharedViewModel.has2p5
        binding.CB2p5.text = "${Util().getWeight(getString(R.string.plate2p5), sharedViewModel.weightUnit)} ${sharedViewModel.weightUnit}"
    }

    // Function to set listeners for the setting options.
    private fun setListeners() {
        binding.RBlbs.setOnClickListener { v ->
            radioButtonClickedWeight(v)
        }
        binding.RBkg.setOnClickListener { v ->
            radioButtonClickedWeight(v)
        }
        binding.CB55.setOnClickListener { v ->
            checkBoxClickedPlates(v)
        }
        binding.CB45.setOnClickListener { v ->
            checkBoxClickedPlates(v)
        }
        binding.CB35.setOnClickListener { v ->
            checkBoxClickedPlates(v)
        }
        binding.CB25.setOnClickListener { v ->
            checkBoxClickedPlates(v)
        }
        binding.CB10.setOnClickListener { v ->
            checkBoxClickedPlates(v)
        }
        binding.CB5.setOnClickListener { v ->
            checkBoxClickedPlates(v)
        }
        binding.CB2p5.setOnClickListener { v ->
            checkBoxClickedPlates(v)
        }
    }

    // Handle Weight Plates setting.
    private fun checkBoxClickedPlates(view: View) {
        val sharedViewModel = ViewModelProvider(requireActivity())[SharedViewModel::class.java]
        val sharedPref = activity?.getPreferences(Context.MODE_PRIVATE) ?: return
        val editor = sharedPref.edit()
        val cb = view as CheckBox
        when (cb.id) {
            R.id.CB55 -> {
                sharedViewModel.has55 = cb.isChecked
                editor.putBoolean("has55", sharedViewModel.has55)
            }
            R.id.CB45 -> {
                sharedViewModel.has45 = cb.isChecked
                editor.putBoolean("has45", sharedViewModel.has45)
            }
            R.id.CB35 -> {
                sharedViewModel.has35 = cb.isChecked
                editor.putBoolean("has35", sharedViewModel.has35)
            }
            R.id.CB25 -> {
                sharedViewModel.has25 = cb.isChecked
                editor.putBoolean("has25", sharedViewModel.has25)
            }
            R.id.CB10 -> {
                sharedViewModel.has10 = cb.isChecked
                editor.putBoolean("has10", sharedViewModel.has10)
            }
            R.id.CB5 -> {
                sharedViewModel.has5 = cb.isChecked
                editor.putBoolean("has5", sharedViewModel.has5)
            }
            R.id.CB2p5 -> {
                sharedViewModel.has2p5 = cb.isChecked
                editor.putBoolean("has2p5", sharedViewModel.has2p5)
            }
        }
        editor.apply()
    }

    // Handle Weight Measurement setting.
    private fun radioButtonClickedWeight(view: View) {
        val sharedViewModel = ViewModelProvider(requireActivity())[SharedViewModel::class.java]
        val sharedPref = activity?.getPreferences(Context.MODE_PRIVATE) ?: return
        val editor = sharedPref.edit()
        val rb = view as RadioButton
        when (rb.id) {
            R.id.RBlbs -> sharedViewModel.weightUnit = getString(R.string.lbs)
            R.id.RBkg -> sharedViewModel.weightUnit = getString(R.string.kg)
        }
        editor.putString("weightUnit", sharedViewModel.weightUnit)
        editor.apply()
        setWeightPlates(sharedViewModel)
        context?.let { PlateCalculatorFragment().setPlateWeights(sharedViewModel, it) }
    }
}
