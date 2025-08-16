package com.sky.newsjetpack.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sky.newsjetpack.data.Article
import com.sky.newsjetpack.data.local.entity.FavouriteEntity
import com.sky.newsjetpack.repository.FavouriteRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class DetailViewModel @Inject constructor(
    private val repository: FavouriteRepository
) : ViewModel() {

    private val _uiEvent = Channel<String>() // holds snackbar messages
    val uiEvent = _uiEvent.receiveAsFlow()

    fun addFavourite(art: Article) {
        viewModelScope.launch {
            repository.insertFavourite(FavouriteEntity(title = art.title, description = art.description?:"", content = art.content?:"", urlToImage = art.urlToImage?:"", publishedAt = art.publishedAt))
            _uiEvent.send("Added to favourites ✅")
        }
    }

    fun removeFavourite(title : String) {
        viewModelScope.launch {
            repository.deleteFavourite(title)
            _uiEvent.send("Removed from favourites ❌")
        }
    }

    fun isFavourite(title: String): StateFlow<Boolean> {
        return repository.isFavourite(title)
            .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), false)
    }
}
