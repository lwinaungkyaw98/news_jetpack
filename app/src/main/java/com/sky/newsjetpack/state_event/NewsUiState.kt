package com.sky.newsjetpack.state_event

import com.sky.newsjetpack.data.Article

data class NewsUiState(
    val isLoading: Boolean = false,
    val articles: List<Article> = emptyList(),
    val recommends: List<Article> = emptyList(),
    val errorMessage: String? = null
)
