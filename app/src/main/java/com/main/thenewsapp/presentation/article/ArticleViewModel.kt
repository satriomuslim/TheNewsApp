package com.main.thenewsapp.presentation.article

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.PagingData
import androidx.paging.cachedIn
import com.main.thenewsapp.domain.model.Article
import com.main.thenewsapp.domain.repository.NewsRepository
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.*

@OptIn(ExperimentalCoroutinesApi::class, FlowPreview::class)
class ArticleViewModel(
    private val repository: NewsRepository,
    private val sourceId: String
) : ViewModel() {

    private val _searchQuery = MutableStateFlow("")
    val searchQuery = _searchQuery.asStateFlow()

    val articlesFlow: Flow<PagingData<Article>> = _searchQuery
        .debounce(500)
        .flatMapLatest { query ->
            repository.getArticles(sourceId, query)
        }.cachedIn(viewModelScope)

    fun onSearchQueryChanged(query: String) {
        _searchQuery.value = query
    }
}