package com.mustafa.uservault.di

import android.content.Context
import com.mustafa.uservault.data.resource.AppConfiguration
import com.mustafa.uservault.data.resource.AppConfigurator
import com.mustafa.uservault.data.local.DataStorePreferences
import com.mustafa.uservault.data.repository.SettingsRepositoryImpl
import com.mustafa.uservault.domain.repository.SettingsRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object SettingModule {

    @Provides
    @Singleton
    fun provideDataStorePreferences(
        @ApplicationContext context: Context
    ): DataStorePreferences {
        return DataStorePreferences(context)
    }

    @Provides
    @Singleton
    fun provideAppConfiguration(
        dataStorePreferences: DataStorePreferences
    ): AppConfiguration {
        return AppConfigurator(dataStorePreferences)
    }

    @Provides
    @Singleton
    fun provideSettingsRepository(
        appConfiguration: AppConfiguration
    ): SettingsRepository {
        return SettingsRepositoryImpl(appConfiguration)
    }
}