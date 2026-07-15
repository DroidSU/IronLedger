package com.ironledger.ui.designsystem

import androidx.compose.runtime.Immutable
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

@Immutable
data class AppDimensions(
    val toolbarHeight: Dp = 56.dp,
    val bottomBarHeight: Dp = 64.dp,
    val statCardHeight: Dp = 120.dp,
    val actionCardHeight: Dp = 160.dp,
    val avatarSmall: Dp = 32.dp,
    val avatarMedium: Dp = 48.dp,
    val avatarLarge: Dp = 64.dp
)
