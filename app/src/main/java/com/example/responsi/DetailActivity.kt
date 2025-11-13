package com.example.responsi

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import com.example.responsi.databinding.ActivityDetailBinding

class DetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val title = intent.getStringExtra("EXTRA_TITLE")
        val content = intent.getStringExtra("EXTRA_CONTENT")
        val priority = intent.getStringExtra("EXTRA_PRIORITY")

        binding.tvDetailTitle.text = title
        binding.tvDetailContent.text = content
        binding.tvDetailPriority.text = priority

        supportActionBar?.title = "Detail Catatan"
    }
}