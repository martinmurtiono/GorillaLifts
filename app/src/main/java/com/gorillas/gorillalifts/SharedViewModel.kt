package com.gorillas.gorillalifts

import androidx.lifecycle.ViewModel
import java.util.*

class SharedViewModel : ViewModel() {

    // Calendar Stuff
    var calendar: Calendar = Calendar.getInstance()
    var isDateSelected = false
}