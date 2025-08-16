package com.sky.newsjetpack.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sky.newsjetpack.data.local.entity.FavouriteEntity
import com.sky.newsjetpack.repository.FavouriteRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

@HiltViewModel
class FavouriteVideModel @Inject constructor(
    private val repository: FavouriteRepository
) : ViewModel() {

    private val _favourites: StateFlow<List<FavouriteEntity>> =
        repository.getAllFavourites()
            .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val favourites: StateFlow<List<FavouriteEntity>> = _favourites
}