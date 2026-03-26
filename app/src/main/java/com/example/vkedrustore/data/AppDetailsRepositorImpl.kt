package com.example.vkedrustore.data

import com.example.vkedrustore.domain.AppDetails
import com.example.vkedrustore.domain.AppDetailsRepository
import javax.inject.Inject

class AppDetailsRepositorImpl @Inject constructor(  private val appApi: AppApi) : AppDetailsRepository {

    private val mapper = AppDetailsMapper()

    override suspend fun get(id: String): AppDetails {
        val dto = appApi.getAppDetails(id)
        val domain = mapper.toDomain(dto)
        return domain
    }
}