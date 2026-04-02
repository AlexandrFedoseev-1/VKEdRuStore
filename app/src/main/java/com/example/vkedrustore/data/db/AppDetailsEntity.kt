package com.example.vkedrustore.data.db

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "app_details")
data class AppDetailsEntity(
    @PrimaryKey
    val id: String,
    val name: String,
    val developer: String,
    val category: String,
    val ageRating: Int,
    val size: Float,
    val iconUrl: String,
    val screenshots: List<String> = emptyList(),
    val description: String,
    val isInWishlist: Boolean = false,
    val lastUpdated: Long = System.currentTimeMillis()
)