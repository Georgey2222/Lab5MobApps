package com.example.lab_5

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.fragment.app.Fragment
import kotlin.math.sqrt

class TriangleFragment : Fragment(R.layout.fragment_triangle) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val etlen1 = view.findViewById<EditText>(R.id.etlen1)
        val etlen2 = view.findViewById<EditText>(R.id.etlen2)
        val etlen3 = view.findViewById<EditText>(R.id.etlen3)
        val btnCalculate = view.findViewById<Button>(R.id.btnCalculateTriangle)
        val tvResult = view.findViewById<TextView>(R.id.tvResultTriangle)

        btnCalculate.setOnClickListener {
            val len1 = etlen1.text.toString().toDoubleOrNull()
            val len2 = etlen2.text.toString().toDoubleOrNull()
            val len3 = etlen3.text.toString().toDoubleOrNull()
            if (len1 == null || len2 == null || len3 == null || len1<= 0.0 || len2 <= 0.0 || len3<=0.0 || len1+len2<=len3 || len1+len3<=len2 || len2+len3<=len1)
            {
                tvResult.text = "Введіть коректні значення"
            }
            else
            {
                val p=(len1+len2+len3)/2;
                val area = sqrt(p*(p-len1)*(p-len2)*(p-len3))
                tvResult.text = "Площа трикутника: %.2f".format(area)
            }
        }
    }
}