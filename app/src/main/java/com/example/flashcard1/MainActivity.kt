package com.example.flashcard1

import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.widget.TextView


class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val question= findViewById<TextView>(R.id.question1)
        val reponse=findViewById<TextView>(R.id.reponse1)

        question.setOnClickListener {
            question.visibility = View.INVISIBLE
            reponse.visibility = View.VISIBLE
        }
        reponse.setOnClickListener {
            question.visibility = View.VISIBLE
            reponse.visibility = View.INVISIBLE
        }
    }
}