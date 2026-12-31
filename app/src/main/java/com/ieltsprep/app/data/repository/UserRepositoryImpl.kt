package com.ieltsprep.app.data.repository

import com.ieltsprep.app.data.local.dao.UserProfileDao
import com.ieltsprep.app.data.local.datastore.UserPreferencesDataSource
import com.ieltsprep.app.data.mapper.toDomain
import com.ieltsprep.app.data.mapper.toEntity
import com.ieltsprep.app.domain.model.ThemeMode
import com.ieltsprep.app.domain.model.UserPreferences
import com.ieltsprep.app.domain.model.UserProfile
import com.ieltsprep.app.domain.repository.UserRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class UserRepositoryImpl @Inject constructor(
    private val profileDao: UserProfileDao,
    private val preferences: UserPreferencesDataSource,
) : UserRepository {

    override fun observeProfile(): Flow<UserProfile> =
        profileDao.observeProfile().map { it?.toDomain() ?: UserProfile.Default }

    override fun observePreferences(): Flow<UserPreferences> = preferences.preferences

    override suspend fun saveProfile(profile: UserProfile) {
        profileDao.upsert(profile.toEntity())
    }

    override suspend fun setOnboardingCompleted(completed: Boolean) {
        preferences.setOnboardingCompleted(completed)
    }

    override suspend fun setThemeMode(mode: ThemeMode) {
        preferences.setThemeMode(mode)
    }

    override suspend fun setRemindersEnabled(enabled: Boolean) {
        preferences.setRemindersEnabled(enabled)
    }
}