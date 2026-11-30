package com.target.targetcasestudy.di

import com.target.targetcasestudy.data.DealRepository
import com.target.targetcasestudy.data.DealRepositoryImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindDealRepository(impl: DealRepositoryImpl): DealRepository
}