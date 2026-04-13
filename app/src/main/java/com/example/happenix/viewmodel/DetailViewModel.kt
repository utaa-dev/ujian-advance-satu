package com.example.happenix.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.happenix.data.remote.repository.EventRepository
import kotlinx.coroutines.launch

class DetailViewModel(private val repo: EventRepository) : ViewModel() {
    fun getDetailEvent(id: Int) = repo.getDetailEvent(id)

    fun setFavorite(id: Int, state: Boolean) {
        viewModelScope.launch {
            repo.setFavorite(id, state)
        }
    }

    suspend fun isFavorite(id: Int): Boolean {
        return repo.isFavorite(id)
    }

}
