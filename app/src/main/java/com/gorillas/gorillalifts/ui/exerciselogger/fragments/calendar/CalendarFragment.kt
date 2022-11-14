package com.gorillas.gorillalifts.ui.exerciselogger.fragments.calendar

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.gorillas.gorillalifts.R
import kotlinx.android.synthetic.main.fragment_calendar.view.*
import java.text.SimpleDateFormat
import java.util.Calendar
import java.time.LocalDate

object currDate{
    val date: LocalDate = LocalDate.now()
}

class calendarFragment : Fragment() {
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        val view = inflater.inflate(R.layout.fragment_calendar, container, false)
        view.set.setOnClickListener {
            findNavController().navigate(R.id.action_calendarFragment_to_navigation_exerciselogger)
        }

        view.calendarView.setOnDateChangeListener(

        )
        return view
    }


    override fun onDestroyView() {
        super.onDestroyView()
    }

}