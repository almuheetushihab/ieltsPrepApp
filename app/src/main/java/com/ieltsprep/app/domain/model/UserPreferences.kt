package com.ieltsprep.app.domain.model

enum class ThemeMode { SYSTEM, LIGHT, DARK }

data class UserPreferences(
    val onboardingCompleted: Boolean = false,
    val themeMode: ThemeMode = ThemeMode.SYSTEM,
    val wifiOnlyDownloads: Boolean = true,
    val dailyWordCount: Int = 5,
    val authToken: String? = null,
    val remindersEnabled: Boolean = true,
)