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
import com.practicum.movieapi.databinding.ActivityMoviesBinding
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
    private lateinit var binding: ActivityMoviesBinding
    private var textWatcher: TextWatcher? = null
    private var isClickAllowed = true

    private val handler = Handler(Looper.getMainLooper())

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMoviesBinding.inflate(layoutInflater)
        setContentView(binding.root)


        binding.movies.layoutManager = LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false)
        binding.movies.adapter = adapter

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
        textWatcher?.let { binding.queryInput.addTextChangedListener(it) }
    }

override fun onDestroy() {
    super.onDestroy()
    textWatcher?.let { binding.queryInput.removeTextChangedListener(it) }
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

    fun showLoading() {
        binding.movies.visibility = View.GONE
        binding.placeholderMessage.visibility = View.GONE
        binding.progressBar.visibility = View.VISIBLE
    }

    fun showContent(moviesList: List<Movie>) {
        binding.movies.visibility = View.VISIBLE
        binding.placeholderMessage.visibility = View.GONE
        binding.progressBar.visibility = View.GONE

        adapter.movies.clear()
        adapter.movies.addAll(moviesList)
        adapter.notifyDataSetChanged()
    }

    fun showError(errorMessage: String) {
        binding.movies.visibility = View.GONE
        binding.placeholderMessage.visibility = View.VISIBLE
        binding.progressBar.visibility = View.GONE

        binding.placeholderMessage.text = errorMessage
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