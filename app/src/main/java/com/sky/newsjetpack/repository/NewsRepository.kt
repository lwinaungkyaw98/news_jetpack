package com.sky.newsjetpack.repository

import com.sky.newsjetpack.data.Article
import com.sky.newsjetpack.network.ApiResult
import com.sky.newsjetpack.network.ApiService
import javax.inject.Inject

class NewsRepository @Inject constructor(
    private val api: ApiService
) {
    suspend fun getEverything(query: String, from: String, apiKey: String): ApiResult<List<Article>> {
        return try {
            val response = api.getEverything(query, from,"publishedAt", apiKey)
            ApiResult.Success(response.articles)
        } catch (e: Exception) {
            ApiResult.Error(e.localizedMessage ?: "Unknown error", e)
        }
    }

    suspend fun getTopHeadlines(apiKey: String): ApiResult<List<Article>> {
        return try {
            val response = api.getTopHeadlines(apiKey = apiKey)
            ApiResult.Success(response.articles)
        } catch (e: Exception) {
            ApiResult.Error(e.localizedMessage ?: "Unknown error", e)
        }
    }
}
