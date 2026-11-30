package com.practicum.movieapi.ui.poster

import android.os.Bundle
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity
import com.practicum.movieapi.Creator
import com.practicum.movieapi.R
import com.practicum.movieapi.presentation.movies.PosterController

class PosterActivity : AppCompatActivity() {

    private lateinit var posterController: PosterController

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_poster)

        // 2. Находим View — это ответственность Activity
        val posterView = findViewById<ImageView>(R.id.poster)

        // 3. Создаём контроллер — передаём готовый View
        posterController = Creator.providePosterController(posterView, this)

        // 4. Запускаем логику
        posterController.loadPoster()
    }
}