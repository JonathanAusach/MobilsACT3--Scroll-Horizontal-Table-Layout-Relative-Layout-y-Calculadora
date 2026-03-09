package com.example.activity3jonathanausach

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.HorizontalScrollView
import android.widget.ToggleButton
import androidx.appcompat.app.AppCompatActivity

class Act11 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.act11res)

        val MyScroll = findViewById<HorizontalScrollView>(R.id.ScrollHorzAct11)
        val MyToggle = findViewById<ToggleButton>(R.id.toggleButtonAct11)
        MyScroll.isHorizontalScrollBarEnabled = false;

        MyToggle.setOnCheckedChangeListener { _, isCheked ->
            MyScroll.isHorizontalScrollBarEnabled = isCheked
            MyScroll.invalidate()
        }

        val ReturnButton = findViewById<Button>(R.id.ReturnAct11)
        ReturnButton.setOnClickListener {
            val ReturnMain = Intent(this,MainActivity::class.java)
            startActivity(ReturnMain)
        }
    }
}