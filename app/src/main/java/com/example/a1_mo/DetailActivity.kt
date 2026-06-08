package com.example.a1_mo

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.a1_mo.databinding.ActivityDetailBinding

class DetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetailBinding

    companion object {
        const val EXTRA_ITEM = "extra_item"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        @Suppress("DEPRECATION")
        val item = intent.getParcelableExtra<ItemModel>(EXTRA_ITEM)

        if (item != null) {
            setupUI(item)
        }
    }

    private fun setupUI(item: ItemModel) {
        binding.tvDetailName.text = item.name
        binding.tvDetailPrice.text = "Rp ${item.price}"
        binding.tvDetailDescription.text = item.description
    }
}