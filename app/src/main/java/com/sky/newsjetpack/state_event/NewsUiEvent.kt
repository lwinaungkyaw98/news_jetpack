package com.sky.newsjetpack.state_event

import com.sky.newsjetpack.data.Article

sealed class NewsUiEvent {
    data class ShowSnackbar(val message: String) : NewsUiEvent()
    data class NavigateToDetails(val article: Article) : NewsUiEvent()
    data object NavigateToSearch : NewsUiEvent()
    data object NavigateToNotification : NewsUiEvent()
    data object MenuClick : NewsUiEvent()
}
