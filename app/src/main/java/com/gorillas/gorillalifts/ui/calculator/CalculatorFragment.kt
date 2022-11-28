package com.gorillas.gorillalifts.ui.calculator

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.gorillas.gorillalifts.R
import com.gorillas.gorillalifts.databinding.FragmentCalculatorBinding

class CalculatorFragment : Fragment() {

    private var _binding: FragmentCalculatorBinding? = null

    // This property is only valid between onCreateView and
    // onDestroyView.
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentCalculatorBinding.inflate(inflater, container, false)
        val root: View = binding.root

        // navigate to calculators on button clicks
        binding.repButton.setOnClickListener {
            findNavController().navigate(R.id.action_navigation_calculator_to_navigation_calculator_rep)
        }
        binding.plateButton.setOnClickListener {
            findNavController().navigate(R.id.action_navigation_calculator_to_navigation_calculator_plate)
        }

        return root
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}