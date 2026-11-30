package com.practicum.movieapi.ui.poster

import android.os.Bundle
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.bumptech.glide.Glide
import com.practicum.movieapi.R

import com.practicum.movieapi.viewmodel.PosterViewModel

class PosterActivity : AppCompatActivity(){

    // private lateinit var posterPresenter: PosterPresenter
    private var viewModel: PosterViewModel? = null

    private lateinit var poster: ImageView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_poster)

        poster = findViewById(R.id.poster)

        val imageUrl = intent.extras?.getString("poster", "") ?: ""
        viewModel = ViewModelProvider(this, PosterViewModel.getFactory(imageUrl))
            .get(PosterViewModel::class.java)

        viewModel?.observeUrl()?.observe(this) {
            showPoster(it)
        }

  /*      // 1. Достаем данные из Intent ЗДЕСЬ, в Activity
        val url = intent?.getStringExtra("poster") ?: ""

        // 2. Создаем Presenter, передавая себя как View
        posterPresenter = PosterPresenter(this)

        // 3. Запускаем логику, передавая данные
        posterPresenter.loadPoster(url)
        */

    }

     fun showPoster(url: String) {
        val posterView = findViewById<ImageView>(R.id.poster)
        Glide.with(this)
            .load(url)
            .into(posterView)
    }
}