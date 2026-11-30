package com.practicum.movieapi.data.dto

import com.practicum.movieapi.domain.Movie

class MoviesSearchResponse(val searchType: String,
                           val expression: String,
                           val results: List<MovieDto>) : Response()