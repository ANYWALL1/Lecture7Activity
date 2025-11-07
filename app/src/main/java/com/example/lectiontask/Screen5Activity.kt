package com.example.lectiontask

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import com.example.lectiontask.databinding.ActivityScreen5Binding

class Screen5Activity : AppCompatActivity() {

    private lateinit var binding: ActivityScreen5Binding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityScreen5Binding.inflate(layoutInflater)
        setContentView(binding.root)
        }
}