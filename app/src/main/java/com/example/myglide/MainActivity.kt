package com.example.myglide

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : ComponentActivity() {


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_main)

        val recyclerView = findViewById<RecyclerView>(R.id.recyclerView)

        recyclerView.layoutManager = LinearLayoutManager(this)

        recyclerView.adapter = ImageAdapter(urlList)
    }


    private val urlList = loadUrls(8)

    private fun loadUrls(count: Int): List<String> {
        return List(count) { "https://picsum.photos/768/768?random=$it" }
    }
}

