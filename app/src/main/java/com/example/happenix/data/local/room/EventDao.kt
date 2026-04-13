package com.example.happenix.data.local.room

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.happenix.data.local.entity.EventEntity

@Dao
interface EventDao {

    @Query("SELECT * FROM events")
    fun getAllEvents(): LiveData<List<EventEntity>>

    @Query("SELECT * FROM events WHERE id = :id")
    suspend fun getEventById(id: Int): EventEntity?

    @Query("SELECT * FROM events WHERE isFavorite = 1")
    fun getFavoriteEvents(): LiveData<List<EventEntity>>

    @Query("SELECT * FROM events WHERE isUpcoming = 1")
    fun getUpcomingEvents(): LiveData<List<EventEntity>>

    @Query("SELECT * FROM events WHERE isUpcoming = 0")
    fun getFinishedEvents(): LiveData<List<EventEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(events: List<EventEntity>)

    @Query("UPDATE events SET isFavorite = :state WHERE id = :id")
    suspend fun setFavorite(id: Int, state: Boolean)

    @Query("SELECT isFavorite FROM events WHERE id = :id")
    suspend fun isFavorite(id: Int): Boolean
}