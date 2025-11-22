package com.dignerdranch.anroid.dernovge_01_01

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button

class second_activity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_second)
        val next_button = findViewById<Button>(R.id.next_btn)
        next_button.setOnClickListener {
            startActivity(Intent(this,result_activity::class.java))

        }
    }
}