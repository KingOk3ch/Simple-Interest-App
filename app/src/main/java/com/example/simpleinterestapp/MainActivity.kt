package com.example.simpleinterestapp

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // grab all the views
        val etPrincipal = findViewById<EditText>(R.id.et_principal)
        val etRate = findViewById<EditText>(R.id.et_rate)
        val etTime = findViewById<EditText>(R.id.et_time)
        val btnCalculate = findViewById<Button>(R.id.btn_calculate)
        val tvResult = findViewById<TextView>(R.id.tv_result)

        btnCalculate.setOnClickListener {
            // get text from inputs
            val pStr = etPrincipal.text.toString()
            val rStr = etRate.text.toString()
            val tStr = etTime.text.toString()

            // make sure fields aren't empty
            if (pStr.isNotEmpty() && rStr.isNotEmpty() && tStr.isNotEmpty()) {

                // convert to numbers
                val p = pStr.toDouble()
                val r = rStr.toDouble()
                val t = tStr.toDouble()

                // formula: (P * R * T) / 100
                val interest = (p * r * t) / 100

                // show result formatted to 2 decimals
                tvResult.text = "Result: ${String.format("%.2f", interest)}"
            } else {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show()
            }
        }
    }
}