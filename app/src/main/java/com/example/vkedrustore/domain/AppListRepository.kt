package com.example.vkedrustore.domain

interface AppListRepository {
    suspend fun getListApp(): List<AppItem>
}