package com.main.thenewsapp.data.remote.response

data class SourceDto(
    val id: String,
    val name: String,
    val description: String,
    val url: String,
    val category: String,
    val language: String,
    val country: String
)