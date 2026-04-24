package com.example.happenix.data.remote.repository

import androidx.lifecycle.LiveData
import androidx.lifecycle.liveData
import androidx.lifecycle.map
import com.example.happenix.data.local.entity.EventEntity
import com.example.happenix.data.local.room.EventDao
import com.example.happenix.data.remote.retrofit.ApiService

class EventRepository(
    private val apiService: ApiService,
    private val eventDao: EventDao
) {

    fun getUpcomingEvents(): LiveData<Result<List<EventEntity>>> = liveData {
        emit(Result.Loading)
        try {
            val response = apiService.getUpcomingEvents()
            val events = response.listEvents.map { event ->
                val existing = eventDao.getEventById(event.id)
                EventEntity(
                    id = event.id,
                    name = event.name,
                    ownerName = event.ownerName,
                    summary = event.summary,
                    imageLogo = event.imageLogo,
                    isFavorite = existing?.isFavorite ?: false,
                    beginTime = event.beginTime,
                    endTime = event.endTime,
                    cityName = event.cityName,
                    category = event.category,
                    quota = event.quota,
                    registrants = event.registrants,
                    description = event.description,
                    mediaCover = event.mediaCover,
                    isUpcoming = true
                )
            }
            eventDao.insertAll(events)
        } catch (e: Exception) {
            emit(Result.Error(e.message.toString()))
        }
        emitSource(
            eventDao.getUpcomingEvents().map { Result.Success(it) }
        )
    }

    fun getFinishedEvents(): LiveData<Result<List<EventEntity>>> = liveData {
        emit(Result.Loading)
        try {
            val response = apiService.getFinishedEvents()
            val events = response.listEvents.map { event ->
                val existing = eventDao.getEventById(event.id)
                EventEntity(
                    id = event.id,
                    name = event.name,
                    ownerName = event.ownerName,
                    summary = event.summary,
                    imageLogo = event.imageLogo,
                    isFavorite = existing?.isFavorite ?: false,
                    beginTime = event.beginTime,
                    endTime = event.endTime,
                    cityName = event.cityName,
                    category = event.category,
                    quota = event.quota,
                    registrants = event.registrants,
                    description = event.description,
                    mediaCover = event.mediaCover,
                    isUpcoming = false
                )
            }
            eventDao.insertAll(events)
        } catch (e: Exception) {
            emit(Result.Error(e.message.toString()))
        }
        emitSource(
            eventDao.getFinishedEvents().map { Result.Success(it) }
        )
    }

    fun searchEvents(query: String): LiveData<Result<List<EventEntity>>> = liveData {
        emit(Result.Loading)
        try {
            val response = apiService.searchEvents(query = query)
            val events = response.listEvents.map { event ->
                val existing = eventDao.getEventById(event.id)
                EventEntity(
                    id = event.id,
                    name = event.name,
                    ownerName = event.ownerName,
                    summary = event.summary,
                    imageLogo = event.imageLogo,
                    isFavorite = existing?.isFavorite ?: false,
                    beginTime = event.beginTime,
                    endTime = event.endTime,
                    cityName = event.cityName,
                    category = event.category,
                    quota = event.quota,
                    registrants = event.registrants,
                    description = event.description,
                    mediaCover = event.mediaCover,
                    isUpcoming = true // default to upcoming for search results display
                )
            }
            emit(Result.Success(events))
        } catch (e: Exception) {
            emit(Result.Error(e.message.toString()))
        }
    }

    fun getDetailEvent(id: Int): LiveData<Result<EventEntity>> = liveData {
        emit(Result.Loading)
        val local = eventDao.getEventById(id)
        if (local != null) emit(Result.Success(local))
        try {
            val response = apiService.getDetailEvent(id)
            val event = EventEntity(
                id = response.id,
                name = response.name,
                ownerName = response.ownerName,
                summary = response.summary,
                imageLogo = response.imageLogo,
                isFavorite = local?.isFavorite ?: false,
                beginTime = response.beginTime,
                endTime = response.endTime,
                cityName = response.cityName,
                category = response.category,
                quota = response.quota,
                registrants = response.registrants,
                description = response.description,
                mediaCover = response.mediaCover,
                isUpcoming = true
            )
            eventDao.insertAll(listOf(event))
            emit(Result.Success(event))
        } catch (e: Exception) {
            if (local == null) {
                emit(Result.Error("No data"))
            }
        }
    }

    suspend fun setFavorite(id: Int, state: Boolean) {
        eventDao.setFavorite(id, state)
    }

    fun getFavoriteEvents(): LiveData<List<EventEntity>> {
        return eventDao.getFavoriteEvents()
    }

    suspend fun isFavorite(id: Int): Boolean {
        return eventDao.isFavorite(id)
    }
}
