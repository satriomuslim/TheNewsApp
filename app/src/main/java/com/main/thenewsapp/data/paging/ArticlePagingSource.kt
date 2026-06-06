package com.main.thenewsapp.data.paging

import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.main.thenewsapp.data.remote.api.NewsApi
import com.main.thenewsapp.domain.model.Article
import retrofit2.HttpException
import java.io.IOException

class ArticlePagingSource(
    private val api: NewsApi,
    private val sourceId: String,
    private val query: String
) : PagingSource<Int, Article>() {
    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, Article> {
        val position = params.key ?: 1
        return try {
            val searchQuery = query.trim().ifEmpty { null }

            val response = api.getArticles(
                sources = sourceId,
                query = searchQuery,
                page = position,
                pageSize = params.loadSize
            )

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

            val isEndOfPaginationReached = articles.isEmpty() || (position * params.loadSize) >= 100

            LoadResult.Page(
                data = articles,
                prevKey = if (position == 1) null else position - 1,
                nextKey = if (isEndOfPaginationReached) null else position + 1
            )
        } catch (exception: IOException) {
            LoadResult.Error(exception)
        } catch (exception: HttpException) {
            LoadResult.Error(exception)
        }
    }

    override fun getRefreshKey(state: PagingState<Int, Article>): Int? {
        return state.anchorPosition?.let { anchorPosition ->
            state.closestPageToPosition(anchorPosition)?.prevKey?.plus(1)
                ?: state.closestPageToPosition(anchorPosition)?.nextKey?.minus(1)
        }
    }
}