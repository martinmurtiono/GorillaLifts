package com.gorillas.gorillalifts.util

import android.content.Context
import androidx.lifecycle.ViewModelProvider
import com.gorillas.gorillalifts.MainActivity
import com.gorillas.gorillalifts.R
import com.gorillas.gorillalifts.SharedViewModel
import java.lang.Exception
import java.text.ParseException
import java.text.SimpleDateFormat
import java.util.*

class Util {
    private val df = SimpleDateFormat("MM/dd/yyyy", Locale.getDefault())

    // Helper function to convert a calendar to a string
    fun convertToString(calendar: Calendar): String {
        return df.format(calendar.time)
    }

    // Helper function to check if a date is in valid MM/DD/YYYY format.
    fun isValidDate(date: String): Boolean {
        try {
            val cal: Calendar = Calendar.getInstance()
            cal.time = df.parse(date)
            if (cal.get(Calendar.YEAR) !in 1901..9999) {
                throw Exception("Invalid Year")
            }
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

    fun getWeight(weight: String, unit: String): String {
        return if (unit == "lbs") {
            weight.split("/")[0]
        } else {
            weight.split("/")[1]
        }
    }
}