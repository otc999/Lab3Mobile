package com.otc999.lab3mobile

import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class DetailActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        val dayNumber = intent.getIntExtra("dayNumber", 0)
        val title = intent.getStringExtra("title") ?: ""
        val imageRes = intent.getIntExtra("imageRes", 0)
        val description = intent.getStringExtra("description") ?: ""

        val tvDay = findViewById<TextView>(R.id.tvDetailDay)
        val tvTitle = findViewById<TextView>(R.id.tvDetailTitle)
        val ivImage = findViewById<ImageView>(R.id.ivDetailImage)
        val tvDescription = findViewById<TextView>(R.id.tvDetailDescription)

        tvDay.text = "${getString(R.string.day)} $dayNumber"
        tvTitle.text = title
        if (imageRes != 0) {
            ivImage.setImageResource(imageRes)
        } else {
            ivImage.setImageResource(R.drawable.ic_launcher_foreground)
        }
        tvDescription.text = description
    }
}