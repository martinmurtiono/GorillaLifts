package com.example.gymrat.ui.calculator

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.gymrat.R
import com.example.gymrat.databinding.FragmentCalculatorButtonsBinding
import com.example.gymrat.ui.calculator.rep.PlateCalculatorFragment
import com.example.gymrat.ui.calculator.rep.RepCalculatorFragment

class CalculatorButtonsFragment : Fragment() {

    private var _binding: FragmentCalculatorButtonsBinding? = null

    // This property is only valid between onCreateView and
    // onDestroyView.
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentCalculatorButtonsBinding.inflate(inflater, container, false)
        val root: View = binding.root

        // navigate to calculators on button clicks
        binding.repBtn.setOnClickListener {
            launchFragment(RepCalculatorFragment(), "Rep Calculator")
        }

        binding.plateButton.setOnClickListener {
            launchFragment(PlateCalculatorFragment(), "Plate Calculator")
        }

        return root
    }

    private fun launchFragment(fragment: Fragment, name: String) {
        val transaction = parentFragmentManager.beginTransaction()
        transaction.replace(R.id.calculator_fragment_container_view, fragment)
        transaction.addToBackStack(name)
        transaction.commit()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}