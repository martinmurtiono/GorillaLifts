package com.gorillas.gorillalifts

import android.os.CountDownTimer
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import java.util.*

class SharedViewModel : ViewModel() {

    // Weight Stuff
    var weightUnit: String = "lbs"
    var has55: Boolean = false
    var has45: Boolean = true
    var has35: Boolean = true
    var has25: Boolean = true
    var has10: Boolean = true
    var has5: Boolean = true
    var has2p5: Boolean = true

    // Calendar Stuff
    var calendar: Calendar = Calendar.getInstance()
    var isDateSelected = false
}