package com.practicum.movieapi.ui.poster

import android.os.Bundle
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.bumptech.glide.Glide
import com.practicum.movieapi.R
import com.practicum.movieapi.databinding.ActivityMoviesBinding
import com.practicum.movieapi.databinding.ActivityPosterBinding

import com.practicum.movieapi.viewmodel.PosterViewModel

class PosterActivity : AppCompatActivity(){
    private lateinit var binding: ActivityPosterBinding

    private var viewModel: PosterViewModel? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityPosterBinding.inflate(layoutInflater)
        setContentView(binding.root)


        val imageUrl = intent.extras?.getString("poster", "") ?: ""
        viewModel = ViewModelProvider(this, PosterViewModel.getFactory(imageUrl))
            .get(PosterViewModel::class.java)

        viewModel?.observeUrl()?.observe(this) {
            showPoster(it)
        }

    }

     fun showPoster(url: String) {

        Glide.with(this)
            .load(url)
            .into(binding.poster)
    }
}