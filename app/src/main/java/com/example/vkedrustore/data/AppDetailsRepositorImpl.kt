package com.example.vkedrustore.data

import com.example.vkedrustore.data.db.AppDetailsDao
import com.example.vkedrustore.data.db.AppDetailsEntityMapper
import com.example.vkedrustore.domain.AppDetails
import com.example.vkedrustore.domain.AppDetailsRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.transform
import javax.inject.Inject

class AppDetailsRepositorImpl @Inject constructor(
    private val appApi: AppApi,
    private val dao: AppDetailsDao,
    private val mapper: AppDetailsMapper,
    private val entityMapper: AppDetailsEntityMapper

) :
    AppDetailsRepository {

    override suspend fun observeAppDetails(id: String): Flow<AppDetails> =
        dao.getAppDetails(id).transform { entity ->
            if (entity != null) {
                emit(entityMapper.toDomain(entity))
            } else {
                val dto = appApi.getAppDetails(id)
                val domain = mapper.toDomain(dto)
                dao.insertAppDetails(entityMapper.toEntity(domain))
            }
        }.flowOn(Dispatchers.IO)

    override suspend fun toggleWishlist(id: String) {
        val currentEntity = dao.getAppDetails(id).first()
        currentEntity?.let {
            dao.updateWishlistStatus(id, !it.isInWishlist)
        }
    }
}