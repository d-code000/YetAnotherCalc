package com.disah.yetanothercalc.domain.model

data class CalculatorState(
    val number1: String = "",
    val number2: String = "",
    val operation: CalculatorOperation? = null,
    val error: String? = null
)
