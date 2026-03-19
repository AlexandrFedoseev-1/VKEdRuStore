package com.example.vkedrustore.data

import com.example.vkedrustore.domain.Category
import kotlinx.coroutines.delay
import kotlin.time.Duration.Companion.seconds

// Представим, что этот класс ходит в сеть.
class AppApi {
    suspend fun get(): AppDetailsDto {
        // Эмулируем загрузку с бэкенда
        delay(2.seconds)
        val app = AppDetailsDto(
            name = "Гильдия Героев: Экшен ММО РПГ",
            developer = "VK Play",
            category = Category.APP,
            ageRating = 12,
            size = 223.7,
            screenshots = listOf(
                "https://static.rustore.ru/imgproxy/-y8kd-4B6MQ-1OKbAbnoAIMZAzvoMMG9dSiHMpFaTBc/preset:web_scr_lnd_335/plain/https://static.rustore.ru/apk/393868735/content/SCREENSHOT/dfd33017-e90d-4990-aa8c-6f159d546788.jpg@webp",
                "https://static.rustore.ru/imgproxy/dZCvNtRKKFpzOmGlTxLszUPmwi661IhXynYZGsJQvLw/preset:web_scr_lnd_335/plain/https://static.rustore.ru/apk/393868735/content/SCREENSHOT/60ec4cbc-dcf6-4e69-aa6f-cc2da7de1af6.jpg@webp",
                "https://static.rustore.ru/imgproxy/g5whSI1uNqaL2TUO7TFfM8M63vXpWXNCm2vlX4Ahvc4/preset:web_scr_lnd_335/plain/https://static.rustore.ru/apk/393868735/content/SCREENSHOT/c2dde8bc-c4ab-482a-80a5-2789149f598d.jpg@webp",
                "https://static.rustore.ru/imgproxy/TjeurtC7BczOVJt74XhjGYuQnG1l4rx6zpDqyMb00GY/preset:web_scr_lnd_335/plain/https://static.rustore.ru/apk/393868735/content/SCREENSHOT/08318f76-7a9c-43aa-b4a7-1aa878d00861.jpg@webp",
            ),
            icon = "https://static.rustore.ru/imgproxy/APsbtHxkVa4MZ0DXjnIkSwFQ_KVIcqHK9o3gHY6pvOQ/preset:web_app_icon_62/plain/https://static.rustore.ru/apk/393868735/content/ICON/3f605e3e-f5b3-434c-af4d-77bc5f38820e.png@webp",
            description = "Легендарный рейд героев в Фэнтези РПГ. Станьте героем гильдии и зразите мастера подземелья!"
        )
        return app
    }

    suspend fun getListApp(): List<AppItemDto> {
        delay(2.seconds)
        val mockAppList = listOf(
            AppItemDto(
                id = "1",
                title = "СберБанк Онлайн — с Салютом",
                subtitle = "Больше чем банк",
                category = "Финансы",
                iconUrl = "https://img.icons8.com/external-others-inmotus-design/1200/external-Yandex-browser-others-inmotus-design-2.jpg"
            ),
            AppItemDto(
                id = "2",
                title = "Яндекс.Браузер — с Алисой",
                subtitle = "Быстрый и безопасный браузер",
                category = "Инструменты",
                iconUrl = "https://img.icons8.com/external-others-inmotus-design/1200/external-Yandex-browser-others-inmotus-design-2.jpg"
            ),
            AppItemDto(
                id = "3",
                title = "Почта Mail.ru",
                subtitle = "Почтовый клиент для любых ящиков",
                category = "Инструменты",
                iconUrl = "https://img.icons8.com/external-others-inmotus-design/1200/external-Yandex-browser-others-inmotus-design-2.jpg"
            ),
            AppItemDto(
                id = "4",
                title = "Яндекс Навигатор",
                subtitle = "Парковки и заправки — по пути",
                category = "Транспорт",
                iconUrl = "https://img.icons8.com/external-others-inmotus-design/1200/external-Yandex-browser-others-inmotus-design-2.jpg"
            ),
            AppItemDto(
                id = "5",
                title = "Мой МТС",
                subtitle = "Мой МТС — центр экосистемы МТС",
                category = "Инструменты",
                iconUrl = "https://img.icons8.com/external-others-inmotus-design/1200/external-Yandex-browser-others-inmotus-design-2.jpg"
            ), AppItemDto(
                id = "6",
                title = "Мой МТС",
                subtitle = "Мой МТС — центр экосистемы МТС",
                category = "Инструменты",
                iconUrl = "https://img.icons8.com/external-others-inmotus-design/1200/external-Yandex-browser-others-inmotus-design-2.jpg"
            ), AppItemDto(
                id = "7",
                title = "Мой МТС",
                subtitle = "Мой МТС — центр экосистемы МТС",
                category = "Инструменты",
                iconUrl = "https://img.icons8.com/external-others-inmotus-design/1200/external-Yandex-browser-others-inmotus-design-2.jpg"
            ), AppItemDto(
                id = "8",
                title = "Мой МТС",
                subtitle = "Мой МТС — центр экосистемы МТС",
                category = "Инструменты",
                iconUrl = "https://img.icons8.com/external-others-inmotus-design/1200/external-Yandex-browser-others-inmotus-design-2.jpg"
            ), AppItemDto(
                id = "9",
                title = "Мой МТС",
                subtitle = "Мой МТС — центр экосистемы МТС",
                category = "Инструменты",
                iconUrl = "https://img.icons8.com/external-others-inmotus-design/1200/external-Yandex-browser-others-inmotus-design-2.jpg"
            ),
            AppItemDto(
                id = "10",
                title = "Яндекс — с Алисой",
                subtitle = "Яндекс — поиск всегда под рукой",
                category = "Инструменты",
                iconUrl = "https://img.icons8.com/external-others-inmotus-design/1200/external-Yandex-browser-others-inmotus-design-2.jpg"
            )
        )
        return mockAppList
    }
}