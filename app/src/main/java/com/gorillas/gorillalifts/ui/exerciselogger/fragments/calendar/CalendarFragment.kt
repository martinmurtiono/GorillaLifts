package com.gorillas.gorillalifts.ui.exerciselogger.fragments.calendar

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.CalendarView
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.fragment.findNavController
import com.gorillas.gorillalifts.MainActivity
import com.gorillas.gorillalifts.SharedViewModel
import com.gorillas.gorillalifts.R
import kotlinx.android.synthetic.main.fragment_calendar.view.*
import java.util.*

class CalendarFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        val view = inflater.inflate(R.layout.fragment_calendar, container, false)

        val sharedViewModel = ViewModelProvider(requireActivity())[SharedViewModel::class.java]
        val calendarView = view.findViewById<CalendarView>(R.id.calendarView)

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
        view.set_date.setOnClickListener {
            sharedViewModel.isDateSelected = true
            findNavController().navigate(R.id.action_calendarFragment_to_navigation_exerciselogger)
        }

        // Handle view all button
        view.view_all.setOnClickListener {
            sharedViewModel.isDateSelected = false
            sharedViewModel.calendar = Calendar.getInstance()
            findNavController().navigate(R.id.action_calendarFragment_to_navigation_exerciselogger)
        }
        return view
    }

    override fun onDestroyView() {
        super.onDestroyView()
    }
}