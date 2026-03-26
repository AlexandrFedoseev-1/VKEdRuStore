package com.example.vkedrustore.domain

interface AppDetailsRepository {
    suspend fun get(id: String): AppDetails
}