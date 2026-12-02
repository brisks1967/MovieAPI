package com.practicum.movieapi.ui

import com.practicum.movieapi.viewmodel.AboutViewModel
import com.practicum.movieapi.viewmodel.MoviesViewModel
import com.practicum.movieapi.viewmodel.PosterViewModel
import org.koin.android.ext.koin.androidContext
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module


val viewModelModule = module {

    viewModel  {
        MoviesViewModel(androidContext())
    }

    viewModel {(movieId: String) ->  AboutViewModel(movieId, get()) }


    viewModel {(posterUrl: String) ->    PosterViewModel(posterUrl)}


}