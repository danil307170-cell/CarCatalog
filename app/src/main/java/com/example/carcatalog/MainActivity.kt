package com.example.carcatalog

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.example.carcatalog.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private var _binding: ActivityMainBinding? = null
    private val binding get() = _binding!!

    private val viewModel: MainViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        _binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupRecyclerView()
        setupSearch()
        setupAuthorButton()
    }

    private fun setupRecyclerView() {

        updateList(viewModel.filterBrands(""))

        binding.lvBrands.setOnItemClickListener { _, _, position, _ ->
            val selectedBrand = binding.lvBrands.adapter.getItem(position) as CarBrand
            val intent = Intent(this, ModelActivity::class.java)
            intent.putExtra("BRAND_NAME", selectedBrand.name)
            intent.putExtra("LOGO_RES_NAME", selectedBrand.logoResName)
            startActivity(intent)
        }
    }

    private fun setupSearch() {
        binding.etSearchBrand.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                // Фильтруем через ViewModel
                val filtered = viewModel.filterBrands(s.toString())
                updateList(filtered)
            }
            override fun afterTextChanged(s: Editable?) {}
        })
    }

    private fun updateList(brands: List<CarBrand>) {
        val adapter = BrandAdapter(this, brands)
        binding.lvBrands.adapter = adapter
    }

    private fun setupAuthorButton() {
        binding.btnAuthor.setOnClickListener {
            startActivity(Intent(this, AuthorActivity::class.java))
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        _binding = null
    }
}