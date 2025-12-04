package com.disah.yetanothercalc.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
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
        verticalArrangement = Arrangement.spacedBy(if (isLandscape) 6.dp else 12.dp)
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

        if (isLandscape) {
            // LANDSCAPE: 3 ряда по 6 кнопок

            // Ряд 1: =, CE, C, 7, 8, 9
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                CalculatorButton(
                    symbol = "=",
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight(),
                    color = MaterialTheme.colorScheme.tertiary,
                    textColor = MaterialTheme.colorScheme.onTertiary,
                    onClick = { onAction(CalculatorAction.Calculate) },
                    isLandscape = true
                )
                CalculatorButton(
                    symbol = "CE",
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight(),
                    color = MaterialTheme.colorScheme.errorContainer,
                    textColor = MaterialTheme.colorScheme.onErrorContainer,
                    onClick = { onAction(CalculatorAction.Clear) },
                    isLandscape = true
                )
                CalculatorButton(
                    symbol = "C",
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight(),
                    color = MaterialTheme.colorScheme.errorContainer,
                    textColor = MaterialTheme.colorScheme.onErrorContainer,
                    onClick = { onAction(CalculatorAction.Delete) },
                    isLandscape = true
                )
                CalculatorButton(
                    symbol = "7",
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight(),
                    onClick = { onAction(CalculatorAction.Number(7)) },
                    isLandscape = true,
                    subtitle = "PQRS"
                )
                CalculatorButton(
                    symbol = "8",
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight(),
                    onClick = { onAction(CalculatorAction.Number(8)) },
                    isLandscape = true,
                    subtitle = "TUV"
                )
                CalculatorButton(
                    symbol = "9",
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight(),
                    onClick = { onAction(CalculatorAction.Number(9)) },
                    isLandscape = true,
                    subtitle = "WXYZ"
                )
            }

            // Ряд 2: ÷, ×, 0, 4, 5, 6
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                CalculatorButton(
                    symbol = "÷",
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight(),
                    color = MaterialTheme.colorScheme.secondary,
                    textColor = MaterialTheme.colorScheme.onSecondary,
                    onClick = { onAction(CalculatorAction.Operation(CalculatorOperation.DIVIDE)) },
                    isLandscape = true
                )
                CalculatorButton(
                    symbol = "×",
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight(),
                    color = MaterialTheme.colorScheme.secondary,
                    textColor = MaterialTheme.colorScheme.onSecondary,
                    onClick = { onAction(CalculatorAction.Operation(CalculatorOperation.MULTIPLY)) },
                    isLandscape = true
                )
                CalculatorButton(
                    symbol = "0",
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight(),
                    onClick = { onAction(CalculatorAction.Number(0)) },
                    isLandscape = true,
                    subtitle = "+"
                )
                CalculatorButton(
                    symbol = "4",
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight(),
                    onClick = { onAction(CalculatorAction.Number(4)) },
                    isLandscape = true,
                    subtitle = "GHI"
                )
                CalculatorButton(
                    symbol = "5",
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight(),
                    onClick = { onAction(CalculatorAction.Number(5)) },
                    isLandscape = true,
                    subtitle = "JKL"
                )
                CalculatorButton(
                    symbol = "6",
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight(),
                    onClick = { onAction(CalculatorAction.Number(6)) },
                    isLandscape = true,
                    subtitle = "MNO"
                )
            }

            // Ряд 3: -, +, ., 1, 2, 3
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                CalculatorButton(
                    symbol = "-",
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight(),
                    color = MaterialTheme.colorScheme.secondary,
                    textColor = MaterialTheme.colorScheme.onSecondary,
                    onClick = { onAction(CalculatorAction.Operation(CalculatorOperation.SUBTRACT)) },
                    isLandscape = true
                )
                CalculatorButton(
                    symbol = "+",
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight(),
                    color = MaterialTheme.colorScheme.secondary,
                    textColor = MaterialTheme.colorScheme.onSecondary,
                    onClick = { onAction(CalculatorAction.Operation(CalculatorOperation.ADD)) },
                    isLandscape = true
                )
                CalculatorButton(
                    symbol = ".",
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight(),
                    onClick = { onAction(CalculatorAction.Decimal) },
                    isLandscape = true
                )
                CalculatorButton(
                    symbol = "1",
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight(),
                    onClick = { onAction(CalculatorAction.Number(1)) },
                    isLandscape = true,
                    subtitle = ""
                )
                CalculatorButton(
                    symbol = "2",
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight(),
                    onClick = { onAction(CalculatorAction.Number(2)) },
                    isLandscape = true,
                    subtitle = "ABC"
                )
                CalculatorButton(
                    symbol = "3",
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight(),
                    onClick = { onAction(CalculatorAction.Number(3)) },
                    isLandscape = true,
                    subtitle = "DEF"
                )
            }
        } else {
            // PORTRAIT: 5 рядов

            // Строка 1: Spacer, CE, C, ÷
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Spacer(modifier = Modifier.weight(1f))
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
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                CalculatorButton(
                    symbol = "7",
                    modifier = Modifier.weight(1f),
                    onClick = { onAction(CalculatorAction.Number(7)) },
                    subtitle = "PQRS"
                )
                CalculatorButton(
                    symbol = "8",
                    modifier = Modifier.weight(1f),
                    onClick = { onAction(CalculatorAction.Number(8)) },
                    subtitle = "TUV"
                )
                CalculatorButton(
                    symbol = "9",
                    modifier = Modifier.weight(1f),
                    onClick = { onAction(CalculatorAction.Number(9)) },
                    subtitle = "WXYZ"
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
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                CalculatorButton(
                    symbol = "4",
                    modifier = Modifier.weight(1f),
                    onClick = { onAction(CalculatorAction.Number(4)) },
                    subtitle = "GHI"
                )
                CalculatorButton(
                    symbol = "5",
                    modifier = Modifier.weight(1f),
                    onClick = { onAction(CalculatorAction.Number(5)) },
                    subtitle = "JKL"
                )
                CalculatorButton(
                    symbol = "6",
                    modifier = Modifier.weight(1f),
                    onClick = { onAction(CalculatorAction.Number(6)) },
                    subtitle = "MNO"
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
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                CalculatorButton(
                    symbol = "1",
                    modifier = Modifier.weight(1f),
                    onClick = { onAction(CalculatorAction.Number(1)) },
                    subtitle = ""
                )
                CalculatorButton(
                    symbol = "2",
                    modifier = Modifier.weight(1f),
                    onClick = { onAction(CalculatorAction.Number(2)) },
                    subtitle = "ABC"
                )
                CalculatorButton(
                    symbol = "3",
                    modifier = Modifier.weight(1f),
                    onClick = { onAction(CalculatorAction.Number(3)) },
                    subtitle = "DEF"
                )
                CalculatorButton(
                    symbol = "+",
                    modifier = Modifier.weight(1f),
                    color = MaterialTheme.colorScheme.secondary,
                    textColor = MaterialTheme.colorScheme.onSecondary,
                    onClick = { onAction(CalculatorAction.Operation(CalculatorOperation.ADD)) }
                )
            }

            // Строка 5: 0, ., =
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                CalculatorButton(
                    symbol = "0",
                    modifier = Modifier.weight(2f),
                    onClick = { onAction(CalculatorAction.Number(0)) },
                    subtitle = "+"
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
