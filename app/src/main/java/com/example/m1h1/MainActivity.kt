package com.example.m1h1

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val primaryBtn = findViewById<CustomButton>(R.id.primaryBtn)
        val secondaryBtn = findViewById<CustomButton>(R.id.secondaryBtn)
        val dangerBtn = findViewById<CustomButton>(R.id.dangerBtn)
        val successBtn = findViewById<CustomButton>(R.id.successBtn)
        val warningBtn = findViewById<CustomButton>(R.id.warningBtn)

        primaryBtn.setOnClickListener {
            Toast.makeText(this,"Primary Button Clicked",Toast.LENGTH_SHORT).show()
        }

        secondaryBtn.setOnClickListener {
            Toast.makeText(this,"Secondary Button Clicked",Toast.LENGTH_SHORT).show()
        }

        dangerBtn.setOnClickListener {
            Toast.makeText(this,"Danger Button Clicked",Toast.LENGTH_SHORT).show()
        }

        successBtn.setOnClickListener {
            Toast.makeText(this,"Success Button Clicked",Toast.LENGTH_SHORT).show()
        }

        warningBtn.setOnClickListener {
            Toast.makeText(this,"Warning Button Clicked",Toast.LENGTH_SHORT).show()
        }
    }
}