package com.example.vkedrustore.data

import com.example.vkedrustore.domain.AppItem


class AppItemMapper {
    fun toDomain(dto: AppItemDto): AppItem = AppItem(
        id = dto.id,
        title = dto.title,
        subtitle = dto.subtitle,
        category = dto.category,
        iconUrl = dto.iconUrl
    )
}
