package com.example.vkedrustore.presentation.appList

sealed interface AppListEvent {
    data class ShowSnackBar(
        val message: String,
    ) : AppListEvent
}