package com.example.lab_5

import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment

class MainActivity : AppCompatActivity() {

    private lateinit var btnCircle: Button
    private lateinit var btnSquare: Button
    private lateinit var btnTriangle: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        btnCircle = findViewById(R.id.btnCircle)
        btnSquare = findViewById(R.id.btnSquare)
        btnTriangle = findViewById(R.id.btnTriangle)

        if (savedInstanceState == null) {
            replaceFragment(CircleFragment())
        }

        btnCircle.setOnClickListener {
            replaceFragment(CircleFragment())
        }

        btnSquare.setOnClickListener {
            replaceFragment(SquareFragment())
        }

        btnTriangle.setOnClickListener {
            replaceFragment(TriangleFragment())
        }
    }

    private fun replaceFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragmentContainer, fragment)
            .commit()
    }
}