package com.example.icetask3

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.util.Log

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val firstNAME = "Liam"
        val lastName = "Adams"
        val address = "69 athlone street"
        val isMale = true
        val dayofbirth = 14
        val monthofbirth = 8
        val yearofbirth = 2000
        val currentyear = 2026
        val age = currentyear - yearofbirth
        val yearstolives = 100 - age
        val ageinmonths = age * 12
        val ageindays = age * 365
        val remainder = yearstolives % 5


        Log.d("results","remainder: $remainder")
        Log.d("result","yearstolive: $remainder")
        Log.d("result","ageinmonths:$ageinmonths")
        Log.d("results", "ageindays:$ageindays")

        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}