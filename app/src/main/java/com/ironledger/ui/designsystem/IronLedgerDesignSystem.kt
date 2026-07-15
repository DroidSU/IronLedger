package com.ironledger.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.runtime.Composable
import androidx.compose.runtime.ReadOnlyComposable
import com.ironledger.ui.designsystem.AppColors
import com.ironledger.ui.designsystem.AppDimensions
import com.ironledger.ui.designsystem.AppElevation
import com.ironledger.ui.designsystem.AppShapes
import com.ironledger.ui.designsystem.AppSpacing
import com.ironledger.ui.designsystem.LocalAppColors
import com.ironledger.ui.designsystem.LocalAppDimensions
import com.ironledger.ui.designsystem.LocalAppElevation
import com.ironledger.ui.designsystem.LocalAppShapes
import com.ironledger.ui.designsystem.LocalAppSpacing

/**
 * Single access point for Iron Ledger Design System tokens.
 */
object IronLedgerTheme {
    val colors: AppColors
        @Composable
        @ReadOnlyComposable
        get() = LocalAppColors.current

    val spacing: AppSpacing
        @Composable
        @ReadOnlyComposable
        get() = LocalAppSpacing.current

    val elevation: AppElevation
        @Composable
        @ReadOnlyComposable
        get() = LocalAppElevation.current

    val shapes: AppShapes
        @Composable
        @ReadOnlyComposable
        get() = LocalAppShapes.current

    val dimens: AppDimensions
        @Composable
        @ReadOnlyComposable
        get() = LocalAppDimensions.current

    val typography: Typography
        @Composable
        @ReadOnlyComposable
        get() = MaterialTheme.typography
}
