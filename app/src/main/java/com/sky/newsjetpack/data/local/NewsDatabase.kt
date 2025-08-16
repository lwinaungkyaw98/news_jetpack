package com.sky.newsjetpack.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.sky.newsjetpack.data.local.dao.FavouriteDao
import com.sky.newsjetpack.data.local.entity.FavouriteEntity

@Database(entities = [FavouriteEntity::class], version = 1, exportSchema = false)
abstract class NewsDatabase : RoomDatabase() {
    abstract fun favouriteDao(): FavouriteDao
}

