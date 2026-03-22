package com.example.vkedrustore.data

import com.example.vkedrustore.domain.AppItem
import com.example.vkedrustore.domain.AppListRepository
import javax.inject.Inject

class AppListRepositoryImpl @Inject constructor(  private val appApi: AppApi) : AppListRepository {

    val mapper = AppItemMapper()

    override suspend fun getListApp(): List<AppItem> =
        appApi.getListApp().map { mapper.toDomain(it) }

}