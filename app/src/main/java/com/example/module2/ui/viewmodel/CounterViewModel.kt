package com.example.module2.ui.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class CounterViewModel: ViewModel() {
    private var _counter by mutableIntStateOf(0)

    val counter: Int get() = _counter

    fun onCounterIncrease() {
        ++_counter
    }
}
