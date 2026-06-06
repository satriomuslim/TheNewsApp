package com.main.thenewsapp.presentation.source

import com.main.thenewsapp.domain.model.NewsSource

sealed class SourceUiState {
    object Loading : SourceUiState()
    data class Success(val sources: List<NewsSource>) : SourceUiState()
    data class Error(val message: String) : SourceUiState()
}