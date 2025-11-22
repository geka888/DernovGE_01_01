package com.dignerdranch.anroid.dernovge_01_01

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        val button = findViewById<Button>(R.id.start_btn)
        button.setOnClickListener {
            startActivity(Intent(this,second_activity::class.java))
        }
    }
}