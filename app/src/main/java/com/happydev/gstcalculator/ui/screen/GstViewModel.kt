package com.happydev.gstcalculator.ui.screen

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import java.text.NumberFormat
import java.util.Locale

// 1. Define the UI State
data class GstUiState(
    val amountInput: String = "",
    val rateInput: String = "",
    val totalGst: Double = 0.0,
    val totalAmount: Double = 0.0,
    val isAmountError: Boolean = false,
    val isRateError: Boolean = false
)

// 2. The ViewModel
class GstViewModel : ViewModel() {

    var uiState by mutableStateOf(GstUiState())
        private set

    // Predefined GST Rates for the Chips
    val predefinedRates = listOf(0.25, 3.0, 5.0, 12.0, 18.0, 28.0, 40.0)

    fun onAmountChange(value: String) {
        val isError = value.isNotEmpty() && value.toDoubleOrNull() == null
        uiState = uiState.copy(amountInput = value, isAmountError = isError)
    }

    fun onRateChange(value: String) {
        val isError = value.isNotEmpty() && value.toDoubleOrNull() == null
        uiState = uiState.copy(rateInput = value, isRateError = isError)
    }

    fun calculate(isAddition: Boolean) {
        val amount = uiState.amountInput.toDoubleOrNull() ?: 0.0
        val rate = uiState.rateInput.toDoubleOrNull() ?: 0.0

        val gstValue = amount * (rate / 100)

        // If adding: Base + GST. If removing: Base - GST
        val finalAmount = if (isAddition) amount + gstValue else amount - gstValue

        uiState = uiState.copy(
            totalGst = gstValue,
            totalAmount = finalAmount
        )
    }

    // Helper to format currency (e.g., ₹ 1,200.00)
    fun formatCurrency(value: Double): String {
        return NumberFormat.getCurrencyInstance(Locale("en", "IN")).format(value)
    }
}