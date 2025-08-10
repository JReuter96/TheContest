#!/usr/bin/env kotlin

package com.justin.thecontest
import androidx.lifecycle.ViewModel

class ScoreViewModel : ViewModel() {
    var score: Int = 0
        private set
    fun increment() { score += 1 }
    fun decrement() { score -= 1 }
    fun reset() { score = 0 }
}
