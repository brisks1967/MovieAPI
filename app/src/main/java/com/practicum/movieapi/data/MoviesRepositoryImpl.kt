package com.practicum.movieapi.data

import com.practicum.movieapi.data.dto.MoviesSearchResponse
import com.practicum.movieapi.data.network.MoviesSearchRequest
import com.practicum.movieapi.domain.Movie
import com.practicum.movieapi.data.MoviesRepository
import com.practicum.movieapi.data.dto.MovieDetailsResponse
import com.practicum.movieapi.data.network.MovieDetailsRequest
import com.practicum.movieapi.domain.Resource
import com.practicum.movieapi.domain.MovieDetails


class MoviesRepositoryImpl(private val networkClient: NetworkClient) : MoviesRepository {

    override fun searchMovies(expression: String): Resource<List<Movie>> {
        val response = networkClient.doRequest(MoviesSearchRequest(expression))

        return when (response.resultCode) {
            -1 -> Resource.Error("Проверьте подключение к интернету")

            200 -> {
                val searchResponse = response as? MoviesSearchResponse

                // Создаем пустой список стандартным способом
              val movies: MutableList<Movie> = mutableListOf()


                // Если результаты есть, проходим по ним обычным циклом
                if (searchResponse != null && searchResponse.results != null) {
                    for (item in searchResponse.results) {
                        movies.add(
                            Movie(
                                id = item.id,
                                resultType = item.resultType,
                                image = item.image,
                                title = item.title,
                                description = item.description
                            )
                        )
                    }
                }

                Resource.Success(movies)
            }

            else -> Resource.Error("Ошибка сервера")
        }
    }
    override fun getMovieDetails(movieId: String): Resource<MovieDetails> {
        val response = networkClient.doRequest(MovieDetailsRequest(movieId))
        return when (response.resultCode) {
            -1 -> {
                Resource.Error("Проверьте подключение к интернету")
            }
            200 -> {
                with(response as MovieDetailsResponse) {
                    Resource.Success(
                        MovieDetails(
                            id = id,
                            title = title,
                            imDbRating = imDbRating,
                            year = year,
                            countries = countries,
                            genres = genres,
                            directors = directors,
                            writers = writers,
                            stars = stars,
                            plot = plot,
                        )
                    )
                }
            }
            else -> {
                Resource.Error("Ошибка сервера")

            }
        }
    }
}