package com.practicum.movieapi.ui.movies

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.text.Editable
import android.text.TextWatcher
import android.view.View
import android.widget.EditText
import android.widget.ProgressBar
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.practicum.movieapi.Creator
import com.practicum.movieapi.ui.poster.PosterActivity
import com.practicum.movieapi.R
import com.practicum.movieapi.domain.Movie
import com.practicum.movieapi.presentation.movies.MoviesView

class MoviesActivity : AppCompatActivity() , MoviesView {

    companion object {
        private const val CLICK_DEBOUNCE_DELAY = 1000L
    }

    private val adapter = MoviesAdapter { movie ->
        if (clickDebounce()) {
            val intent = Intent(this, PosterActivity::class.java)
            intent.putExtra("poster", movie.image)
            startActivity(intent)
        }
    }

    private var isClickAllowed = true

    private val handler = Handler(Looper.getMainLooper())

    private val moviesSearchPresenter = Creator.provideMoviesSearchPresenter(
        moviesView = this,
        context = this
    )

    private lateinit var queryInput: EditText
    private lateinit var placeholderMessage: TextView
    private lateinit var moviesList: RecyclerView
    private lateinit var progressBar: ProgressBar
    private var textWatcher: TextWatcher? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_movies)

        // Кусочек кода, который был в Presenter
        placeholderMessage = findViewById(R.id.placeholderMessage)
        queryInput = findViewById(R.id.queryInput)
        moviesList = findViewById(R.id.movies)
        progressBar = findViewById(R.id.progressBar)

        moviesList.layoutManager = LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false)
        moviesList.adapter = adapter

        queryInput.addTextChangedListener(
           object : TextWatcher {
                override fun beforeTextChanged(
                    s: CharSequence?,
                    start: Int,
                    count: Int,
                    after: Int
                ) {
                }

                override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                    moviesSearchPresenter.searchDebounce(
                        changedText = s?.toString() ?: ""
                    )
                }

                override fun afterTextChanged(s: Editable?) {}
            }
        )

    }

override fun onDestroy() {
    super.onDestroy()
    textWatcher?.let { queryInput.removeTextChangedListener(it) }
    moviesSearchPresenter.onDestroy()
}

    private fun clickDebounce() : Boolean {
        val current = isClickAllowed
        if (isClickAllowed) {
            isClickAllowed = false
            handler.postDelayed({ isClickAllowed = true }, CLICK_DEBOUNCE_DELAY)
        }
        return current
    }
// Добавляем методы для изменения видимости UI-элементов

override fun showPlaceholderMessage(isVisible: Boolean) {
    placeholderMessage.visibility = if (isVisible) View.VISIBLE else View.GONE
}

override fun showMoviesList(isVisible: Boolean) {
    moviesList.visibility = if (isVisible) View.VISIBLE else View.GONE
}

override fun showProgressBar(isVisible: Boolean) {
    progressBar.visibility = if (isVisible) View.VISIBLE else View.GONE
}
override fun changePlaceholderText(newPlaceholderText: String) {
    placeholderMessage.text = newPlaceholderText
}

override fun updateMoviesList(newMoviesList: List<Movie>) {
    adapter.movies.clear()
    adapter.movies.addAll(newMoviesList)
    adapter.notifyDataSetChanged()
}

override fun showMessage(message: String) {
    Toast.makeText(this, message, Toast.LENGTH_LONG).show()
}

}