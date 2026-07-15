package com.ironledger

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.ironledger.ui.dashboard.DashboardScreen
import com.ironledger.ui.theme.IronLedgerTheme
import com.ironledger.ui.traineronboarding.TrainerOnboarding
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            IronLedgerTheme {
                TrainerOnboarding()
            }
        }
    }
}
