package com.main.thenewsapp.data.remote.api

import com.main.thenewsapp.data.remote.response.ArticleResponseDto
import com.main.thenewsapp.data.remote.response.SourceResponseDto
import retrofit2.http.GET
import retrofit2.http.Query

interface NewsApi {

    @GET("top-headlines")
    suspend fun getTopHeadlines(
        @Query("category") category: String,
        @Query("country") country: String = "us"
    ): ArticleResponseDto

    @GET("top-headlines/sources")
    suspend fun getSources(
        @Query("category") category: String
    ): SourceResponseDto

    @GET("everything")
    suspend fun getArticles(
        @Query("sources") sources: String,
        @Query("q") query: String? = null,
        @Query("page") page: Int,
        @Query("pageSize") pageSize: Int = 20
    ): ArticleResponseDto
}