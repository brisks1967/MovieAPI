package com.practicum.movieapi.ui.movies

import android.content.Context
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
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.practicum.movieapi.Creator
import com.practicum.movieapi.MoviesApplication
import com.practicum.movieapi.ui.poster.PosterActivity
import com.practicum.movieapi.R
import com.practicum.movieapi.domain.Movie

import com.practicum.movieapi.presentation.movies.MoviesState

import com.practicum.movieapi.viewmodel.MoviesViewModel

class MoviesActivity : AppCompatActivity(){

    companion object {
        private const val CLICK_DEBOUNCE_DELAY = 1000L

    }
    private var viewModel: MoviesViewModel? = null
    private val adapter = MoviesAdapter { movie ->
        if (clickDebounce()) {
            val intent = Intent(this, PosterActivity::class.java)
            intent.putExtra("poster", movie.image)
            startActivity(intent)
        }
    }

    private lateinit var queryInput: EditText
    private lateinit var placeholderMessage: TextView
    private lateinit var movies: RecyclerView
    private lateinit var progressBar: ProgressBar
    private var textWatcher: TextWatcher? = null
    private var isClickAllowed = true

    private val handler = Handler(Looper.getMainLooper())

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_movies)

        // Кусочек кода, который был в Presenter
        placeholderMessage = findViewById(R.id.placeholderMessage)
        queryInput = findViewById(R.id.queryInput)
        movies = findViewById(R.id.movies)
        progressBar = findViewById(R.id.progressBar)

        movies.layoutManager = LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false)
        movies.adapter = adapter

   /*moviesSearchPresenter = (this.application as? MoviesApplication)?.moviesSearchPresenter


        if (moviesSearchPresenter == null) {
            moviesSearchPresenter = Creator.provideMoviesSearchPresenter(
                context = this )
            (this.application as? MoviesApplication)?.moviesSearchPresenter = moviesSearchPresenter
        }

        moviesSearchPresenter?.attachView(this)
*/

        viewModel = ViewModelProvider(this, MoviesViewModel.getFactory())
            .get(MoviesViewModel::class.java)

        viewModel?.observeState()?.observe(this) {
            render(it)
        }
        viewModel?.observeShowToast()?.observe(this) {message ->
            if (!message.isNullOrBlank()) {
                showToast(this, message)
            } // this — контекст, it — текст из LiveData
        }


        textWatcher = object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) { }
            override fun afterTextChanged(s: Editable?) { }
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                viewModel?.searchDebounce(
                    changedText = s?.toString() ?: ""
                )
            }
        }
        textWatcher?.let { queryInput.addTextChangedListener(it) }


            /*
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
                    moviesSearchPresenter?.searchDebounce(
                        changedText = s?.toString() ?: ""
                    )
                }

                override fun afterTextChanged(s: Editable?) {}
            }
        )
*/


    }

override fun onDestroy() {
    super.onDestroy()
    textWatcher?.let { queryInput.removeTextChangedListener(it) }
}

    private fun clickDebounce() : Boolean {
        val current = isClickAllowed
        if (isClickAllowed) {
            isClickAllowed = false
            handler.postDelayed({ isClickAllowed = true }, CLICK_DEBOUNCE_DELAY)
        }
        return current
    }

/*
    override fun onPause() {
        super.onPause()
        moviesSearchPresenter?.detachView()
    }

    override fun onStop() {
        super.onStop()
        moviesSearchPresenter?.detachView()
    }

    override fun onStart() {
        super.onStart()
        moviesSearchPresenter?.attachView(this)
    }

    override fun onResume() {
        super.onResume()
        moviesSearchPresenter?.attachView(this)
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        moviesSearchPresenter?.detachView()
    }
*/

// Добавляем методы для изменения видимости UI-элементов

    fun showLoading() {
        movies.visibility = View.GONE
        placeholderMessage.visibility = View.GONE
        progressBar.visibility = View.VISIBLE
    }

    fun showContent(moviesList: List<Movie>) {
        movies.visibility = View.VISIBLE
        placeholderMessage.visibility = View.GONE
        progressBar.visibility = View.GONE

        adapter.movies.clear()
        adapter.movies.addAll(moviesList)
        adapter.notifyDataSetChanged()
    }

    fun showError(errorMessage: String) {
        movies.visibility = View.GONE
        placeholderMessage.visibility = View.VISIBLE
        progressBar.visibility = View.GONE

        placeholderMessage.text = errorMessage
    }

    fun showEmpty(emptyMessage: String) {
        showError(emptyMessage)
    }

  fun showToast(context: Context, message: String){
        Toast.makeText(context, message, Toast.LENGTH_LONG).show()
    }

//Создание - состояния экрана
 fun render(state: MoviesState) {
    when (state) {
        is MoviesState.Loading -> showLoading()
        is MoviesState.Content -> showContent(state.movies)
        is MoviesState.Error -> showError(state.errorMessage)
        is MoviesState.Empty -> showEmpty(state.message)
    }
}


}