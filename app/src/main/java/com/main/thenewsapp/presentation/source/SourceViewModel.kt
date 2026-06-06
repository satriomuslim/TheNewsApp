package com.main.thenewsapp.presentation.source

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.main.thenewsapp.domain.model.NewsSource
import com.main.thenewsapp.domain.repository.NewsRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class SourceViewModel(
    private val repository: NewsRepository,
    private val category: String
) : ViewModel() {

    private val _searchQuery = MutableStateFlow("")
    val searchQuery = _searchQuery.asStateFlow()

    private val _allSources = MutableStateFlow<List<NewsSource>>(emptyList())
    private val _uiState = MutableStateFlow<SourceUiState>(SourceUiState.Loading)
    val uiState = _uiState.asStateFlow()

    val filteredSources = combine(_allSources, _searchQuery) { sources, query ->
        if (query.isBlank()) sources
        else sources.filter { it.name.contains(query, ignoreCase = true) }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    init {
        fetchSources()
    }

    fun fetchSources() {
        viewModelScope.launch {
            _uiState.value = SourceUiState.Loading
            val result = repository.getNewsSources(category)
            result.onSuccess {
                _allSources.value = it
                _uiState.value = SourceUiState.Success(it)
            }.onFailure {
                _uiState.value = SourceUiState.Error(it.message ?: "Failed to fetch sources")
            }
        }
    }

    fun onSearchQueryChanged(query: String) {
        _searchQuery.value = query
    }
}