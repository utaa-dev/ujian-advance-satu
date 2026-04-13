package com.example.happenix.viewmodel

import androidx.lifecycle.ViewModel
import com.example.happenix.data.remote.repository.EventRepository

class EventViewModel(private val repo: EventRepository) : ViewModel() {
    fun getUpcomingEvents() = repo.getUpcomingEvents()
    fun getFinishedEvents() = repo.getFinishedEvents()
}