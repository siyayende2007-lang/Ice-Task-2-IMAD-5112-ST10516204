package com.example.pizzahut

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.example.icetask2imad5112st10516204.R


class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val rgSize = findViewById<RadioGroup>(R.id.rgSize)
        val cbCheese = findViewById<CheckBox>(R.id.cbCheese)
        val cbOlives = findViewById<CheckBox>(R.id.cbOlives)
        val btnCompute = findViewById<Button>(R.id.btnCompute)
        val btnClear = findViewById<Button>(R.id.btnClear)
        val tvTotal = findViewById<TextView>(R.id.tvTotal)

        btnCompute.setOnClickListener {
            val sizePrice = when (rgSize.checkedRadioButtonId) {
                R.id.rbSmall -> 55.99
                R.id.rbMedium -> 89.99
                R.id.rbLarge -> 119.99
                else -> { tvTotal.text = "Please select a size."; return@setOnClickListener }
            }

            var total = sizePrice
            if (cbCheese.isChecked) total += 5.50
            if (cbOlives.isChecked) total += 3.50

            tvTotal.text = "Total: R%.2f".format(total)
        }

        btnClear.setOnClickListener {
            rgSize.clearCheck()
            cbCheese.isChecked = false
            cbOlives.isChecked = false
            tvTotal.text = ""
        }
    }
}