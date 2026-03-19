package com.example.vkedrustore.data

import com.example.vkedrustore.domain.AppItem
import com.example.vkedrustore.domain.AppListRepository

class AppListRepositoryImpl : AppListRepository {

    val appApi = AppApi()
    val mapper = AppItemMapper()

    override suspend fun getListApp(): List<AppItem> =
        appApi.getListApp().map { mapper.toDomain(it) }

}