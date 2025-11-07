package com.example.lectiontask

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import com.example.lectiontask.databinding.ActivityScreen6Binding

class Screen6Activity : AppCompatActivity() {

    private lateinit var binding: ActivityScreen6Binding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityScreen6Binding.inflate(layoutInflater)
        setContentView(binding.root)
    }
}