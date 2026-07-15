package com.ironledger.ui.traineronboarding

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import com.ironledger.ui.dashboard.DashboardActivity
import com.ironledger.ui.theme.IronLedgerTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class TrainerOnboardingActivity : ComponentActivity() {

    private val viewModel : TrainerOnboardingVM by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            IronLedgerTheme {
                val currentPage by viewModel.currentPage.collectAsState()
                val trainerName by viewModel.trainerName.collectAsState()
                val trainerDob by viewModel.trainerDob.collectAsState()

                TrainerOnboarding(
                    pageCount = viewModel.pageCount,
                    currentPage = currentPage,
                    trainerName = trainerName,
                    trainerDob = trainerDob,
                    onNameChange = viewModel::setTrainerName,
                    onDobChange = viewModel::setTrainerDob,
                    onNext = viewModel::moveToNextPage,
                    onBack = viewModel::moveToPreviousPage,
                    onComplete = {
                        viewModel.completeOnboarding()
                        navigateToDashboard()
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
}