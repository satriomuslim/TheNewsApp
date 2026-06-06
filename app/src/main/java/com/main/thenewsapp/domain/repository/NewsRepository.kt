package com.main.thenewsapp.domain.repository

import androidx.paging.PagingData
import com.main.thenewsapp.domain.model.Article
import com.main.thenewsapp.domain.model.NewsSource
import kotlinx.coroutines.flow.Flow

interface NewsRepository {

    fun getCategories(): List<String>
    suspend fun getNewsSources(category: String): Result<List<NewsSource>>
    fun getArticles(sourceId: String, query: String): Flow<PagingData<Article>>
    suspend fun getArticlesForHome(category: String): Result<List<Article>>
}