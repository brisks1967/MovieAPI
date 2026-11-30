package com.practicum.movieapi.ui.movies

import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.practicum.movieapi.domain.Movie

class MoviesAdapter (
    private val onMovieClick: (Movie) -> Unit
) : RecyclerView.Adapter<MovieViewHolder>(){

    var movies = ArrayList<Movie>()

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MovieViewHolder {
        return MovieViewHolder.from(parent) // Используем фабричный метод из companion object
    }

    override fun onBindViewHolder(holder: MovieViewHolder, position: Int) {
        val movie = movies[position]
        holder.bind(movie)
        holder.itemView.setOnClickListener { // Настраиваем клик через itemView
            onMovieClick(movie)
        }
    }

    override fun getItemCount(): Int = movies.size
}