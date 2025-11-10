package com.example.currencyconverter

object CurrencyData {

    private val rates = mapOf(
        "VND" to 25450.0,
        "USD" to 1.0,
        "EUR" to 0.92,
        "JPY" to 154.5,
        "GBP" to 0.79,
        "AUD" to 1.5,
        "CAD" to 1.36,
        "CHF" to 0.90,
        "CNY" to 7.23,
        "KRW" to 1330.0,
        "SGD" to 1.3
    )

    val currencyNames: List<String> = rates.keys.sorted()


    fun convert(amount: Double, fromCurrency: String, toCurrency: String): Double {
        val fromRate = rates[fromCurrency] ?: 1.0
        val toRate = rates[toCurrency] ?: 1.0

        val amountInUsd = amount / fromRate

        return amountInUsd * toRate
    }
}