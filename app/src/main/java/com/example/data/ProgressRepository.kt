package com.example.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.emptyPreferences
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.model.AccessibilitySettings
import com.example.model.FontScaleOption
import com.example.model.UserProgress
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import java.io.IOException

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(
    name = "conecta_seguro_local_prefs"
)

class ProgressRepository(private val context: Context) {

    private object Keys {
        val POINTS = intPreferencesKey("points")
        val COMPLETED_LESSONS = stringSetPreferencesKey("completed_lessons")
        val COMPLETED_MODULES = stringSetPreferencesKey("completed_modules")
        val COMPLETED_CHALLENGES = stringSetPreferencesKey("completed_challenges")
        val DAILY_MISSION_COMPLETED = booleanPreferencesKey("daily_mission_completed")

        val FONT_SCALE = stringPreferencesKey("font_scale")
        val HIGH_CONTRAST = booleanPreferencesKey("high_contrast")
        val REDUCE_ANIMATIONS = booleanPreferencesKey("reduce_animations")
    }

    private val safePreferencesFlow: Flow<Preferences> = context.dataStore.data
        .catch { exception ->
            if (exception is IOException) {
                emit(emptyPreferences())
            } else {
                emit(emptyPreferences())
            }
        }

    val userProgress: Flow<UserProgress> = safePreferencesFlow.map { prefs ->
        UserProgress(
            points = prefs[Keys.POINTS] ?: 0,
            completedLessons = prefs[Keys.COMPLETED_LESSONS] ?: emptySet(),
            completedModules = prefs[Keys.COMPLETED_MODULES] ?: emptySet(),
            completedChallenges = prefs[Keys.COMPLETED_CHALLENGES] ?: emptySet(),
            dailyMissionCompleted = prefs[Keys.DAILY_MISSION_COMPLETED] ?: false
        )
    }

    val accessibilitySettings: Flow<AccessibilitySettings> = safePreferencesFlow.map { prefs ->
        val scaleName = prefs[Keys.FONT_SCALE] ?: FontScaleOption.NORMAL.name
        val fontScale = FontScaleOption.entries.firstOrNull { it.name == scaleName }
            ?: FontScaleOption.NORMAL
        AccessibilitySettings(
            fontScale = fontScale,
            highContrast = prefs[Keys.HIGH_CONTRAST] ?: false,
            reduceAnimations = prefs[Keys.REDUCE_ANIMATIONS] ?: false
        )
    }

    suspend fun markLessonRead(moduleId: String): Int {
        var addedPoints = 0
        try {
            context.dataStore.edit { prefs ->
                val currentLessons = prefs[Keys.COMPLETED_LESSONS] ?: emptySet()
                if (moduleId !in currentLessons) {
                    prefs[Keys.COMPLETED_LESSONS] = currentLessons + moduleId
                    val currentPoints = prefs[Keys.POINTS] ?: 0
                    prefs[Keys.POINTS] = currentPoints + 20
                    addedPoints = 20
                }
            }
        } catch (_: Exception) {
            return 0
        }
        return addedPoints
    }

    suspend fun completeModule(moduleId: String): Int {
        var addedPoints = 0
        try {
            context.dataStore.edit { prefs ->
                val currentLessons = prefs[Keys.COMPLETED_LESSONS] ?: emptySet()
                if (moduleId !in currentLessons) {
                    prefs[Keys.COMPLETED_LESSONS] = currentLessons + moduleId
                    addedPoints += 20
                }
                val currentModules = prefs[Keys.COMPLETED_MODULES] ?: emptySet()
                if (moduleId !in currentModules) {
                    prefs[Keys.COMPLETED_MODULES] = currentModules + moduleId
                    addedPoints += 50
                }
                if (addedPoints > 0) {
                    prefs[Keys.POINTS] = (prefs[Keys.POINTS] ?: 0) + addedPoints
                }
            }
        } catch (_: Exception) {
            return 0
        }
        return addedPoints
    }

    suspend fun completeChallenge(challengeId: String): Int {
        var addedPoints = 0
        try {
            context.dataStore.edit { prefs ->
                val currentChallenges = prefs[Keys.COMPLETED_CHALLENGES] ?: emptySet()
                if (challengeId !in currentChallenges) {
                    prefs[Keys.COMPLETED_CHALLENGES] = currentChallenges + challengeId
                    addedPoints += 10
                }
                if (prefs[Keys.DAILY_MISSION_COMPLETED] != true) {
                    prefs[Keys.DAILY_MISSION_COMPLETED] = true
                    addedPoints += 15
                }
                if (addedPoints > 0) {
                    prefs[Keys.POINTS] = (prefs[Keys.POINTS] ?: 0) + addedPoints
                }
            }
        } catch (_: Exception) {
            return 0
        }
        return addedPoints
    }

    suspend fun setFontScale(option: FontScaleOption): Boolean {
        return safeEdit { prefs ->
            prefs[Keys.FONT_SCALE] = option.name
        }
    }

    suspend fun setHighContrast(enabled: Boolean): Boolean {
        return safeEdit { prefs ->
            prefs[Keys.HIGH_CONTRAST] = enabled
        }
    }

    suspend fun setReduceAnimations(enabled: Boolean): Boolean {
        return safeEdit { prefs ->
            prefs[Keys.REDUCE_ANIMATIONS] = enabled
        }
    }

    suspend fun resetDemoProgress(): Boolean {
        return safeEdit { prefs ->
            prefs[Keys.POINTS] = 0
            prefs[Keys.COMPLETED_LESSONS] = emptySet()
            prefs[Keys.COMPLETED_MODULES] = emptySet()
            prefs[Keys.COMPLETED_CHALLENGES] = emptySet()
            prefs[Keys.DAILY_MISSION_COMPLETED] = false
        }
    }

    private suspend fun safeEdit(block: (androidx.datastore.preferences.core.MutablePreferences) -> Unit): Boolean {
        return try {
            context.dataStore.edit(block)
            true
        } catch (_: Exception) {
            false
        }
    }
}
