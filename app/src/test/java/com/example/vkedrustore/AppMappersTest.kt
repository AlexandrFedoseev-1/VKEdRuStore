package com.example.vkedrustore

import com.example.vkedrustore.data.AppDetailsDto
import com.example.vkedrustore.data.AppDetailsMapper
import com.example.vkedrustore.data.AppItemDto
import com.example.vkedrustore.data.AppItemMapper
import com.example.vkedrustore.data.db.AppDetailsEntity
import com.example.vkedrustore.data.db.AppDetailsEntityMapper
import com.example.vkedrustore.domain.AppDetails
import junit.framework.TestCase.assertEquals
import junit.framework.TestCase.assertTrue
import org.junit.Test

class AppMappersTest {
    private val detailsMapper = AppDetailsMapper()
    private val entityMapper = AppDetailsEntityMapper()
    private val itemMapper = AppItemMapper()

    @Test
    fun `AppDetailsMapper should correctly map DTO to Domain model`() {
        val dto = AppDetailsDto(
            id = "app_1",
            name = "Test App",
            developer = "Dev Team",
            category = "Tools",
            ageRating = 12,
            size = 45.5, // Double в DTO
            icon = "url_icon",
            screenshots = listOf("url1", "url2"),
            description = "Best app ever"
        )

        val domain = detailsMapper.toDomain(dto)

        assertEquals(dto.id, domain.id)
        assertEquals(dto.name, domain.name)
        assertEquals(45.5f, domain.size) // Проверяем конвертацию в Float
        assertEquals(dto.screenshots.size, domain.screenshotUrlList.size)
        assertEquals(false, domain.isInWishlist) // Дефолтное значение в домене
    }

    @Test
    fun `AppDetailsMapper should handle empty screenshot list in DTO`() {
        val dto = createBaseDto(screenshots = emptyList())
        val domain = detailsMapper.toDomain(dto)
        assertTrue(domain.screenshotUrlList.isEmpty())
    }


    @Test
    fun `AppDetailsEntityMapper should map Domain to Entity correctly`() {
        val domain = AppDetails(
            id = "id_7",
            name = "Wishlist App",
            developer = "Dev",
            category = "Games",
            ageRating = 3,
            size = 100f,
            iconUrl = "icon",
            screenshotUrlList = listOf("s1"),
            description = "Desc",
            isInWishlist = true
        )

        val entity = entityMapper.toEntity(domain)

        assertEquals(domain.id, entity.id)
        assertEquals(true, entity.isInWishlist)
        assertEquals(domain.screenshotUrlList, entity.screenshots)
    }

    @Test
    fun `AppDetailsEntityMapper should map Entity back to Domain correctly`() {
        val entity = AppDetailsEntity(
            id = "id_99",
            name = "Local App",
            developer = "LocalDev",
            category = "Social",
            ageRating = 18,
            size = 15f,
            iconUrl = "url",
            screenshots = listOf("pic1"),
            description = "Local Desc",
            isInWishlist = true
        )

        val domain = entityMapper.toDomain(entity)

        assertEquals(entity.id, domain.id)
        assertTrue(domain.isInWishlist)
        assertEquals(entity.screenshots, domain.screenshotUrlList)
    }


    @Test
    fun `AppItemMapper should map AppItemDto to AppItem domain model`() {
        val dto = AppItemDto(
            id = "item_5",
            title = "Game Title",
            subtitle = "Action",
            category = "Games",
            iconUrl = "icon_url"
        )

        val domain = itemMapper.toDomain(dto)

        assertEquals(dto.id, domain.id)
        assertEquals(dto.title, domain.title)
        assertEquals(dto.category, domain.category)
    }

    private fun createBaseDto(screenshots: List<String>) = AppDetailsDto(
        id = "1", name = "N", developer = "D", category = "C",
        ageRating = 0, size = 1.0, icon = "I", screenshots = screenshots, description = "Desc"
    )
}