package com.example.qrhub.di

import android.app.Application
import androidx.room.Room
import com.example.qrhub.data.db.AppDatabase
import com.example.qrhub.data.db.ScanHistoryDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(app: Application): AppDatabase =
        Room.databaseBuilder(
            app,
            AppDatabase::class.java,
            "qrhub_db"
        ).fallbackToDestructiveMigration()
            .build()

    @Provides
    fun provideScanHistoryDao(database: AppDatabase): ScanHistoryDao =
        database.scanHistoryDao()
}
