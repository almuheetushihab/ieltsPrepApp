package com.ieltsprep.app.di

import com.ieltsprep.app.data.repository.AppDataRepositoryImpl
import com.ieltsprep.app.data.repository.TaskRepositoryImpl
import com.ieltsprep.app.data.repository.UserRepositoryImpl
import com.ieltsprep.app.data.repository.WordRepositoryImpl
import com.ieltsprep.app.domain.repository.AppDataRepository
import com.ieltsprep.app.domain.repository.TaskRepository
import com.ieltsprep.app.domain.repository.UserRepository
import com.ieltsprep.app.domain.repository.WordRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {
    @Binds @Singleton abstract fun bindTaskRepository(impl: TaskRepositoryImpl): TaskRepository
    @Binds @Singleton abstract fun bindUserRepository(impl: UserRepositoryImpl): UserRepository
    @Binds @Singleton abstract fun bindWordRepository(impl: WordRepositoryImpl): WordRepository
    @Binds @Singleton abstract fun bindAppDataRepository(impl: AppDataRepositoryImpl): AppDataRepository
}
