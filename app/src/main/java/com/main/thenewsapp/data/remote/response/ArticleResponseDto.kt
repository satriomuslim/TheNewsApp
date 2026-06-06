package com.main.thenewsapp.data.remote.response

data class ArticleResponseDto(
    val status: String,
    val totalResults: Int,
    val articles: List<ArticleDto>
)