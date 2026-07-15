package com.ironledger.ui.splash

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.ironledger.ui.designsystem.AppIcons
import com.ironledger.ui.theme.IronLedgerTheme
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(
    onSplashComplete: () -> Unit
) {
    LaunchedEffect(Unit) {
        delay(2000L) // 2 second delay for splash
        onSplashComplete()
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(IronLedgerTheme.colors.background),
        contentAlignment = Alignment.Center
    ) {
        Icon(
            imageVector = AppIcons.Dashboard,
            contentDescription = "App Logo",
            modifier = Modifier.size(120.dp),
            tint = IronLedgerTheme.colors.primary
        )
    }
}
