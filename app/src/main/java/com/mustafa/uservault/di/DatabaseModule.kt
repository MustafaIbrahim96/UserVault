package com.mustafa.uservault.di

import android.content.Context
import androidx.room.Room
import com.mustafa.uservault.data.UserVaultDatabase
import com.mustafa.uservault.data.dao.UserDao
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
    fun provideUserDatabase(
        @ApplicationContext context: Context
    ): UserVaultDatabase {
        return Room.databaseBuilder(
            context,
            UserVaultDatabase::class.java,
            UserVaultDatabase.DATABASE_NAME
        ).build()
    }

    @Provides
    @Singleton
    fun provideUserDao(database: UserVaultDatabase): UserDao {
        return database.userDao()
    }
}