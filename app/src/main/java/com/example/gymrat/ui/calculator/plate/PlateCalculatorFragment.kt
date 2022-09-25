package com.example.gymrat.ui.calculator.rep

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentTransaction
import androidx.lifecycle.ViewModelProvider
import com.example.gymrat.R
import com.example.gymrat.databinding.FragmentCalculatorPlateBinding
import com.example.gymrat.ui.calculator.CalculatorViewModel

class PlateCalculatorFragment : Fragment() {

    private var _binding: FragmentCalculatorPlateBinding? = null
    private lateinit var listIntent: Intent

    // This property is only valid between onCreateView and
    // onDestroyView.
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        val calculatorViewModel =
            ViewModelProvider(this).get(CalculatorViewModel::class.java)

        _binding = FragmentCalculatorPlateBinding.inflate(inflater, container, false)
        val root: View = binding.root

//        val textView: TextView = binding.textCalculator
//        calculatorViewModel.text.observe(viewLifecycleOwner) {
//            textView.text = it
//        }
        return root
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}