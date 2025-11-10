package com.example.currencyconverter

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import androidx.databinding.DataBindingUtil
import com.example.currencyconverter.databinding.ActivityMainBinding
import java.text.DecimalFormat

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    private var isUpdating = false


    private val decimalFormat = DecimalFormat("#,##0.00")

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = DataBindingUtil.setContentView(this, R.layout.activity_main)
        setupSpinners()
        setupTextWatchers()
    }

    private fun setupSpinners() {
        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_item,
            CurrencyData.currencyNames
        )
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)

        binding.spinnerFrom.adapter = adapter
        binding.spinnerTo.adapter = adapter
        binding.spinnerFrom.setSelection(adapter.getPosition("VND"))
        binding.spinnerTo.setSelection(adapter.getPosition("USD"))
        val spinnerListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>?, view: View?, position: Int, id: Long) {
                convertCurrency(isFromChanged = true)
            }
            override fun onNothingSelected(parent: AdapterView<*>?) {}
        }

        binding.spinnerFrom.onItemSelectedListener = spinnerListener
        binding.spinnerTo.onItemSelectedListener = spinnerListener
    }

    private fun setupTextWatchers() {

        binding.etAmountFrom.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                if (binding.etAmountFrom.isFocused) {
                    convertCurrency(isFromChanged = true)
                }
            }
            override fun afterTextChanged(s: Editable?) {}
        })

        binding.etAmountTo.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                if (binding.etAmountTo.isFocused) {
                    convertCurrency(isFromChanged = false)
                }
            }
            override fun afterTextChanged(s: Editable?) {}
        })
    }
    private fun convertCurrency(isFromChanged: Boolean) {
        if (isUpdating) return
        isUpdating = true

        try {
            val fromCurrency = binding.spinnerFrom.selectedItem.toString()
            val toCurrency = binding.spinnerTo.selectedItem.toString()

            if (isFromChanged) {
                val amountText = binding.etAmountFrom.text.toString()
                if (amountText.isBlank()) {
                    binding.etAmountTo.setText("")
                } else {
                    val amount = amountText.toDouble()
                    val result = CurrencyData.convert(amount, fromCurrency, toCurrency)
                    binding.etAmountTo.setText(decimalFormat.format(result))
                }
            } else {

                val amountText = binding.etAmountTo.text.toString()
                if (amountText.isBlank()) {
                    binding.etAmountFrom.setText("")
                } else {
                    val amount = amountText.toDouble()
                    val result = CurrencyData.convert(amount, toCurrency, fromCurrency)
                    binding.etAmountFrom.setText(decimalFormat.format(result))
                }
            }
        } catch (e: NumberFormatException) {
            if (isFromChanged) {
                binding.etAmountTo.setText("")
            } else {
                binding.etAmountFrom.setText("")
            }
        } finally {
            isUpdating = false
        }
    }
}