package com.sky.newsjetpack.repository

import com.sky.newsjetpack.data.local.dao.FavouriteDao
import com.sky.newsjetpack.data.local.entity.FavouriteEntity
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

class FavouriteRepository @Inject constructor(
    private val dao: FavouriteDao
) {
    suspend fun insertFavourite(fav: FavouriteEntity) = dao.insert(fav)
    suspend fun deleteFavourite(title: String) = dao.deleteByTitle(title)
    fun getAllFavourites(): Flow<List<FavouriteEntity>> = dao.getAllFavourites()

    fun isFavourite(title: String): Flow<Boolean> = dao.isFavourite(title)

    fun searchFavourites(query: String): Flow<List<FavouriteEntity>> =
        dao.searchFavourites(query)
}
