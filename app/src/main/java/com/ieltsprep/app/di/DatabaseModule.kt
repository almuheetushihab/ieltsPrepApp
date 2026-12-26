package com.ieltsprep.app.di

import android.content.Context
import androidx.room.Room
import com.ieltsprep.app.data.local.dao.ProgressDao
import com.ieltsprep.app.data.local.dao.ResourceDao
import com.ieltsprep.app.data.local.dao.RoutineDao
import com.ieltsprep.app.data.local.dao.SpeakingDao
import com.ieltsprep.app.data.local.dao.TestDao
import com.ieltsprep.app.data.local.dao.UserProfileDao
import com.ieltsprep.app.data.local.dao.WordDao
import com.ieltsprep.app.data.local.db.AppDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): AppDatabase =
        Room.databaseBuilder(context, AppDatabase::class.java, AppDatabase.NAME)
            // TODO: replace with real migrations before sharing the app with members.
            .fallbackToDestructiveMigration()
            .build()

    @Provides fun provideUserProfileDao(db: AppDatabase): UserProfileDao = db.userProfileDao()
    @Provides fun provideRoutineDao(db: AppDatabase): RoutineDao = db.routineDao()
    @Provides fun provideWordDao(db: AppDatabase): WordDao = db.wordDao()
    @Provides fun provideResourceDao(db: AppDatabase): ResourceDao = db.resourceDao()
    @Provides fun provideSpeakingDao(db: AppDatabase): SpeakingDao = db.speakingDao()
    @Provides fun provideTestDao(db: AppDatabase): TestDao = db.testDao()
    @Provides fun provideProgressDao(db: AppDatabase): ProgressDao = db.progressDao()
}
