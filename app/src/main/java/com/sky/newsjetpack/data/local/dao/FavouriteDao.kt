package com.sky.newsjetpack.data.local.dao

import androidx.room.*
import com.sky.newsjetpack.data.local.entity.FavouriteEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface FavouriteDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(fav: FavouriteEntity)

    @Query("DELETE FROM favourites WHERE title = :title")
    suspend fun deleteByTitle(title: String)

    @Query("SELECT * FROM favourites")
    fun getAllFavourites(): Flow<List<FavouriteEntity>>

    @Query("SELECT EXISTS(SELECT 1 FROM favourites WHERE title = :title LIMIT 1)")
    fun isFavourite(title: String): Flow<Boolean>

    @Query("SELECT * FROM favourites WHERE title LIKE '%' || :query || '%'")
    fun searchFavourites(query: String): Flow<List<FavouriteEntity>>
}
