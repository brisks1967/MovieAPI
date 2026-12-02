package com.practicum.movieapi.domain

import com.practicum.movieapi.data.MoviesRepository
import org.koin.dsl.module

val domainModule = module {
    single <MoviesRepository> { get() } // получает реализацию из dataModule
    single { MoviesInteractor(get()) } // получает MoviesRepository
}