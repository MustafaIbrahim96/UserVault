package com.mustafa.uservault.data

import androidx.room.Database
import androidx.room.RoomDatabase
import com.mustafa.uservault.data.dao.UserDao
import com.mustafa.uservault.data.entity.UserEntity

@Database(
    entities = [UserEntity::class],
    version = 1,
    exportSchema = false
)
abstract class UserVaultDatabase : RoomDatabase() {
    abstract fun userDao(): UserDao

    companion object {
        const val DATABASE_NAME = "user_vault_db"
    }
}