package com.doreen.tastytropics

import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.content.Intent


class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
//        fetch 3 buttons

        val listbutton = findViewById<Button>(R.id.list)
        val detailbutton = findViewById<Button>(R.id.details)
        val recipebutton = findViewById<Button>(R.id.recipe)

        listbutton.setOnClickListener {
            val intent = Intent(applicationContext, FruitListActivity::class.java)
            startActivity(intent)
        }

        detailbutton.setOnClickListener {
            val intent =  Intent(applicationContext, FruitDetailActivity::class.java)
            startActivity(intent)
        }

        recipebutton.setOnClickListener {
            val intent = Intent(applicationContext, RecipeActivity::class.java)
            startActivity(intent)
        }


    }
}