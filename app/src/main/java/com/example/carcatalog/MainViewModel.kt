package com.example.carcatalog

import androidx.lifecycle.ViewModel

class MainViewModel : ViewModel() {
    // Здесь мы храним текущий отфильтрованный список
    private val originalBrands = CarRepository.brands

    fun filterBrands(query: String): List<CarBrand> {
        if (query.isEmpty()) return originalBrands
        return originalBrands.filter {
            it.name.contains(query, ignoreCase = true) ||
                    it.country.contains(query, ignoreCase = true)
        }
    }
}