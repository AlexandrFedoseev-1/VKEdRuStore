package com.example.vkedrustore.data

import retrofit2.http.GET
import retrofit2.http.Path

interface AppApi {
    @GET("/catalog/{id}")
    suspend fun getAppDetails(@Path("id") id: String): AppDetailsDto

    @GET("/catalog")
    suspend fun getListApp(): List<AppItemDto>

    companion object{
        const val BASE_URL = "http://185.103.109.134"
    }
}