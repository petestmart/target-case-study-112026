package com.target.targetcasestudy

import com.target.targetcasestudy.data.DealRepository
import com.target.targetcasestudy.di.RepositoryModule
import dagger.Binds
import dagger.Module
import dagger.hilt.components.SingletonComponent
import dagger.hilt.testing.TestInstallIn
import javax.inject.Singleton

@Module
@TestInstallIn(
    components = [SingletonComponent::class],
    replaces = [RepositoryModule::class]
)

abstract class TestRepositoryModule {
    @Binds
    @Singleton
    abstract fun bindDealRepository(mock: MockDealRepository): DealRepository
}