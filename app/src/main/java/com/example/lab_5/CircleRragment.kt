package com.example.lab_5

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.fragment.app.Fragment
import kotlin.math.PI

class CircleFragment : Fragment(R.layout.fragment_circle) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val etRadius = view.findViewById<EditText>(R.id.etRadius)
        val btnCalculate = view.findViewById<Button>(R.id.btnCalculateCircle)
        val tvResult = view.findViewById<TextView>(R.id.tvResultCircle)

        btnCalculate.setOnClickListener {
            val radius = etRadius.text.toString().toDoubleOrNull()

            if (radius == null || radius <= 0.0) {
                tvResult.text = "Введіть коректний радіус"
            } else {
                val area = PI * radius * radius
                tvResult.text = "Площа кола: %.2f".format(area)
            }
        }
    }
}