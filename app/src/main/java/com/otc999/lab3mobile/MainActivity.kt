package com.otc999.lab3mobile

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        var tipList = mutableListOf<Tip>()
        for (i in 1..30) {
            val title = "item${i}_title"
            val description = "item${i}_description"
            val titleResId = resources.getIdentifier(title, "string", packageName)
            val descriptionResId = resources.getIdentifier(description, "string", packageName)

            val imageName = "pic$i"
            var imageResId = resources.getIdentifier(imageName, "drawable", packageName)
            if (imageResId == 0) {
                imageResId = R.drawable.ic_launcher_foreground
            }

            tipList.add(Tip(i, getString(titleResId), imageResId, getString(descriptionResId)))
        }

        val adapter = TipAdapter(tipList) { tip ->
            val intent = Intent(this, DetailActivity::class.java).apply {
                putExtra("dayNumber", tip.dayNumber)
                putExtra("title", tip.title)
                putExtra("imageRes", tip.image)
                putExtra("description", tip.description)
            }
            startActivity(intent)
        }

        val recyclerView: RecyclerView = findViewById(R.id.rvTips)
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = adapter
    }
}