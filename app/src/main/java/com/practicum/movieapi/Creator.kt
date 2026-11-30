package com.practicum.movieapi


import android.content.Context
import com.practicum.movieapi.domain.MoviesInteractor
import com.practicum.movieapi.domain.MoviesInteractorImpl
import com.practicum.movieapi.data.MoviesRepository
import com.practicum.movieapi.data.network.RetrofitNetworkClient
import com.practicum.movieapi.data.MoviesRepositoryImpl


object Creator {
    private fun getMoviesRepository(context: Context): MoviesRepository {
        return MoviesRepositoryImpl(RetrofitNetworkClient(context))
    }

    fun provideMoviesInteractor(context: Context): MoviesInteractor {
        return MoviesInteractorImpl(getMoviesRepository(context))
    }


}