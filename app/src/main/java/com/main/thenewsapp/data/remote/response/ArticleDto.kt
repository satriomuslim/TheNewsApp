package com.main.thenewsapp.data.remote.response

data class ArticleDto(
    val source: SourceRefDto,
    val author: String?,
    val title: String,
    val description: String?,
    val url: String,
    val urlToImage: String?,
    val publishedAt: String,
    val content: String?
)