package com.example.vkedrustore

import com.example.vkedrustore.domain.AppDetails
import com.example.vkedrustore.domain.AppDetailsRepository
import com.example.vkedrustore.domain.GetAppDetailsUseCase
import com.example.vkedrustore.domain.ToggleWishlistUseCase
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import io.mockk.slot
import junit.framework.TestCase.assertEquals
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertThrows
import org.junit.Test

class UseCaseTest {
    private val repository: AppDetailsRepository = mockk()
    private val getDetailsUseCase = GetAppDetailsUseCase(repository)
    private val toggleUseCase = ToggleWishlistUseCase(repository)

    @Test
    fun `GetAppDetailsUseCase should return flow from repository`() = runTest {
        val mockData = mockk<AppDetails>()
        coEvery { repository.observeAppDetails("id_1") } returns flowOf(mockData)

        val result = getDetailsUseCase("id_1").first()

        assertEquals(mockData, result)
        coVerify { repository.observeAppDetails("id_1") }
    }

    @Test
    fun `ToggleWishlistUseCase should call repository toggle`() = runTest {
        coEvery { repository.toggleWishlist("id_1") } returns Unit

        toggleUseCase("id_1")

        coVerify { repository.toggleWishlist("id_1") }
    }

    @Test
    fun `GetAppDetailsUseCase should throw exception if repository fails`() = runTest {
        coEvery { repository.observeAppDetails(any()) } throws IllegalStateException("No Data")

        assertThrows(IllegalStateException::class.java) {
            runBlocking { getDetailsUseCase("1") }
        }
    }

    @Test
    fun `ToggleWishlistUseCase handles repository errors`() = runTest {
        coEvery { repository.toggleWishlist(any()) } throws Exception("DB Error")

        assertThrows(Exception::class.java) {
            runBlocking { toggleUseCase("1") }
        }
    }

    @Test
    fun `GetAppDetailsUseCase should pass correct ID to repository`() = runTest {
        val slot = slot<String>()
        coEvery { repository.observeAppDetails(capture(slot)) } returns flowOf()

        getDetailsUseCase("my_secret_id")

        assertEquals("my_secret_id", slot.captured)
    }
}