package com.example.currencyconvereter

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import android.widget.TextView
class MainActivity : AppCompatActivity() {

    private lateinit var editTextValue: EditText
    private lateinit var spinnerFrom: Spinner
    private lateinit var spinnerTo: Spinner
    private lateinit var buttonConvert: Button
    private lateinit var textViewResult: TextView

    private val rates: Map<String, Double> = mapOf(
        "USD" to 1.0,
        "BRL" to 0.18,
        "EUR" to 1.10,
        "GBP" to 1.27,
        "JPY" to 0.0067
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        editTextValue = findViewById(R.id.editTextValue)
        spinnerFrom = findViewById(R.id.spinnerFrom)
        spinnerTo = findViewById(R.id.spinnerTo)
        buttonConvert = findViewById(R.id.buttonConvert)
        textViewResult = findViewById(R.id.textViewResult)

        val currencies = resources.getStringArray(R.array.currencies).toList()
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, currencies).also {
            it.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        }
        spinnerFrom.adapter = adapter
        spinnerTo.adapter = adapter

        // Seleções padrão
        spinnerFrom.setSelection(currencies.indexOf("BRL").coerceAtLeast(0))
        spinnerTo.setSelection(currencies.indexOf("USD").coerceAtLeast(0))

        buttonConvert.setOnClickListener { convert() }
    }

    private fun convert() {
        val input = editTextValue.text.toString().replace(",", ".")
        val value = input.toDoubleOrNull()

        if (value == null) {
            textViewResult.text = getString(R.string.resultado_placeholder)
            Toast.makeText(this, "Por favor, insira um valor numérico válido.", Toast.LENGTH_SHORT).show()
            return
        }

        val fromCurrency = spinnerFrom.selectedItem.toString()
        val toCurrency = spinnerTo.selectedItem.toString()

        val fromToUsd = rates[fromCurrency] ?: 1.0
        val toToUsd = rates[toCurrency] ?: 1.0

        // value (fromCurrency) -> USD -> toCurrency
        val valueInUsd = value * fromToUsd
        val converted = if (toToUsd == 0.0) 0.0 else valueInUsd / toToUsd

        textViewResult.text = String.format("%.2f %s", converted, toCurrency)
    }
}
