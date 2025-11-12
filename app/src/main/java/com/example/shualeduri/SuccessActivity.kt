package com.example.shualeduri


import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import com.example.shualeduri.R

class SuccessActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_success)

        val btnDone = findViewById<Button>(R.id.btnDone)

        btnDone.setOnClickListener {

            finish()
        }
    }
}
