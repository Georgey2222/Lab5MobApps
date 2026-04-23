package com.example.lab_5

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.fragment.app.Fragment

class SquareFragment : Fragment(R.layout.fragment_square) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val etSide = view.findViewById<EditText>(R.id.etSide)
        val btnCalculate = view.findViewById<Button>(R.id.btnCalculateSquare)
        val tvResult = view.findViewById<TextView>(R.id.tvResultSquare)

        btnCalculate.setOnClickListener {
            val side = etSide.text.toString().toDoubleOrNull()

            if (side == null || side <= 0.0) {
                tvResult.text = "Введіть коректну сторону"
            } else {
                val area = side * side
                tvResult.text = "Площа квадрата: %.2f".format(area)
            }
        }
    }
}