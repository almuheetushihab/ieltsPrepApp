package com.ieltsprep.app.data.local.datastore
import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.ieltsprep.app.domain.model.ThemeMode
import com.ieltsprep.app.domain.model.UserPreferences
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

private val Context.userPrefsDataStore: DataStore<Preferences> by preferencesDataStore(name = "user_preferences")

@Singleton
class UserPreferencesDataSource @Inject constructor(
    @ApplicationContext private val context: Context,
) {
    private object Keys {
        val ONBOARDING_COMPLETED = booleanPreferencesKey("onboarding_completed")
        val THEME_MODE = stringPreferencesKey("theme_mode")
        val WIFI_ONLY_DOWNLOADS = booleanPreferencesKey("wifi_only_downloads")
        val DAILY_WORD_COUNT = intPreferencesKey("daily_word_count")
        val AUTH_TOKEN = stringPreferencesKey("auth_token")
        val REMINDERS_ENABLED = booleanPreferencesKey("reminders_enabled")
    }

    val preferences: Flow<UserPreferences> = context.userPrefsDataStore.data.map { prefs ->
        UserPreferences(
            onboardingCompleted = prefs[Keys.ONBOARDING_COMPLETED] ?: false,
            themeMode = ThemeMode.entries.firstOrNull { it.name == prefs[Keys.THEME_MODE] } ?: ThemeMode.SYSTEM,
            wifiOnlyDownloads = prefs[Keys.WIFI_ONLY_DOWNLOADS] ?: true,
            dailyWordCount = prefs[Keys.DAILY_WORD_COUNT] ?: 5,
            authToken = prefs[Keys.AUTH_TOKEN],
            remindersEnabled = prefs[Keys.REMINDERS_ENABLED] ?: true,
        )
    }

    suspend fun setOnboardingCompleted(value: Boolean) {
        context.userPrefsDataStore.edit { it[Keys.ONBOARDING_COMPLETED] = value }
    }

    suspend fun setThemeMode(mode: ThemeMode) {
        context.userPrefsDataStore.edit { it[Keys.THEME_MODE] = mode.name }
    }

    suspend fun setWifiOnlyDownloads(value: Boolean) {
        context.userPrefsDataStore.edit { it[Keys.WIFI_ONLY_DOWNLOADS] = value }
    }

    suspend fun setDailyWordCount(count: Int) {
        context.userPrefsDataStore.edit { it[Keys.DAILY_WORD_COUNT] = count.coerceIn(3, 20) }
    }

    suspend fun setRemindersEnabled(value: Boolean) {
        context.userPrefsDataStore.edit { it[Keys.REMINDERS_ENABLED] = value }
    }

    suspend fun setAuthToken(token: String?) {
        context.userPrefsDataStore.edit { prefs ->
            if (token == null) prefs.remove(Keys.AUTH_TOKEN) else prefs[Keys.AUTH_TOKEN] = token
        }
    }
}
