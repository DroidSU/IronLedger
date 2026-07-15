package com.ironledger.ui.traineronboarding

import androidx.lifecycle.ViewModel
import com.ironledger.data.local.SharedPreferencesManager
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

@HiltViewModel
class TrainerOnboardingVM @Inject constructor(
    private val prefsManager: SharedPreferencesManager
) : ViewModel() {
    val pageCount = 4

    private val _currentPage = MutableStateFlow(0)
    val currentPage = _currentPage.asStateFlow()

    private val _trainerName = MutableStateFlow("")
    val trainerName = _trainerName.asStateFlow()

    private val _trainerDob = MutableStateFlow("")
    val trainerDob = _trainerDob.asStateFlow()

    fun setTrainerName(name: String) {
        _trainerName.value = name
    }

    fun setTrainerDob(dob: String) {
        _trainerDob.value = dob
    }

    fun moveToNextPage() {
        if (_currentPage.value < pageCount - 1) {
            _currentPage.value += 1
        }
    }

    fun moveToPreviousPage() {
        if (_currentPage.value > 0) {
            _currentPage.value -= 1
        }
    }

    fun completeOnboarding() {
        val name = _trainerName.value
        val dob = _trainerDob.value
        val age = calculateAge(dob)

        prefsManager.saveTrainerName(name)
        prefsManager.saveTrainerDob(dob)
        prefsManager.saveTrainerAge(age)
        prefsManager.setOnboardingComplete(true)
    }

    private fun calculateAge(dob: String): Int {
        return try {
            val parts = dob.split("/")
            if (parts.size == 3) {
                val year = parts[2].toInt()
                val currentYear = java.util.Calendar.getInstance().get(java.util.Calendar.YEAR)
                currentYear - year
            } else 0
        } catch (e: Exception) {
            0
        }
    }
}