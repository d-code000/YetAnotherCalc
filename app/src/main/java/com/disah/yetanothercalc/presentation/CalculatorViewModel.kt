package com.disah.yetanothercalc.presentation

import androidx.lifecycle.ViewModel
import com.disah.yetanothercalc.domain.CalculatorEngine
import com.disah.yetanothercalc.domain.model.CalculatorAction
import com.disah.yetanothercalc.domain.model.CalculatorState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class CalculatorViewModel : ViewModel() {

    private val calculatorEngine = CalculatorEngine()

    private val _state = MutableStateFlow(CalculatorState())
    val state: StateFlow<CalculatorState> = _state.asStateFlow()

    fun onAction(action: CalculatorAction) {
        _state.value = calculatorEngine.processAction(_state.value, action)
    }
}
