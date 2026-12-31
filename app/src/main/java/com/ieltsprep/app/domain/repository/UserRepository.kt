package com.ieltsprep.app.domain.repository

import com.ieltsprep.app.domain.model.ThemeMode
import com.ieltsprep.app.domain.model.UserPreferences
import com.ieltsprep.app.domain.model.UserProfile
import kotlinx.coroutines.flow.Flow


interface UserRepository {
    fun observeProfile(): Flow<UserProfile>
    fun observePreferences(): Flow<UserPreferences>
    suspend fun saveProfile(profile: UserProfile)
    suspend fun setOnboardingCompleted(completed: Boolean)
    suspend fun setThemeMode(mode: ThemeMode)
    suspend fun setRemindersEnabled(enabled: Boolean)
}