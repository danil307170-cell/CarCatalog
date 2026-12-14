package com.example.carcatalog

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.ImageView
import android.widget.TextView

class BrandAdapter(
    context: Context,
    private val brands: List<CarBrand>
) : ArrayAdapter<CarBrand>(context, 0, brands) {

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        // Используем паттерн ViewHolder для оптимизации
        val view = convertView ?: LayoutInflater.from(context).inflate(R.layout.item_brand, parent, false)

        val brand = brands[position]

        val ivLogo = view.findViewById<ImageView>(R.id.ivBrandLogo)
        val tvName = view.findViewById<TextView>(R.id.tvBrandName)

        tvName.text = "${brand.name} (${brand.country})"

        // Устанавливаем картинку по имени ресурса
        if (brand.logoResName.isNotEmpty()) {
            val resId = context.resources.getIdentifier(brand.logoResName, "drawable", context.packageName)
            if (resId != 0) {
                ivLogo.setImageResource(resId)
            } else {
                // Если картинка не найдена, ставим стандартную иконку
                ivLogo.setImageResource(android.R.drawable.ic_menu_gallery)
            }
        } else {
            ivLogo.setImageResource(android.R.drawable.ic_menu_gallery)
        }

        return view
    }
}