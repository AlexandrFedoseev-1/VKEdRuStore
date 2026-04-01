package com.example.vkedrustore.presentation.navigation

import kotlinx.serialization.Serializable

@Serializable
object AppListRoute

@Serializable
data class AppDetailsRoute(val id: String)