package com.zaher.thmanyahtask.di

import com.zaher.thmanyahtask.data.repository.HomeRepositoryImpl
import com.zaher.thmanyahtask.data.repository.SearchRepositoryImpl
import com.zaher.thmanyahtask.domain.repository.HomeRepository
import com.zaher.thmanyahtask.domain.repository.SearchRepository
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
    abstract fun bindHomeRepository(
        homeRepositoryImpl: HomeRepositoryImpl
    ): HomeRepository

    @Binds
    @Singleton
    abstract fun bindSearchRepository(
        searchRepositoryImpl: SearchRepositoryImpl
    ): SearchRepository
}
