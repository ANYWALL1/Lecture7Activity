package com.example.lectiontask

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.RadioButton
import com.example.lectiontask.databinding.ActivityScreen4Binding

class Screen4Activity : AppCompatActivity() {
    private lateinit var binding: ActivityScreen4Binding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityScreen4Binding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.radioGroup.setOnCheckedChangeListener { group, checkedId ->
            if (checkedId != -1) {
                val selectedRadioButton = findViewById<RadioButton>(checkedId)
                binding.selectionResult.text = "Ваш выбор: ${selectedRadioButton.text}"
            }
        }
    }
}