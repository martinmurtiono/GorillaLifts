package com.gorillas.gorillalifts.ui.exerciselogger.fragments.calendar

import android.widget.Toast
import java.lang.Exception
import java.text.SimpleDateFormat
import java.util.*

class CalendarHelper {
    private val df = SimpleDateFormat("MM/dd/yyyy", Locale.getDefault())

    // Helper function to convert a calendar to a string
    fun convertToString(calendar: Calendar): String {
        return df.format(calendar.time)
    }

    // Helper function to check if a date is in valid MM/DD/YYYY format.
    fun isValidDate(date: String): Boolean {
        try {
            df.parse(date) ?: Date()
        } catch (e: Exception) {
            return false
        }
        return true
    }

    // Helper function to convert a string to a calendar
    fun convertToCalendar(date: String): Calendar {
        val cal: Calendar = Calendar.getInstance()
        cal.time = df.parse(date)
        return cal
    }
}