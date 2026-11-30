package com.practicum.movieapi.presentation.movies

import android.app.Activity
import android.content.Context
import android.widget.ImageView
import com.bumptech.glide.Glide


class PosterController(
    private val posterView: ImageView,
    private val context: Context
)
{
    fun loadPoster() {
        val url = context.intent?.getStringExtra("poster") ?: ""
        Glide.with(context)
            .load(url)
            .into(posterView)
    }
}


