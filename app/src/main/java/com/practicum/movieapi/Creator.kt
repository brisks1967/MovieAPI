package com.practicum.movieapi

import android.app.Activity
import android.content.Context
import android.view.View
import android.widget.ImageView
import com.practicum.movieapi.domain.MoviesInteractor
import com.practicum.movieapi.domain.MoviesInteractorImpl
import com.practicum.movieapi.data.MoviesRepository

import com.practicum.movieapi.data.network.RetrofitNetworkClient
import com.practicum.movieapi.presentation.movies.MoviesSearchPresenter
import com.practicum.movieapi.presentation.movies.PosterController
import com.practicum.movieapi.ui.movies.MoviesAdapter

import com.practicum.movieapi.data.MoviesRepositoryImpl
import com.practicum.movieapi.presentation.movies.MoviesView

object Creator {
    private fun getMoviesRepository(context: Context): MoviesRepository {
        return MoviesRepositoryImpl(RetrofitNetworkClient(context))
    }

    fun provideMoviesInteractor(context: Context): MoviesInteractor {
        return MoviesInteractorImpl(getMoviesRepository(context))
    }
    fun provideMoviesSearchPresenter(
        moviesView: MoviesView,
        context: Context
    ): MoviesSearchPresenter {
        return MoviesSearchPresenter(
            view = moviesView,
            context = context
        )
    }
    fun providePosterController(
        posterView: ImageView,
        context: Context
    ): PosterController {
        return PosterController(posterView, context)
    }
}