package com.practicum.movieapi.ui.poster

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.bumptech.glide.Glide
import com.practicum.movieapi.databinding.ActivityPosterBinding
import com.practicum.movieapi.viewmodel.MoviesViewModel

import com.practicum.movieapi.viewmodel.PosterViewModel
import org.koin.android.ext.android.inject
import org.koin.core.parameter.parametersOf
import kotlin.getValue

class DetailsActivity : AppCompatActivity(){
    private lateinit var binding: ActivityPosterBinding

    // private var viewModel: PosterViewModel? = null
    private val viewModel: PosterViewModel by inject {
        parametersOf(
            intent.extras?.getString("poster", "") ?: ""
        )
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityPosterBinding.inflate(layoutInflater)
        setContentView(binding.root)


  //      val imageUrl = intent.extras?.getString("poster", "") ?: ""
 //       viewModel = ViewModelProvider(this, PosterViewModel.getFactory(imageUrl))
//            .get(PosterViewModel::class.java)

        viewModel.observeUrl().observe(this) {
            showPoster(it)
        }

    }

     fun showPoster(url: String) {

        Glide.with(this)
            .load(url)
            .into(binding.poster)
    }
}