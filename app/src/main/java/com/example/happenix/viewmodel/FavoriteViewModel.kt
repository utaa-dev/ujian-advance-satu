package com.example.happenix.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.happenix.data.remote.repository.EventRepository
import kotlinx.coroutines.launch

class FavoriteViewModel(private val repo: EventRepository) : ViewModel() {
    fun getFavorites() = repo.getFavoriteEvents()
    fun setFavorite(id: Int, state: Boolean) {
        viewModelScope.launch {
            repo.setFavorite(id, state)
        }
    }
}