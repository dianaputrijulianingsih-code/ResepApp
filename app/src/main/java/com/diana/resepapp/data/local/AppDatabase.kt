package com.diana.resepapp.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.diana.resepapp.data.local.dao.BookmarkDao
import com.diana.resepapp.data.local.dao.UserDao
import com.diana.resepapp.data.local.entity.BookmarkEntity
import com.diana.resepapp.data.local.entity.UserEntity

@Database(
    entities = [UserEntity::class, BookmarkEntity::class],
    version = 2,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun userDao(): UserDao
    abstract fun bookmarkDao(): BookmarkDao
}
