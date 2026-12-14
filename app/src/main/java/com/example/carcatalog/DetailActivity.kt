package com.example.carcatalog

import android.os.Bundle
import android.view.LayoutInflater
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.carcatalog.databinding.ActivityDetailBinding
import com.example.carcatalog.databinding.ItemTrimBinding

class DetailActivity : AppCompatActivity() {

    private var _binding: ActivityDetailBinding? = null
    private val binding get() = _binding!!

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        _binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Получаем переданные данные
        val brandName = intent.getStringExtra("BRAND_NAME") ?: ""
        val modelName = intent.getStringExtra("MODEL_NAME") ?: ""
        val genName = intent.getStringExtra("GEN_NAME") ?: ""
        val logoResName = intent.getStringExtra("LOGO_RES_NAME") ?: ""

        // Устанавливаем логотип марки
        if (logoResName.isNotEmpty()) {
            val resId = resources.getIdentifier(logoResName, "drawable", packageName)
            if (resId != 0) binding.ivBrandLogo.setImageResource(resId)
        }

        // Ищем данные в репозитории
        val brand = CarRepository.brands.find { it.name == brandName }
        val model = brand?.models?.find { it.name == modelName }
        val generation = model?.generations?.find { it.name == genName }

        // Заголовок экрана (BMW 3 серия G20)
        val title = TextView(this).apply {
            text = "$brandName $modelName\n$genName"
            textSize = 20f
            setTextColor(getColor(android.R.color.holo_blue_dark))
            setPadding(0, 0, 0, 24)
            textAlignment = TextView.TEXT_ALIGNMENT_CENTER
        }
        binding.containerTrims.addView(title)

        // Добавляем карточки комплектаций
        generation?.trims?.forEach { trim ->
            // Надуваем макет item_trim с правильным родителем
            val trimBinding = ItemTrimBinding.inflate(
                LayoutInflater.from(this),
                binding.containerTrims,
                false
            )

            // Заполняем данными
            trimBinding.tvBodyType.text = trim.bodyType
            trimBinding.tvTransmission.text = "КПП: ${trim.transmission}"
            trimBinding.tvDrive.text = "Привод: ${trim.drive}"
            trimBinding.tvEngine.text = "${trim.engineType} (${trim.horsepower} л.с.)"

            // Добавляем готовую карточку в контейнер
            binding.containerTrims.addView(trimBinding.root)
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        _binding = null
    }
}