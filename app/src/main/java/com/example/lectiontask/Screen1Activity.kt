// Убедитесь, что эта строка соответствует вашему проекту
package com.example.lectiontask

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Toast
// 👇👇👇 ВОТ ГЛАВНОЕ ИСПРАВЛЕНИЕ 👇👇👇
import com.example.lectiontask.databinding.ActivityScreen1Binding

class Screen1Activity : AppCompatActivity() {

    private lateinit var binding: ActivityScreen1Binding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityScreen1Binding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.buttonSubmit.setOnClickListener {
            val name = binding.editTextName.text.toString()
            Toast.makeText(this, "Привет, $name!", Toast.LENGTH_SHORT).show()
        }
    }
}