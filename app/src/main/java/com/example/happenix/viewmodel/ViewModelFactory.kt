package com.example.happenix.viewmodel

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.happenix.data.remote.repository.EventRepository
import com.example.happenix.di.EventInjection

class ViewModelFactory private constructor(
    private val repo: EventRepository
) : ViewModelProvider.NewInstanceFactory() {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return when {

            modelClass.isAssignableFrom(EventViewModel::class.java) ->
                EventViewModel(repo) as T

            modelClass.isAssignableFrom(DetailViewModel::class.java) ->
                DetailViewModel(repo) as T

            modelClass.isAssignableFrom(FavoriteViewModel::class.java) ->
                FavoriteViewModel(repo) as T

            else -> throw IllegalArgumentException("Unknown ViewModel")
        }
    }

    companion object {
        fun getInstance(context: Context): ViewModelFactory {
            val repo = EventInjection.provideRepository(context)
            return ViewModelFactory(repo)
        }
    }
}