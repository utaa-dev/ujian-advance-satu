package com.example.happenix.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.switchMap
import com.example.happenix.data.local.entity.EventEntity
import com.example.happenix.data.remote.repository.EventRepository
import com.example.happenix.data.remote.repository.Result

class EventViewModel(private val repo: EventRepository) : ViewModel() {

    private val _searchQuery = MutableLiveData<String>()
    
    val searchResults: LiveData<Result<List<EventEntity>>> = _searchQuery.switchMap { query ->
        repo.searchEvents(query)
    }

    fun searchEvents(query: String) {
        _searchQuery.value = query
    }

    fun getUpcomingEvents() = repo.getUpcomingEvents()
    fun getFinishedEvents() = repo.getFinishedEvents()
}
