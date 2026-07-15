package com.ironledger.ui.splash

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.ironledger.data.local.SharedPreferencesManager
import com.ironledger.ui.dashboard.DashboardActivity
import com.ironledger.ui.theme.IronLedgerTheme
import com.ironledger.ui.traineronboarding.TrainerOnboardingActivity
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@SuppressLint("CustomSplashScreen")
@AndroidEntryPoint
class SplashActivity : ComponentActivity() {

    @Inject
    lateinit var prefsManager: SharedPreferencesManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            IronLedgerTheme {
                SplashScreen(
                    onSplashComplete = {
                        if (prefsManager.isOnboardingComplete()) {
                            navigateToDashboard()
                        } else {
                            navigateToOnboarding()
                        }
                    }
                )
            }
        }
    }

    private fun navigateToDashboard() {
        val intent = Intent(this, DashboardActivity::class.java)
        startActivity(intent)
        finish()
    }

    private fun navigateToOnboarding() {
        val intent = Intent(this, TrainerOnboardingActivity::class.java)
        startActivity(intent)
        finish()
    }
}
