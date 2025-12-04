package com.disah.yetanothercalc.domain

import com.disah.yetanothercalc.domain.model.CalculatorAction
import com.disah.yetanothercalc.domain.model.CalculatorOperation
import com.disah.yetanothercalc.domain.model.CalculatorState

class CalculatorEngine {

    fun processAction(state: CalculatorState, action: CalculatorAction): CalculatorState {
        return when (action) {
            is CalculatorAction.Number -> enterNumber(state, action.number)
            is CalculatorAction.Decimal -> enterDecimal(state)
            is CalculatorAction.Clear -> CalculatorState()
            is CalculatorAction.Delete -> performDeletion(state)
            is CalculatorAction.Operation -> enterOperation(state, action.operation)
            is CalculatorAction.Calculate -> performCalculation(state)
        }
    }

    private fun enterNumber(state: CalculatorState, number: Int): CalculatorState {
        // Если была ошибка, начинаем заново
        if (state.error != null) {
            return CalculatorState(number1 = number.toString())
        }

        if (state.operation == null) {
            // Вводим первое число
            if (state.number1.length >= MAX_NUM_LENGTH) {
                return state
            }
            return state.copy(number1 = state.number1 + number)
        }
        // Вводим второе число
        if (state.number2.length >= MAX_NUM_LENGTH) {
            return state
        }
        return state.copy(number2 = state.number2 + number)
    }

    private fun enterDecimal(state: CalculatorState): CalculatorState {
        // Если была ошибка, начинаем заново
        if (state.error != null) {
            return CalculatorState(number1 = "0.")
        }

        if (state.operation == null) {
            // Добавляем точку к первому числу
            if (state.number1.contains(".") || state.number1.isBlank()) {
                return state
            }
            return state.copy(number1 = state.number1 + ".")
        }
        // Добавляем точку ко второму числу
        if (state.number2.contains(".") || state.number2.isBlank()) {
            return state
        }
        return state.copy(number2 = state.number2 + ".")
    }

    private fun performDeletion(state: CalculatorState): CalculatorState {
        return when {
            state.number2.isNotBlank() -> state.copy(number2 = state.number2.dropLast(1))
            state.operation != null -> state.copy(operation = null)
            state.number1.isNotBlank() -> state.copy(number1 = state.number1.dropLast(1))
            else -> state
        }
    }

    private fun enterOperation(state: CalculatorState, operation: CalculatorOperation): CalculatorState {
        if (state.number1.isBlank()) {
            return state
        }

        // Если уже есть два числа и операция, вычисляем результат перед установкой новой операции
        if (state.number1.isNotBlank() && state.operation != null && state.number2.isNotBlank()) {
            val result = performCalculation(state)
            return result.copy(operation = operation)
        }

        return state.copy(operation = operation)
    }

    private fun performCalculation(state: CalculatorState): CalculatorState {
        val number1 = state.number1.toDoubleOrNull()
        val number2 = state.number2.toDoubleOrNull()

        if (number1 == null || number2 == null || state.operation == null) {
            return state
        }

        // Проверка деления на ноль
        if (state.operation == CalculatorOperation.DIVIDE && number2 == 0.0) {
            return CalculatorState(
                number1 = state.number1,
                number2 = state.number2,
                operation = state.operation,
                error = "Математика.exe сломалась xD"
            )
        }

        val result = when (state.operation) {
            CalculatorOperation.ADD -> number1 + number2
            CalculatorOperation.SUBTRACT -> number1 - number2
            CalculatorOperation.MULTIPLY -> number1 * number2
            CalculatorOperation.DIVIDE -> number1 / number2
        }

        return CalculatorState(
            number1 = formatResult(result),
            number2 = "",
            operation = null
        )
    }

    private fun formatResult(result: Double): String {
        return if (result % 1.0 == 0.0) {
            result.toLong().toString()
        } else {
            result.toString().take(MAX_NUM_LENGTH)
        }
    }

    companion object {
        private const val MAX_NUM_LENGTH = 16
    }
}
