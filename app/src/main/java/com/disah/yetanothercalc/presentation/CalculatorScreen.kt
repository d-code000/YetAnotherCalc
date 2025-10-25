package com.disah.yetanothercalc.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.disah.yetanothercalc.domain.model.CalculatorAction
import com.disah.yetanothercalc.domain.model.CalculatorOperation
import com.disah.yetanothercalc.domain.model.CalculatorState
import com.disah.yetanothercalc.presentation.components.CalculatorButton

@Composable
fun CalculatorScreen(
    state: CalculatorState,
    onAction: (CalculatorAction) -> Unit,
    modifier: Modifier = Modifier
) {
    val configuration = LocalConfiguration.current
    val isLandscape = configuration.screenWidthDp > configuration.screenHeightDp
    val scrollState = rememberScrollState()

    BoxWithConstraints(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .then(
                    if (isLandscape) Modifier.verticalScroll(scrollState)
                    else Modifier
                )
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            // Дисплей калькулятора
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .then(
                        if (isLandscape) {
                            Modifier.height(80.dp)
                        } else {
                            Modifier.weight(1f)
                        }
                    )
                .background(
                    color = MaterialTheme.colorScheme.surfaceVariant,
                    shape = MaterialTheme.shapes.medium
                )
                .padding(horizontal = 16.dp, vertical = 32.dp),
            contentAlignment = Alignment.BottomEnd
        ) {
            Text(
                text = getDisplayText(state),
                fontSize = 48.sp,
                fontWeight = FontWeight.Light,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.End,
                maxLines = 2,
                lineHeight = 56.sp
            )
        }

        // Строка 1: CE, C, ÷
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            CalculatorButton(
                symbol = "CE",
                modifier = Modifier.weight(1f),
                color = MaterialTheme.colorScheme.errorContainer,
                textColor = MaterialTheme.colorScheme.onErrorContainer,
                onClick = { onAction(CalculatorAction.Clear) }
            )
            CalculatorButton(
                symbol = "C",
                modifier = Modifier.weight(1f),
                color = MaterialTheme.colorScheme.errorContainer,
                textColor = MaterialTheme.colorScheme.onErrorContainer,
                onClick = { onAction(CalculatorAction.Delete) }
            )
            CalculatorButton(
                symbol = "÷",
                modifier = Modifier.weight(1f),
                color = MaterialTheme.colorScheme.secondary,
                textColor = MaterialTheme.colorScheme.onSecondary,
                onClick = { onAction(CalculatorAction.Operation(CalculatorOperation.DIVIDE)) }
            )
        }

        // Строка 2: 7, 8, 9, ×
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            CalculatorButton(
                symbol = "7",
                modifier = Modifier.weight(1f),
                onClick = { onAction(CalculatorAction.Number(7)) }
            )
            CalculatorButton(
                symbol = "8",
                modifier = Modifier.weight(1f),
                onClick = { onAction(CalculatorAction.Number(8)) }
            )
            CalculatorButton(
                symbol = "9",
                modifier = Modifier.weight(1f),
                onClick = { onAction(CalculatorAction.Number(9)) }
            )
            CalculatorButton(
                symbol = "×",
                modifier = Modifier.weight(1f),
                color = MaterialTheme.colorScheme.secondary,
                textColor = MaterialTheme.colorScheme.onSecondary,
                onClick = { onAction(CalculatorAction.Operation(CalculatorOperation.MULTIPLY)) }
            )
        }

        // Строка 3: 4, 5, 6, -
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            CalculatorButton(
                symbol = "4",
                modifier = Modifier.weight(1f),
                onClick = { onAction(CalculatorAction.Number(4)) }
            )
            CalculatorButton(
                symbol = "5",
                modifier = Modifier.weight(1f),
                onClick = { onAction(CalculatorAction.Number(5)) }
            )
            CalculatorButton(
                symbol = "6",
                modifier = Modifier.weight(1f),
                onClick = { onAction(CalculatorAction.Number(6)) }
            )
            CalculatorButton(
                symbol = "-",
                modifier = Modifier.weight(1f),
                color = MaterialTheme.colorScheme.secondary,
                textColor = MaterialTheme.colorScheme.onSecondary,
                onClick = { onAction(CalculatorAction.Operation(CalculatorOperation.SUBTRACT)) }
            )
        }

        // Строка 4: 1, 2, 3, +
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            CalculatorButton(
                symbol = "1",
                modifier = Modifier.weight(1f),
                onClick = { onAction(CalculatorAction.Number(1)) }
            )
            CalculatorButton(
                symbol = "2",
                modifier = Modifier.weight(1f),
                onClick = { onAction(CalculatorAction.Number(2)) }
            )
            CalculatorButton(
                symbol = "3",
                modifier = Modifier.weight(1f),
                onClick = { onAction(CalculatorAction.Number(3)) }
            )
            CalculatorButton(
                symbol = "+",
                modifier = Modifier.weight(1f),
                color = MaterialTheme.colorScheme.secondary,
                textColor = MaterialTheme.colorScheme.onSecondary,
                onClick = { onAction(CalculatorAction.Operation(CalculatorOperation.ADD)) }
            )
        }

        // Строка 5: 0, 00, ., =
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            CalculatorButton(
                symbol = "0",
                modifier = Modifier.weight(1f),
                onClick = { onAction(CalculatorAction.Number(0)) }
            )
            CalculatorButton(
                symbol = "00",
                modifier = Modifier.weight(1f),
                onClick = {
                    onAction(CalculatorAction.Number(0))
                    onAction(CalculatorAction.Number(0))
                }
            )
            CalculatorButton(
                symbol = ".",
                modifier = Modifier.weight(1f),
                onClick = { onAction(CalculatorAction.Decimal) }
            )
            CalculatorButton(
                symbol = "=",
                modifier = Modifier.weight(1f),
                color = MaterialTheme.colorScheme.tertiary,
                textColor = MaterialTheme.colorScheme.onTertiary,
                onClick = { onAction(CalculatorAction.Calculate) }
            )
        }
        }
    }
}

private fun getDisplayText(state: CalculatorState): String {
    // Показываем ошибку если она есть
    if (state.error != null) {
        return state.error
    }

    return buildString {
        append(state.number1.ifBlank { "0" })
        state.operation?.let { append(" ${it.symbol} ") }
        if (state.number2.isNotBlank()) {
            append(state.number2)
        }
    }
}
