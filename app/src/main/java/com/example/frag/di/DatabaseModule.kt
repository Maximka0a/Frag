package com.example.frag.di

import android.content.Context
import androidx.room.Room
import com.example.frag.data.local.AppDatabase
import com.example.frag.data.local.dao.MatchDao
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
    fun provideDatabase(@ApplicationContext context: Context): AppDatabase =
        Room.databaseBuilder(context, AppDatabase::class.java, "match.db")
            .fallbackToDestructiveMigration()
            .build()

    @Provides
    fun provideMatchDao(db: AppDatabase): MatchDao = db.matchDao()
}
