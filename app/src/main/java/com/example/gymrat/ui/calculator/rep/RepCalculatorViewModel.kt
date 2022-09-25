package com.example.gymrat.ui.calculator.rep

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class RepCalculatorViewModel : ViewModel() {

    private var _weight = 0
    private var _numReps = 0

    fun setWeight(weight: Int) {
        _weight = weight
    }

    fun setNumReps(num: Int) {
        _numReps = num
    }

    fun getWeight(): Int {
        return _weight
    }

    fun getNumReps(): Int {
        return _numReps
    }
}