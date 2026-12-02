package com.practicum.movieapi.presentation.movies

import com.practicum.movieapi.domain.MovieDetails

sealed interface AboutState {

    data class Content(
        val movie: MovieDetails
    ) : AboutState

    data class Error(
        val message: String
    ) : AboutState

}