package com.example.vkedrustore.domain

import kotlinx.coroutines.flow.Flow

interface AppDetailsRepository {
    suspend fun observeAppDetails(id: String): Flow<AppDetails>
    suspend fun toggleWishlist(id: String)
}