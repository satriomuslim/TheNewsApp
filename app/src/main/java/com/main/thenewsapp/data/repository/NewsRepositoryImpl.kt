package com.main.thenewsapp.data.repository

import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import com.main.thenewsapp.data.paging.ArticlePagingSource
import com.main.thenewsapp.data.remote.api.NewsApi
import com.main.thenewsapp.domain.model.Article
import com.main.thenewsapp.domain.model.NewsSource
import com.main.thenewsapp.domain.repository.NewsRepository
import kotlinx.coroutines.flow.Flow

class NewsRepositoryImpl(
    private val api: NewsApi
) : NewsRepository {

    override fun getCategories(): List<String> {
        return listOf(
            "Business",
            "Entertainment",
            "General",
            "Health",
            "Science",
            "Sports",
            "Technology"
        )
    }

    override suspend fun getNewsSources(category: String): Result<List<NewsSource>> {
        return try {
            val response = api.getSources(category = category.lowercase())

            val sources = response.sources.map { dto ->
                NewsSource(
                    id = dto.id,
                    name = dto.name,
                    description = dto.description,
                    category = dto.category,
                    url = dto.url
                )
            }
            Result.success(sources)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override fun getArticles(sourceId: String, query: String): Flow<PagingData<Article>> {
        return Pager(
            config = PagingConfig(
                pageSize = 20,
                enablePlaceholders = false,
                prefetchDistance = 2
            ),
            pagingSourceFactory = {
                ArticlePagingSource(
                    api = api,
                    sourceId = sourceId,
                    query = query
                )
            }
        ).flow
    }

    override suspend fun getArticlesForHome(category: String): Result<List<Article>> {
        return try {
            val response = api.getTopHeadlines(category = category)

            val articles = response.articles
                .filter { it.title != "[Removed]" }
                .map {
                    Article(
                        title = it.title,
                        description = it.description,
                        url = it.url,
                        urlToImage = it.urlToImage,
                        publishedAt = it.publishedAt,
                        sourceName = it.source.name
                    )
                }
            Result.success(articles)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}