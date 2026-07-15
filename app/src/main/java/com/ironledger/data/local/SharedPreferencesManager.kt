package com.ironledger.data.local

import android.content.Context
import android.content.SharedPreferences
import androidx.core.content.edit
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class SharedPreferencesManager @Inject constructor(
    @ApplicationContext private val context: Context
) {
    private val prefs: SharedPreferences =
        context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    companion object {
        private const val PREFS_NAME = "iron_ledger_prefs"
        private const val KEY_TRAINER_NAME = "trainer_name"
        private const val KEY_TRAINER_DOB = "trainer_dob"
        private const val KEY_TRAINER_AGE = "trainer_age"
        private const val KEY_ONBOARDING_COMPLETE = "onboarding_complete"
    }

    fun setOnboardingComplete(complete: Boolean) {
        prefs.edit { putBoolean(KEY_ONBOARDING_COMPLETE, complete) }
    }

    fun isOnboardingComplete(): Boolean = prefs.getBoolean(KEY_ONBOARDING_COMPLETE, false)

    fun saveTrainerName(name: String) {
        prefs.edit { putString(KEY_TRAINER_NAME, name) }
    }

    fun getTrainerName(): String = prefs.getString(KEY_TRAINER_NAME, "") ?: ""

    fun saveTrainerDob(dob: String) {
        prefs.edit { putString(KEY_TRAINER_DOB, dob) }
    }

    fun getTrainerDob(): String = prefs.getString(KEY_TRAINER_DOB, "") ?: ""

    fun saveTrainerAge(age: Int) {
        prefs.edit { putInt(KEY_TRAINER_AGE, age) }
    }

    fun getTrainerAge(): Int = prefs.getInt(KEY_TRAINER_AGE, 0)
}
