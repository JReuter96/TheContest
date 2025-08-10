package com.justin.thecontest

import android.content.res.Configuration
import android.media.MediaPlayer
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.viewModels
import com.justin.thecontest.databinding.ActivityMainBinding

class MainActivity : ComponentActivity() {

    private companion object {
        private const val TAG = "ScoreTracker"
    }

    private lateinit var binding: ActivityMainBinding
    private val vm: ScoreViewModel by viewModels()

    private lateinit var clickPlayer: MediaPlayer
    private lateinit var winPlayer: MediaPlayer

    private fun currentOrientation(): String =
        if (resources.configuration.orientation == Configuration.ORIENTATION_LANDSCAPE)
            "Landscape" else "Portrait"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d(TAG, "onCreate, orientation=${currentOrientation()}")

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        clickPlayer = MediaPlayer.create(this, R.raw.click)
        winPlayer = MediaPlayer.create(this, R.raw.win)

        renderScore(vm.score)

        binding.btnScore.setOnClickListener {
            vm.increment()
            clickPlayer.start()
            if (vm.score >= 15) {
                Log.d(TAG, "WIN at ${vm.score}")
                winPlayer.start()
            }
            renderScore(vm.score)
        }

        binding.btnSteal.setOnClickListener {
            vm.decrement()
            clickPlayer.start()
            renderScore(vm.score)
        }

        binding.btnReset.setOnClickListener {
            vm.reset()
            clickPlayer.start()
            renderScore(vm.score)
        }
    }

    private fun renderScore(value: Int) {
        binding.txtScore.text = value.toString()
    }

    override fun onDestroy() {
        super.onDestroy()
        if (::clickPlayer.isInitialized) clickPlayer.release()
        if (::winPlayer.isInitialized) winPlayer.release()
    }
}
