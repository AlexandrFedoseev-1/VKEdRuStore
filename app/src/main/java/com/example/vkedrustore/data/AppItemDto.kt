package com.example.vkedrustore.data

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class AppItemDto(
    @SerialName("id") val id: String,
    @SerialName("name")val title: String,
    @SerialName("description")val subtitle: String,
    @SerialName("category")val category: String,
    @SerialName("iconUrl")val iconUrl: String
)