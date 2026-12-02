package com.practicum.movieapi.app

import android.app.Application
import com.practicum.movieapi.data.dataModule
import com.practicum.movieapi.domain.domainModule
import com.practicum.movieapi.ui.viewModelModule
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin

class MoviesApplication : Application() {
  //  var moviesSearchPresenter: MoviesSearchPresenter? = null

    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidContext(this@MoviesApplication)
            modules(
                dataModule,
                domainModule,
                viewModelModule
            )
        }
    }

}