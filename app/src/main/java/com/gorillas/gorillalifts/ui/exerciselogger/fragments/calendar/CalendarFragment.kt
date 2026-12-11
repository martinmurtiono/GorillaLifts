package com.gorillas.gorillalifts.ui.exerciselogger.fragments.calendar

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.fragment.findNavController
import com.gorillas.gorillalifts.SharedViewModel
import com.gorillas.gorillalifts.R
import com.gorillas.gorillalifts.databinding.FragmentCalendarBinding
import java.util.*

class CalendarFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        val binding = FragmentCalendarBinding.inflate(inflater, container, false)

        val sharedViewModel = ViewModelProvider(requireActivity())[SharedViewModel::class.java]
        val calendarView = binding.calendarView

        // Set the ViewModel calendar when the selected date is changed
        calendarView.setOnDateChangeListener { _, year, month, day ->
            sharedViewModel.calendar.set(Calendar.YEAR, year)
            sharedViewModel.calendar.set(Calendar.MONTH, month)
            sharedViewModel.calendar.set(Calendar.DAY_OF_MONTH, day)
        }

        // If date is selected in ViewModel, match CalendarView to that date
        if (sharedViewModel.isDateSelected) {
            calendarView.date = sharedViewModel.calendar.timeInMillis
        }

        // Handle set date button
        binding.setDate.setOnClickListener {
            sharedViewModel.isDateSelected = true
            findNavController().navigate(R.id.action_calendarFragment_to_navigation_exerciselogger)
        }

        // Handle view all button
        binding.viewAll.setOnClickListener {
            sharedViewModel.isDateSelected = false
            sharedViewModel.calendar = Calendar.getInstance()
            findNavController().navigate(R.id.action_calendarFragment_to_navigation_exerciselogger)
        }
        return binding.root
    }

    override fun onDestroyView() {
        super.onDestroyView()
    }
}