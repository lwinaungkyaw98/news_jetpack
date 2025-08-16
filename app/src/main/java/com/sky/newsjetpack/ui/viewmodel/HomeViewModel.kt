package com.sky.newsjetpack.ui.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sky.newsjetpack.data.Article
import com.sky.newsjetpack.network.ApiResult
import com.sky.newsjetpack.repository.NewsRepository
import com.sky.newsjetpack.state_event.NewsUiEvent
import com.sky.newsjetpack.state_event.NewsUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.launch
import javax.inject.Inject
import javax.inject.Named

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val repository: NewsRepository,
    @Named("NewsApiKey") private val apiKey: String
) : ViewModel() {

    var uiState by mutableStateOf(NewsUiState())
        private set

    private val _eventFlow = MutableSharedFlow<NewsUiEvent>()
    val eventFlow = _eventFlow.asSharedFlow()

    init {
        fetchNews()
        fetchRecommend()
    }
    private fun fetchNews() {
        viewModelScope.launch {
            uiState = uiState.copy(isLoading = true, errorMessage = null)

            when (val result = repository.getEverything("tesla", "2025-08-13", apiKey)) {
                is ApiResult.Success -> {
                    uiState = uiState.copy(isLoading = false, articles = result.data)
                }
                is ApiResult.Error -> {
                    uiState = uiState.copy(isLoading = false, errorMessage = result.message)
                    _eventFlow.emit(NewsUiEvent.ShowSnackbar(result.message))
                }
                ApiResult.Loading -> {
                    // but you *could* model it this way if using Flow
                }
            }
        }
    }

    private fun fetchRecommend() {
        viewModelScope.launch {

            when (val result = repository.getTopHeadlines(apiKey)) {
                is ApiResult.Success -> {
                    uiState = uiState.copy(isLoading = false, recommends = result.data)
                }
                is ApiResult.Error -> {
                    uiState = uiState.copy(isLoading = false, errorMessage = result.message)
                    _eventFlow.emit(NewsUiEvent.ShowSnackbar(result.message))
                }
                ApiResult.Loading -> {
                    // but you *could* model it this way if using Flow
                }
            }
        }
    }

    fun onArticleClicked(article: Article) {
        viewModelScope.launch {
            _eventFlow.emit(NewsUiEvent.NavigateToDetails(article))
        }
    }

    fun onSearchClicked(){
        viewModelScope.launch {
            _eventFlow.emit(NewsUiEvent.NavigateToSearch)
        }
    }

    fun onNotificationClicked(){
        viewModelScope.launch {
            _eventFlow.emit(NewsUiEvent.NavigateToNotification)
        }
    }
}
