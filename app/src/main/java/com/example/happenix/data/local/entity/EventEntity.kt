package com.example.happenix.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "events")
data class EventEntity(
    @PrimaryKey val id: Int,
    val name: String,
    val ownerName: String,
    val summary: String,
    val imageLogo: String,
    val isFavorite: Boolean = false,
    val beginTime: String,
    val endTime: String,
    val cityName: String,
    val category: String,
    val quota: Int,
    val registrants: Int,
    val description: String,
    val mediaCover: String,
    val isUpcoming: Boolean
)
