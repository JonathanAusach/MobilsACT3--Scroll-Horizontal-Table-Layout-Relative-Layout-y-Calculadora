package com.example.activity3jonathanausach

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class Act13 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.act13res)

        val ReturnButton = findViewById<Button>(R.id.ReturnAct13)
        ReturnButton.setOnClickListener {
            val ReturnMain = Intent(this,MainActivity::class.java)
            startActivity(ReturnMain)
        }
    }
}