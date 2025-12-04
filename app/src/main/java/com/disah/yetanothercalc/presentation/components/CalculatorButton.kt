package com.disah.yetanothercalc.presentation.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun CalculatorButton(
    symbol: String,
    modifier: Modifier = Modifier,
    color: Color = MaterialTheme.colorScheme.primary,
    textColor: Color = MaterialTheme.colorScheme.onPrimary,
    onClick: () -> Unit,
    isLandscape: Boolean = false,
    subtitle: String? = null // Буквы для T9 раскладки
) {
    Button(
        onClick = onClick,
        shape = if (isLandscape) RoundedCornerShape(50) else CircleShape,
        colors = ButtonDefaults.buttonColors(
            containerColor = color,
            contentColor = textColor
        ),
        modifier = if (isLandscape) modifier else modifier.aspectRatio(1f)
    ) {
        if (subtitle != null) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = symbol,
                    fontSize = if (isLandscape) 22.sp else 32.sp,
                    letterSpacing = 4.sp
                )
                Text(
                    text = subtitle,
                    fontSize = if (isLandscape) 7.sp else 9.sp,
                    color = textColor.copy(alpha = 0.9f),
                    letterSpacing = 3.sp
                )
            }
        } else {
            Text(
                text = symbol,
                fontSize = if (isLandscape) 22.sp else 32.sp,
                letterSpacing = 3.sp
            )
        }
    }
}
