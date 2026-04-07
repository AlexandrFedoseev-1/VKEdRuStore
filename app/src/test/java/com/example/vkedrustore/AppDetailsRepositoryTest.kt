package com.example.vkedrustore

import com.example.vkedrustore.data.AppApi
import com.example.vkedrustore.data.AppDetailsDto
import com.example.vkedrustore.data.AppDetailsMapper
import com.example.vkedrustore.data.AppDetailsRepositorImpl
import com.example.vkedrustore.data.AppItemDto
import com.example.vkedrustore.data.AppListRepositoryImpl
import com.example.vkedrustore.data.db.AppDetailsDao
import com.example.vkedrustore.data.db.AppDetailsEntity
import com.example.vkedrustore.data.db.AppDetailsEntityMapper
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.every
import io.mockk.mockk
import junit.framework.TestCase.assertEquals
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.runTest
import org.junit.Test

class AppDetailsRepositoryTest {
    private val api: AppApi = mockk()
    private val dao: AppDetailsDao = mockk(relaxed = true)
    private val detailsMapper = AppDetailsMapper()
    private val entityMapper = AppDetailsEntityMapper()

    private val repository = AppDetailsRepositorImpl(api, dao, detailsMapper, entityMapper)

    @Test
    fun `observeAppDetails should emit from DB when entity exists`() = runTest {
        val entity = createEntity(id = "1", name = "Local App")
        every { dao.getAppDetails("1") } returns flowOf(entity)

        val result = repository.observeAppDetails("1").first()

        assertEquals("Local App", result.name)
        coVerify(exactly = 0) { api.getAppDetails(any()) } // В сеть не идем
    }

    @Test
    fun `observeAppDetails should fetch from API and save to DB when DB is empty`() = runTest {
        val dto = createDto(id = "1", name = "Remote App")
        every { dao.getAppDetails("1") } returns flowOf(null)
        coEvery { api.getAppDetails("1") } returns dto

        repository.observeAppDetails("1").collect()

        coVerify { api.getAppDetails("1") }
        coVerify { dao.insertAppDetails(any()) } // Проверяем, что кэшировали в БД
    }

    @Test
    fun `toggleWishlist should call DAO with inverted status`() = runTest {
        val entity = createEntity(id = "1", isInWishlist = true)
        every { dao.getAppDetails("1") } returns flowOf(entity)

        repository.toggleWishlist("1")

        coVerify { dao.updateWishlistStatus("1", false) }
    }

    @Test
    fun `toggleWishlist should do nothing if app is not in DB`() = runTest {
        every { dao.getAppDetails("1") } returns flowOf(null)

        repository.toggleWishlist("1")

        coVerify(exactly = 0) { dao.updateWishlistStatus(any(), any()) }
    }

    @Test
    fun `getListApp should return mapped list from network`() = runTest {
        val listRepo = AppListRepositoryImpl(api)
        coEvery { api.getListApp() } returns listOf(
            AppItemDto(id = "1", title = "App 1", subtitle = "S", category = "C", iconUrl = "I")
        )

        val result = listRepo.getListApp()

        assertEquals(1, result.size)
        assertEquals("App 1", result[0].title)
    }

    private fun createEntity(id: String, name: String = "", isInWishlist: Boolean = false) = AppDetailsEntity(
        id = id, name = name, developer = "", category = "", ageRating = 0, size = 0f,
        iconUrl = "", description = "", isInWishlist = isInWishlist
    )
    private fun createDto(id: String, name: String) = AppDetailsDto(
        id = id, name = name, developer = "", category = "", ageRating = 0, size = 0.0,
        icon = "", description = ""
    )
}