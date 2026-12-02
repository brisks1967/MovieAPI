package com.practicum.movieapi.data

import com.practicum.movieapi.domain.Movie
import com.practicum.movieapi.domain.MovieDetails
import com.practicum.movieapi.domain.Resource

interface MoviesRepository  {
    fun searchMovies(expression: String): Resource<List<Movie>>
    fun getMovieDetails(movieId: String): Resource<MovieDetails>
}