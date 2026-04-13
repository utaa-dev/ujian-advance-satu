package com.example.happenix.di

import android.content.Context
import com.example.happenix.data.local.room.EventDatabase
import com.example.happenix.data.remote.repository.EventRepository
import com.example.happenix.data.remote.retrofit.ApiConfig

object EventInjection {

    fun provideRepository(context: Context): EventRepository {
        val apiService = ApiConfig.getApiService()
        val database = EventDatabase.getInstance(context)
        val dao = database.eventDao()
        return EventRepository(apiService, dao)
    }
}
