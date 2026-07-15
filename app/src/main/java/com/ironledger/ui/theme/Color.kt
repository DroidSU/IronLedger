package com.ironledger.ui.theme

import androidx.compose.ui.graphics.Color
import com.ironledger.ui.designsystem.AppColors

// Base Colors
val Blue600 = Color(0xFF2563EB)
val Blue500 = Color(0xFF3B82F6)
val Gray50 = Color(0xFFF7F8FA)
val Gray100 = Color(0xFFF1F5F9)
val Gray200 = Color(0xFFE2E8F0)
val Gray300 = Color(0xFFCBD5E1)
val Gray400 = Color(0xFF94A3B8)
val Gray500 = Color(0xFF64748B)
val Gray600 = Color(0xFF475569)
val Gray700 = Color(0xFF334155)
val Gray800 = Color(0xFF1E293B)
val Gray900 = Color(0xFF0F172A)

val Green600 = Color(0xFF16A34A)
val Orange600 = Color(0xFFEA580C)
val Red600 = Color(0xFFDC2626)

val LightAppColors = AppColors(
    primary = Blue600,
    primaryContainer = Blue600.copy(alpha = 0.1f),
    secondary = Gray700,
    background = Gray50,
    surface = Color.White,
    surfaceVariant = Gray100,
    card = Color.White,
    success = Green600,
    warning = Orange600,
    danger = Red600,
    textPrimary = Gray900,
    textSecondary = Gray600,
    textTertiary = Gray400,
    divider = Gray200,
    onPrimary = Color.White,
    onSurface = Gray900,
    isLight = true
)

val DarkAppColors = AppColors(
    primary = Blue500,
    primaryContainer = Blue500.copy(alpha = 0.15f),
    secondary = Gray300,
    background = Gray900,
    surface = Gray800,
    surfaceVariant = Gray700,
    card = Gray800,
    success = Green600,
    warning = Orange600,
    danger = Red600,
    textPrimary = Color.White,
    textSecondary = Gray400,
    textTertiary = Gray500,
    divider = Gray700,
    onPrimary = Color.White,
    onSurface = Color.White,
    isLight = false
)
