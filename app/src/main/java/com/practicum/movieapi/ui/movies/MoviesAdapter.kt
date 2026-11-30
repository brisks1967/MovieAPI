package com.practicum.movieapi.ui.movies

import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.practicum.movieapi.domain.Movie

class MoviesAdapter (
    private val onMovieClick: (Movie) -> Unit
) : RecyclerView.Adapter<MovieViewHolder>(){

    var movies = ArrayList<Movie>()

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MovieViewHolder =
        MovieViewHolder(parent)

    override fun onBindViewHolder(holder: MovieViewHolder, position: Int) {
        holder.bind(movies.get(position)) {
            onMovieClick(it)  // вызов callback при клике
        }
    }

    override fun getItemCount(): Int = movies.size
}