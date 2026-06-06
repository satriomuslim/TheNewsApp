package com.main.thenewsapp.data.remote.response

data class SourceResponseDto(
    val status: String,
    val sources: List<SourceDto>
)