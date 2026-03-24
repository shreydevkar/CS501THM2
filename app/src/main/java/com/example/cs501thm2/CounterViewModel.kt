package com.example.cs501thm2

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel

class CounterViewModel : ViewModel() {

    // State stored in ViewModel
    var count = mutableStateOf(0)
        private set

    // Business logic
    fun increment() {
        count.value++
    }
}