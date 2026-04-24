package com.example.happenix.data.remote.retrofit

import com.example.happenix.data.remote.response.EventResponse
import com.example.happenix.data.remote.response.ListEventsItem
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface ApiService {

    @GET("events")
    suspend fun getUpcomingEvents(
        @Query("active") active: Int = 1
    ): EventResponse

    @GET("events")
    suspend fun getFinishedEvents(
        @Query("active") active: Int = 0
    ): EventResponse

    @GET("events")
    suspend fun searchEvents(
        @Query("active") active: Int = -1,
        @Query("q") query: String
    ): EventResponse

    @GET("events/{id}")
    suspend fun getDetailEvent(
        @Path("id") id: Int
    ): ListEventsItem

    @GET("events")
    suspend fun getReminderEvent(
        @Query("active") active: Int = -1,
        @Query("limit") limit: Int = 1
    ): EventResponse
}
