package com.main.thenewsapp.di

import com.main.thenewsapp.data.repository.NewsRepositoryImpl
import com.main.thenewsapp.domain.repository.NewsRepository
import org.koin.dsl.module

val repositoryModule = module {
    single<NewsRepository> { NewsRepositoryImpl(get()) }
}