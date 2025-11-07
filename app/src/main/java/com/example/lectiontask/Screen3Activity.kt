package com.example.lectiontask

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.lectiontask.databinding.ActivityScreen3Binding

class Screen3Activity : AppCompatActivity() {

    private lateinit var binding: ActivityScreen3Binding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityScreen3Binding.inflate(layoutInflater)
        setContentView(binding.root)

        val data = listOf(
            "Первый элемент", "Второй элемент", "Третий элемент",
            "Четвертый элемент", "Пятый элемент", "Шестой", "Седьмой"
        )

        binding.recyclerView.layoutManager = LinearLayoutManager(this)
        binding.recyclerView.adapter = MyTableAdapter(data)
    }
}