package com.disah.yetanothercalc.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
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

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(if (isLandscape) 8.dp else 16.dp),
        verticalArrangement = Arrangement.spacedBy(if (isLandscape) 4.dp else 8.dp)
    ) {
        // Дисплей калькулятора
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .then(
                    if (isLandscape) {
                        Modifier.height(60.dp)
                    } else {
                        Modifier.weight(1f)
                    }
                )
                .background(
                    color = MaterialTheme.colorScheme.surfaceVariant,
                    shape = MaterialTheme.shapes.medium
                )
                .padding(
                    horizontal = if (isLandscape) 8.dp else 16.dp,
                    vertical = if (isLandscape) 8.dp else 32.dp
                ),
            contentAlignment = Alignment.BottomEnd
        ) {
            Text(
                text = getDisplayText(state),
                fontSize = if (isLandscape) 32.sp else 48.sp,
                fontWeight = FontWeight.Light,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.End,
                maxLines = 2,
                lineHeight = if (isLandscape) 40.sp else 56.sp
            )
        }

        // Строка 1: Spacer, CE, C, ÷
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(if (isLandscape) 4.dp else 8.dp)
        ) {
            Spacer(modifier = Modifier.weight(1f))
            CalculatorButton(
                symbol = "CE",
                modifier = Modifier.weight(1f),
                color = MaterialTheme.colorScheme.errorContainer,
                textColor = MaterialTheme.colorScheme.onErrorContainer,
                onClick = { onAction(CalculatorAction.Clear) },
                isLandscape = isLandscape
            )
            CalculatorButton(
                symbol = "C",
                modifier = Modifier.weight(1f),
                color = MaterialTheme.colorScheme.errorContainer,
                textColor = MaterialTheme.colorScheme.onErrorContainer,
                onClick = { onAction(CalculatorAction.Delete) },
                isLandscape = isLandscape
            )
            CalculatorButton(
                symbol = "÷",
                modifier = Modifier.weight(1f),
                color = MaterialTheme.colorScheme.secondary,
                textColor = MaterialTheme.colorScheme.onSecondary,
                onClick = { onAction(CalculatorAction.Operation(CalculatorOperation.DIVIDE)) },
                isLandscape = isLandscape
            )
        }

        // Строка 2: 7, 8, 9, ×
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(if (isLandscape) 4.dp else 8.dp)
        ) {
            CalculatorButton(
                symbol = "7",
                modifier = Modifier.weight(1f),
                onClick = { onAction(CalculatorAction.Number(7)) },
                isLandscape = isLandscape
            )
            CalculatorButton(
                symbol = "8",
                modifier = Modifier.weight(1f),
                onClick = { onAction(CalculatorAction.Number(8)) },
                isLandscape = isLandscape
            )
            CalculatorButton(
                symbol = "9",
                modifier = Modifier.weight(1f),
                onClick = { onAction(CalculatorAction.Number(9)) },
                isLandscape = isLandscape
            )
            CalculatorButton(
                symbol = "×",
                modifier = Modifier.weight(1f),
                color = MaterialTheme.colorScheme.secondary,
                textColor = MaterialTheme.colorScheme.onSecondary,
                onClick = { onAction(CalculatorAction.Operation(CalculatorOperation.MULTIPLY)) },
                isLandscape = isLandscape
            )
        }

        // Строка 3: 4, 5, 6, -
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(if (isLandscape) 4.dp else 8.dp)
        ) {
            CalculatorButton(
                symbol = "4",
                modifier = Modifier.weight(1f),
                onClick = { onAction(CalculatorAction.Number(4)) },
                isLandscape = isLandscape
            )
            CalculatorButton(
                symbol = "5",
                modifier = Modifier.weight(1f),
                onClick = { onAction(CalculatorAction.Number(5)) },
                isLandscape = isLandscape
            )
            CalculatorButton(
                symbol = "6",
                modifier = Modifier.weight(1f),
                onClick = { onAction(CalculatorAction.Number(6)) },
                isLandscape = isLandscape
            )
            CalculatorButton(
                symbol = "-",
                modifier = Modifier.weight(1f),
                color = MaterialTheme.colorScheme.secondary,
                textColor = MaterialTheme.colorScheme.onSecondary,
                onClick = { onAction(CalculatorAction.Operation(CalculatorOperation.SUBTRACT)) },
                isLandscape = isLandscape
            )
        }

        // Строка 4: 1, 2, 3, +
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(if (isLandscape) 4.dp else 8.dp)
        ) {
            CalculatorButton(
                symbol = "1",
                modifier = Modifier.weight(1f),
                onClick = { onAction(CalculatorAction.Number(1)) },
                isLandscape = isLandscape
            )
            CalculatorButton(
                symbol = "2",
                modifier = Modifier.weight(1f),
                onClick = { onAction(CalculatorAction.Number(2)) },
                isLandscape = isLandscape
            )
            CalculatorButton(
                symbol = "3",
                modifier = Modifier.weight(1f),
                onClick = { onAction(CalculatorAction.Number(3)) },
                isLandscape = isLandscape
            )
            CalculatorButton(
                symbol = "+",
                modifier = Modifier.weight(1f),
                color = MaterialTheme.colorScheme.secondary,
                textColor = MaterialTheme.colorScheme.onSecondary,
                onClick = { onAction(CalculatorAction.Operation(CalculatorOperation.ADD)) },
                isLandscape = isLandscape
            )
        }

        // Строка 5: 0, 00, ., =
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(if (isLandscape) 4.dp else 8.dp)
        ) {
            CalculatorButton(
                symbol = "0",
                modifier = Modifier.weight(1f),
                onClick = { onAction(CalculatorAction.Number(0)) },
                isLandscape = isLandscape
            )
            CalculatorButton(
                symbol = "00",
                modifier = Modifier.weight(1f),
                onClick = {
                    onAction(CalculatorAction.Number(0))
                    onAction(CalculatorAction.Number(0))
                },
                isLandscape = isLandscape
            )
            CalculatorButton(
                symbol = ".",
                modifier = Modifier.weight(1f),
                onClick = { onAction(CalculatorAction.Decimal) },
                isLandscape = isLandscape
            )
            CalculatorButton(
                symbol = "=",
                modifier = Modifier.weight(1f),
                color = MaterialTheme.colorScheme.tertiary,
                textColor = MaterialTheme.colorScheme.onTertiary,
                onClick = { onAction(CalculatorAction.Calculate) },
                isLandscape = isLandscape
            )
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
