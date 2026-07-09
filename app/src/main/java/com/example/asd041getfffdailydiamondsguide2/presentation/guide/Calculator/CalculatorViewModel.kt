package com.example.asd041getfffdailydiamondsguide2.presentation.guide.Calculator

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class CalculatorViewModel : ViewModel() {

    // Tỷ giá quy đổi (Bạn có thể điều chỉnh con số này)
    private val DIAMOND_RATE = 138.8885

    private val _result = MutableStateFlow("0.0 $")
    val result: StateFlow<String> = _result.asStateFlow()

    fun calculate(amountStr: String) {
        val amount = amountStr.toDoubleOrNull() ?: 0.0
        val cost = amount * DIAMOND_RATE
        // Định dạng hiển thị 1 chữ số thập phân
        _result.value = String.format("%.1f $", cost)
    }
}