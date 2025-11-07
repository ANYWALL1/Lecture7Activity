package com.example.lectiontask // Убедитесь, что пакет ваш!

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import com.example.lectiontask.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Настраиваем обработчики нажатий для всех кнопок
        setupClickListeners()
    }

    private fun setupClickListeners() {
        binding.btnScreen1.setOnClickListener {
            startActivity(Intent(this, Screen1Activity::class.java))
        }
        binding.btnScreen2.setOnClickListener {
            startActivity(Intent(this, Screen2Activity::class.java))
        }
        binding.btnScreen3.setOnClickListener {
            startActivity(Intent(this, Screen3Activity::class.java))
        }
        binding.btnScreen4.setOnClickListener {
            startActivity(Intent(this, Screen4Activity::class.java))
        }
        binding.btnScreen5.setOnClickListener {
            startActivity(Intent(this, Screen5Activity::class.java))
        }
        binding.btnScreen6.setOnClickListener {
            startActivity(Intent(this, Screen6Activity::class.java))
        }
        binding.btnScreen7.setOnClickListener {
            startActivity(Intent(this, Screen7Activity::class.java))
        }
    }
}