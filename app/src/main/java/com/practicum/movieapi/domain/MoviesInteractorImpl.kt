package com.practicum.movieapi.domain

import com.practicum.movieapi.data.MoviesRepository
import com.practicum.movieapi.domain.Resource
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import java.io.IOException
import java.util.concurrent.Executors
import kotlin.coroutines.cancellation.CancellationException

class MoviesInteractorImpl(
    private val repository: MoviesRepository,
    private val coroutineScope: CoroutineScope = CoroutineScope(Dispatchers.IO)
) : MoviesInteractor {

    override fun searchMovies(expression: String, consumer: MoviesInteractor.MoviesConsumer) {
        coroutineScope.launch {
            try {
                when (val resource = repository.searchMovies(expression)) {
                    is Resource.Success<*> -> {
                        @Suppress("UNCHECKED_CAST")
                        val data = resource.data as? List<Movie>
                        consumer.consume(data, null)
                    }

                    is Resource.Error<*> -> {  // ← исправлено
                        val errorMessage = resource.message ?: "Unknown error"
                        consumer.consume(null, errorMessage)
                    }

                }
            } catch (e: IOException) {
                consumer.consume(null, "Network error: ${e.message}")
            } catch (e: CancellationException) {
                // Операция отменена — можно не уведомлять пользователя
            } catch (e: Exception) {
                consumer.consume(null, "Unexpected error: ${e.message}")
            }
        }
    }


    override fun getMoviesDetails(
        movieId: String,
        consumer: MoviesInteractor.MovieDetailsConsumer
    ) {
        coroutineScope.launch {

            try {
                when (val resource = repository.getMovieDetails(movieId)) {
                    is Resource.Success -> {
                        consumer.consume(resource.data, null)
                    }

                    is Resource.Error -> {
                        consumer.consume(null, resource.message)
                    }
                }
            } catch (e: IOException) {
                consumer.consume(null, "Network error: ${e.message}")
            } catch (e: CancellationException) {
            } catch (e: Exception) {
                consumer.consume(null, "Unexpected error: ${e.message}")
            }

        }
    }
}