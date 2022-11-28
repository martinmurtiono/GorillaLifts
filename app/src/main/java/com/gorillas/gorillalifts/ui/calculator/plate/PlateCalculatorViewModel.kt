package com.gorillas.gorillalifts.ui.calculator.plate

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class PlateCalculatorViewModel : ViewModel() {
    var plates: MutableList<String> = mutableListOf()
}