package com.justin.thecontest

import android.util.Log
import androidx.lifecycle.ViewModel

class ScoreViewModel : ViewModel() {
    var score = 0
    private val TAG = "ScoreTracker"  // <-- Tag for Logcat filtering

    fun increment() {
        score++
        Log.d(TAG, "Score incremented to $score")
    }

    fun decrement() {
        score--
        Log.d(TAG, "Score decremented to $score")
    }

    fun reset() {
        score = 0
        Log.d(TAG, "Score reset to 0")
    }
}
