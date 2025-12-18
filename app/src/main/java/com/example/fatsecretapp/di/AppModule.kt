package com.example.fatsecretapp.di

import android.app.Application
import androidx.room.Room
import com.example.fatsecretapp.data.TrackerDao
import com.example.fatsecretapp.data.TrackerDatabase
import com.example.fatsecretapp.data.repository.TrackerRepositoryImpl
import com.example.fatsecretapp.domain.repository.TrackerRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideDatabase(app: Application): TrackerDatabase {
        return Room.databaseBuilder(app, TrackerDatabase::class.java, "nutri_db")
            .fallbackToDestructiveMigration()
            .build()
    }

    @Provides
    @Singleton
    fun provideDao(db: TrackerDatabase): TrackerDao = db.dao()

    @Provides
    @Singleton
    fun provideRepository(dao: TrackerDao): TrackerRepository {
        return TrackerRepositoryImpl(dao)
    }
}