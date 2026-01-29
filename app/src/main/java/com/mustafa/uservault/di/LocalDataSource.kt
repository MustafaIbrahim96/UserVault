package com.mustafa.uservault.di

import com.mustafa.uservault.data.datasource.UserLocalDataSource
import com.mustafa.uservault.data.datasource.UserLocalDataSourceImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class LocalDataSource {

    @Binds
    @Singleton
    abstract fun bindUserLocalDataSource(
        dataSourceImpl: UserLocalDataSourceImpl
    ): UserLocalDataSource

}