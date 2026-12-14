package com.example.carcatalog

import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import androidx.appcompat.app.AppCompatActivity
import com.example.carcatalog.databinding.ActivityModelBinding

class ModelActivity : AppCompatActivity() {

    private var _binding: ActivityModelBinding? = null
    private val binding get() = _binding!!

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        _binding = ActivityModelBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val brandName = intent.getStringExtra("BRAND_NAME") ?: "BMW"
        val brand = CarRepository.brands.find { it.name == brandName } ?: CarRepository.brands[0]

        binding.tvBrandTitle.text = "Марка: ${brand.name}"

        val modelNames = brand.models.map { it.name }
        val adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, modelNames)
        binding.lvModels.adapter = adapter

        val logoResName = intent.getStringExtra("LOGO_RES_NAME") ?: ""
        val ivBrandLogo = binding.ivBrandLogo // если используете ViewBinding

        if (logoResName.isNotEmpty()) {
            val resId = resources.getIdentifier(logoResName, "drawable", packageName)
            if (resId != 0) ivBrandLogo.setImageResource(resId)
        }

        binding.lvModels.setOnItemClickListener { _, _, position, _ ->
            val selectedModel = brand.models[position]
            val intent = Intent(this, GenerationActivity::class.java)
            intent.putExtra("BRAND_NAME", brand.name)
            intent.putExtra("MODEL_NAME", selectedModel.name)
            // ДОБАВЛЯЕМ ПЕРЕДАЧУ ЛОГОТИПА:
            intent.putExtra("LOGO_RES_NAME", logoResName)
            startActivity(intent)
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        _binding = null
    }
}