package com.main.thenewsapp.presentation.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.main.thenewsapp.domain.model.Article
import com.main.thenewsapp.domain.repository.NewsRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class HomeViewModel(private val repository: NewsRepository) : ViewModel() {

    private val _articles = MutableStateFlow<List<Article>>(emptyList())
    val articles: StateFlow<List<Article>> = _articles.asStateFlow()

    private val _categories = MutableStateFlow<List<String>>(emptyList())
    val categories: StateFlow<List<String>> = _categories.asStateFlow()

    init {
        val officialCategories = repository.getCategories()
        _categories.value = officialCategories

        if (officialCategories.isNotEmpty()) {
            fetchArticlesByCategory(officialCategories.first())
        }
    }

    fun fetchArticlesByCategory(category: String) {
        viewModelScope.launch {
            val queryCategory = category.lowercase()

            repository.getArticlesForHome(queryCategory)
                .onSuccess { newArticles ->
                    _articles.value = newArticles
                }
                .onFailure {

                }
        }
    }
}