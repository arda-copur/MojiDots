package com.example.mojidots.core.di

import com.example.mojidots.feature.game.data.repository.GameRepositoryImpl
import com.example.mojidots.feature.game.domain.repository.IGameRepository
import com.example.mojidots.feature.level.data.repository.LevelRepositoryImpl
import com.example.mojidots.feature.level.data.repository.LevelProgressRepositoryImpl
import com.example.mojidots.feature.level.domain.repository.ILevelRepository
import com.example.mojidots.feature.level.domain.repository.ILevelProgressRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

/**
 * Hilt module for providing repository implementations.
 */
@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {
    
    @Binds
    @Singleton
    abstract fun bindGameRepository(
        impl: GameRepositoryImpl
    ): IGameRepository
    
    @Binds
    @Singleton
    abstract fun bindLevelRepository(
        impl: LevelRepositoryImpl
    ): ILevelRepository
    
    @Binds
    @Singleton
    abstract fun bindLevelProgressRepository(
        impl: LevelProgressRepositoryImpl
    ): ILevelProgressRepository
}
