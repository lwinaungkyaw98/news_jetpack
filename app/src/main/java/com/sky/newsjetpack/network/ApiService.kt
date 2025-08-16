package com.sky.newsjetpack.network

import com.sky.newsjetpack.data.NewsResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface ApiService{
    @GET("v2/everything")
    suspend fun getEverything(
        @Query("q") query: String,
        @Query("from") fromDate: String,
        @Query("sortBy") sortBy: String,
        @Query("apiKey") apiKey: String
    ): NewsResponse

    @GET("v2/top-headlines")
    suspend fun getTopHeadlines(
        @Query("country") country: String = "us",
        @Query("category") category: String = "business",
        @Query("apiKey") apiKey: String
    ): NewsResponse
}