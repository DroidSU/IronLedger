package com.ironledger.ui.designsystem

import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color

object AppGradients {
    val Primary = Brush.linearGradient(
        colors = listOf(
            Color(0xFF2563EB),
            Color(0xFF3B82F6)
        )
    )

    val Premium = Brush.verticalGradient(
        colors = listOf(
            Color(0xFF1E293B),
            Color(0xFF0F172A)
        )
    )

    val Success = Brush.linearGradient(
        colors = listOf(
            Color(0xFF16A34A),
            Color(0xFF22C55E)
        )
    )
}
