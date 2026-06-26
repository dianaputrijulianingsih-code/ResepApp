package com.diana.resepapp.di

import android.content.Context
import androidx.room.Room
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase
import com.diana.resepapp.data.local.AppDatabase
import com.diana.resepapp.data.local.dao.BookmarkDao
import com.diana.resepapp.data.local.dao.UserDao
import com.diana.resepapp.data.remote.api.MealDbApi
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    // Migrasi dari versi 1 ke 2: tambah kolom baru ke tabel users
    private val MIGRATION_1_2 = object : Migration(1, 2) {
        override fun migrate(database: SupportSQLiteDatabase) {
            database.execSQL("ALTER TABLE users ADD COLUMN jenisKelamin TEXT NOT NULL DEFAULT ''")
            database.execSQL("ALTER TABLE users ADD COLUMN nomorTelepon TEXT NOT NULL DEFAULT ''")
            database.execSQL("ALTER TABLE users ADD COLUMN tanggalLahir TEXT NOT NULL DEFAULT ''")
            database.execSQL("ALTER TABLE users ADD COLUMN bio TEXT NOT NULL DEFAULT ''")
            database.execSQL("ALTER TABLE users ADD COLUMN kotaAsal TEXT NOT NULL DEFAULT ''")
            database.execSQL("ALTER TABLE users ADD COLUMN fotoProfil TEXT NOT NULL DEFAULT ''")
        }
    }

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): AppDatabase {
        return Room.databaseBuilder(
            context,
            AppDatabase::class.java,
            "resep_db"
        )
        .addMigrations(MIGRATION_1_2)
        .build()
    }

    @Provides
    fun provideUserDao(db: AppDatabase): UserDao = db.userDao()

    @Provides
    fun provideBookmarkDao(db: AppDatabase): BookmarkDao = db.bookmarkDao()

    @Provides
    @Singleton
    fun provideOkHttpClient(): OkHttpClient {
        val logging = HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BODY
        }
        return OkHttpClient.Builder()
            .addInterceptor(logging)
            .build()
    }

    @Provides
    @Singleton
    fun provideMealDbApi(client: OkHttpClient): MealDbApi {
        return Retrofit.Builder()
            .baseUrl("https://www.themealdb.com/")
            .client(client)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(MealDbApi::class.java)
    }
}
