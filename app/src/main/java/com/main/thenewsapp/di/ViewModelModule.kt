package com.main.thenewsapp.di

import com.main.thenewsapp.presentation.article.ArticleViewModel
import com.main.thenewsapp.presentation.home.HomeViewModel
import com.main.thenewsapp.presentation.source.SourceViewModel
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module

val viewModelModule = module {
     viewModel { HomeViewModel(get()) }
     viewModel { parameters -> ArticleViewModel(get(), sourceId = parameters.get()) }
     viewModel { parameters -> SourceViewModel(get(), category = parameters.get()) }
}