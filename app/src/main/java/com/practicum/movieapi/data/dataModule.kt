package com.practicum.movieapi.data

import org.koin.dsl.module
import com.practicum.movieapi.data.network.RetrofitNetworkClient
import org.koin.android.ext.koin.androidContext

val dataModule = module {
    single<NetworkClient> { RetrofitNetworkClient(androidContext()) }
    single <MoviesRepository> { MoviesRepositoryImpl(get<NetworkClient>()) } // внедряет LocalDataSource и RemoteDataSource
}