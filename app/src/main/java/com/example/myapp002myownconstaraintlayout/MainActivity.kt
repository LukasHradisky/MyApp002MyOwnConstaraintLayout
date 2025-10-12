package com.example.myapp002myownconstaraintlayout

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var etAmount: EditText
    private lateinit var tvTipPercent: TextView
    private lateinit var btn10: Button
    private lateinit var btn15: Button
    private lateinit var btn20: Button
    private lateinit var btnCalculate: Button
    private lateinit var tvTipAmount: TextView
    private lateinit var tvTotalAmount: TextView

    private var selectedTipPercent = 10

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Inicializace views
        etAmount = findViewById(R.id.etAmount)
        tvTipPercent = findViewById(R.id.tvTipPercent)
        btn10 = findViewById(R.id.btn10)
        btn15 = findViewById(R.id.btn15)
        btn20 = findViewById(R.id.btn20)
        btnCalculate = findViewById(R.id.btnCalculate)
        tvTipAmount = findViewById(R.id.tvTipAmount)
        tvTotalAmount = findViewById(R.id.tvTotalAmount)

        // Nastavení listenerů pro výběr procenta
        btn10.setOnClickListener {
            selectedTipPercent = 10
            updateTipPercentDisplay()
        }

        btn15.setOnClickListener {
            selectedTipPercent = 15
            updateTipPercentDisplay()
        }

        btn20.setOnClickListener {
            selectedTipPercent = 20
            updateTipPercentDisplay()
        }

        // Listener pro tlačítko vypočítat
        btnCalculate.setOnClickListener {
            calculateTip()
        }
    }

    private fun updateTipPercentDisplay() {
        tvTipPercent.text = "$selectedTipPercent%"
    }

    private fun calculateTip() {
        val amountStr = etAmount.text.toString()

        if (amountStr.isEmpty()) {
            Toast.makeText(this, "Zadejte prosím částku!", Toast.LENGTH_SHORT).show()
            return
        }

        try {
            val amount = amountStr.toDouble()
            val tipAmount = amount * selectedTipPercent / 100
            val totalAmount = amount + tipAmount

            // Zobrazení výsledků
            tvTipAmount.text = String.format("Spropitné: %.2f Kč", tipAmount)
            tvTotalAmount.text = String.format("Celkem: %.2f Kč", totalAmount)

            Toast.makeText(
                this,
                "Spropitné vypočítáno!",
                Toast.LENGTH_SHORT
            ).show()

        } catch (e: NumberFormatException) {
            Toast.makeText(this, "Neplatná částka!", Toast.LENGTH_SHORT).show()
        }
    }
}