package com.main.thenewsapp.di

import com.chuckerteam.chucker.api.ChuckerInterceptor
import com.main.thenewsapp.data.remote.api.NewsApi
import okhttp3.Interceptor
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

val networkModule = module {
    single {
        val logging = HttpLoggingInterceptor().apply { level = HttpLoggingInterceptor.Level.BODY }
        val authInterceptor = Interceptor { chain ->
            val request = chain.request().newBuilder()
                .addHeader("X-Api-Key", "eeb0bc6a70cb45f9b95d8e2238c0679d")
                .build()
            chain.proceed(request)
        }

        OkHttpClient.Builder()
            .addInterceptor(logging)
            .addInterceptor(authInterceptor)
            .addInterceptor(ChuckerInterceptor(androidContext()))
            .build()
    }

    single {
        Retrofit.Builder()
                .baseUrl("https://newsapi.org/v2/")
            .client(get())
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(NewsApi::class.java)
    }
}