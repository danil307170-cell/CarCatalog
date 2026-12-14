package com.example.carcatalog

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class CarRepositoryTest {

    @Test
    fun testBrandsListIsNotEmpty() {
        assertTrue(CarRepository.brands.isNotEmpty())
    }

    @Test
    fun testFindBrandByName() {
        val brand = CarRepository.brands.find { it.name == "BMW" }
        assertEquals("BMW", brand?.name)
        assertEquals("Германия", brand?.country)
    }

    @Test
    fun testViewModelFilter() {
        val viewModel = MainViewModel()
        val result = viewModel.filterBrands("BMW")
        assertEquals(1, result.size)
        assertEquals("BMW", result[0].name)
    }
}