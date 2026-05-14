package com.example.channapatnanammapride

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.channapatnanammapride.adapter.ToyAdapter
import com.example.channapatnanammapride.model.Toy

class ToyCatalogActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_catalog)

        val recycler = findViewById<RecyclerView>(R.id.recyclerView)

        val list = listOf(
            Toy("Wooden Horse", "₹299", "https://i.imgur.com/1.jpg"),
            Toy("Channapatna Doll", "₹499", "https://i.imgur.com/2.jpg"),
            Toy("Puzzle Toy", "₹199", "https://i.imgur.com/3.jpg")
        )

        recycler.layoutManager = LinearLayoutManager(this)
        recycler.adapter = ToyAdapter(list)
    }
}