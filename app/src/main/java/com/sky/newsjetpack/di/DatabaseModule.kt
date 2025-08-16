package com.sky.newsjetpack.di

import android.content.Context
import androidx.room.Room
import com.sky.newsjetpack.data.local.NewsDatabase
import com.sky.newsjetpack.data.local.dao.FavouriteDao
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
    fun provideDatabase(@ApplicationContext context: Context): NewsDatabase {
        return Room.databaseBuilder(
            context,
            NewsDatabase::class.java,
            "favourite_db"
        ).build()
    }

    @Provides
    fun provideFavouriteDao(database: NewsDatabase): FavouriteDao {
        return database.favouriteDao()
    }
}
