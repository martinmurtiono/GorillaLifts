package com.example.gymrat.ui.exerciselogger

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class ExerciseLoggerViewModel : ViewModel() {
    private var _count = 0

    val count: Int
        get() = _count

    fun increaseCount(){
        _count++
    }
    // what is the purpose of this text?

    /*private val _text = MutableLiveData<String>().apply {
        value = ""
    }
    val text: LiveData<String> = _text
    */
}