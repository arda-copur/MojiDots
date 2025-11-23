package com.example.mojidots.core.di

import com.example.mojidots.feature.game.domain.repository.IGameRepository
import com.example.mojidots.feature.game.domain.usecase.*
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

/**
 * Hilt module for providing use cases.
 */
@Module
@InstallIn(SingletonComponent::class)
object UseCaseModule {
    
    @Provides
    @Singleton
    fun provideProcessMoveUseCase(
        repository: IGameRepository
    ): ProcessMoveUseCase = ProcessMoveUseCase(repository)
    
    @Provides
    @Singleton
    fun provideValidateConnectionUseCase(
        repository: IGameRepository
    ): ValidateConnectionUseCase = ValidateConnectionUseCase(repository)
    
    @Provides
    @Singleton
    fun provideCheckValidMovesUseCase(
        repository: IGameRepository
    ): CheckValidMovesUseCase = CheckValidMovesUseCase(repository)
    
    @Provides
    @Singleton
    fun provideShuffleGridUseCase(
        repository: IGameRepository
    ): ShuffleGridUseCase = ShuffleGridUseCase(repository)
    
    @Provides
    @Singleton
    fun provideGenerateGridUseCase(
        repository: IGameRepository
    ): GenerateGridUseCase = GenerateGridUseCase(repository)
}
