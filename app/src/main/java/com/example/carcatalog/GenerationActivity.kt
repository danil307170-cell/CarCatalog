package com.example.carcatalog

import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import androidx.appcompat.app.AppCompatActivity
import com.example.carcatalog.databinding.ActivityGenerationBinding

class GenerationActivity : AppCompatActivity() {

    private var _binding: ActivityGenerationBinding? = null
    private val binding get() = _binding!!

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        _binding = ActivityGenerationBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val brandName = intent.getStringExtra("BRAND_NAME") ?: ""
        val modelName = intent.getStringExtra("MODEL_NAME") ?: ""

        val brand = CarRepository.brands.find { it.name == brandName }
        val model = brand?.models?.find { it.name == modelName }

        binding.tvModelTitle.text = "$brandName $modelName"

        val genNames = model?.generations?.map { it.name } ?: listOf("Нет данных")
        val adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, genNames)
        binding.lvGenerations.adapter = adapter

        // В onCreate:
        val logoResName = intent.getStringExtra("LOGO_RES_NAME") ?: ""
        val ivBrandLogo = binding.ivBrandLogo

        if (logoResName.isNotEmpty()) {
            val resId = resources.getIdentifier(logoResName, "drawable", packageName)
            if (resId != 0) ivBrandLogo.setImageResource(resId)
        }

// ... (ваш код настройки списка поколений)

        binding.lvGenerations.setOnItemClickListener { _, _, position, _ ->
            // ...
            val intent = Intent(this, DetailActivity::class.java)
            // ... (передача строк)
            intent.putExtra("LOGO_RES_NAME", logoResName) // ДОБАВЛЯЕМ ПЕРЕДАЧУ
            startActivity(intent)
        }

        binding.lvGenerations.setOnItemClickListener { _, _, position, _ ->
            val selectedGen = model?.generations?.get(position)
            if (selectedGen != null) {
                // Переход на экран с деталями (можно передать данные через Intent или использовать синглтон)
                val intent = Intent(this, DetailActivity::class.java)
                intent.putExtra("BRAND_NAME", brandName)
                intent.putExtra("MODEL_NAME", modelName)
                intent.putExtra("GEN_NAME", selectedGen.name)
                startActivity(intent)
            }
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        _binding = null
    }
}