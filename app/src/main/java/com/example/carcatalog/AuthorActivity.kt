package com.example.carcatalog

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.carcatalog.databinding.ActivityAuthorBinding

class AuthorActivity : AppCompatActivity() {

    // Backing property для ViewBinding (требование задания)
    private var _binding: ActivityAuthorBinding? = null
    private val binding get() = _binding!!

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        _binding = ActivityAuthorBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Кнопка «Назад» — возврат на главный экран через finish()
        binding.btnBack.setOnClickListener {
            finish()
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        _binding = null // Обязательно зануляем backing property
    }
}
