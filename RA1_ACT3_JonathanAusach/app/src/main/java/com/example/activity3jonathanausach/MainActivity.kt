package com.example.activity3jonathanausach

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val ButtonOpen11 = findViewById<Button>(R.id.OpenActivit11)
        val ButtonOpen12 = findViewById<Button>(R.id.OpenActivity12)
        val ButtonOpen13 = findViewById<Button>(R.id.OpenActiivity13)
        val ButtonOpen14 = findViewById<Button>(R.id.OpenActivity14)

        ButtonOpen11.setOnClickListener {
            val OpenAct11 = Intent(this,Act11::class.java)
            startActivity(OpenAct11)
        }
        ButtonOpen12.setOnClickListener {
            val OpenAct12 = Intent(this,Act12::class.java)
            startActivity(OpenAct12)
        }
        ButtonOpen13.setOnClickListener {
            val OpenAct13 = Intent(this,Act13::class.java)
            startActivity(OpenAct13)
        }
        ButtonOpen14.setOnClickListener {
            val OpenAct14 = Intent(this,Act14::class.java)
            startActivity(OpenAct14)
        }
    }
}