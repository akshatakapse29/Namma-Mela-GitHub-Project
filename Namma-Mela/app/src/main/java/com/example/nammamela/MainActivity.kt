package com.example.nammamela

import android.os.Bundle
import androidx.activity.ComponentActivity
import com.example.nammamela.databinding.ActivityMainBinding

class MainActivity : ComponentActivity() {
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.bookButton.setOnClickListener {
            binding.statusText.text = "Selected seats: " +
                    binding.seatGrid.childCount + " available"
        }
    }
}
