package com.ironledger.ui.designsystem

import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

val LocalAppColors = staticCompositionLocalOf {
    AppColors(
        primary = Color.Unspecified,
        primaryContainer = Color.Unspecified,
        secondary = Color.Unspecified,
        background = Color.Unspecified,
        surface = Color.Unspecified,
        surfaceVariant = Color.Unspecified,
        card = Color.Unspecified,
        success = Color.Unspecified,
        warning = Color.Unspecified,
        danger = Color.Unspecified,
        textPrimary = Color.Unspecified,
        textSecondary = Color.Unspecified,
        textTertiary = Color.Unspecified,
        divider = Color.Unspecified,
        onPrimary = Color.Unspecified,
        onSurface = Color.Unspecified,
        isLight = true
    )
}

val LocalAppSpacing = staticCompositionLocalOf { AppSpacing() }
val LocalAppElevation = staticCompositionLocalOf { AppElevation() }
val LocalAppShapes = staticCompositionLocalOf { AppShapes() }
val LocalAppDimensions = staticCompositionLocalOf { AppDimensions() }
