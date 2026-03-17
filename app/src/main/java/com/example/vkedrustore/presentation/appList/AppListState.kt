package com.example.vkedrustore.presentation.appList

sealed interface AppListState {
    object Loading : AppListState
    data object Error : AppListState
    data class Success(val apps: List<AppItem>): AppListState
}