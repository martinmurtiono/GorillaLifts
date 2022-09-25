package com.example.gymrat.ui.calculator

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentTransaction
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.findNavController
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.fragment.findNavController
import com.example.gymrat.R
import com.example.gymrat.databinding.FragmentCalculatorBinding
import com.example.gymrat.ui.calculator.rep.PlateCalculatorFragment
import com.example.gymrat.ui.calculator.rep.RepCalculatorFragment
import kotlinx.coroutines.NonCancellable.start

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
        binding.repBtn.setOnClickListener {
            findNavController().navigate(R.id.action_navigation_calculator_to_navigation_calculator_rep)
        }

        binding.plateButton.setOnClickListener {
            // TODO: Finish the plate calculator u dumdum
            //findNavController().navigate(R.id.action_navigation_calculator_to_navigation_calculator_plate)
        }

        return root
    }

    private fun launchFragment(fragment: Fragment) {
        val transaction = parentFragmentManager.beginTransaction()
        transaction.replace(R.id.navigation_calculator, fragment)
        transaction.commit()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}