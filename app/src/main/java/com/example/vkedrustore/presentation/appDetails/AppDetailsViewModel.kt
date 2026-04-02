package com.example.vkedrustore.presentation.appDetails

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.toRoute
import com.example.vkedrustore.domain.GetAppDetailsUseCase
import com.example.vkedrustore.domain.ToggleWishlistUseCase
import com.example.vkedrustore.presentation.navigation.AppDetailsRoute
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.channels.Channel.Factory.BUFFERED
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AppDetailsViewModel @Inject constructor(
    private val getAppDetailsUseCase: GetAppDetailsUseCase,
    private val toggleWishlistUseCase: ToggleWishlistUseCase,
    savedStateHandle: SavedStateHandle
) :
    ViewModel() {

    private val _state = MutableStateFlow<AppDetailsState>(AppDetailsState.Loading)
    val state = _state.asStateFlow()

    private val _events = Channel<AppDetailsEvent>(BUFFERED)
    val events = _events.receiveAsFlow()

    private val appId: String  = savedStateHandle.toRoute<AppDetailsRoute>().id

    init {
        viewModelScope.launch {
            getAppDetails(appId)
        }
    }

    fun showUnderDevelopmentMessage() {
        viewModelScope.launch {
            _events.send(AppDetailsEvent.UnderDevelopment)
        }
    }

    fun collapseDescription() {
        _state.update { currentState ->
            if (currentState is AppDetailsState.Content) {
                currentState.copy(descriptionCollapsed = true)
            } else {
                currentState
            }
        }
    }
    fun toggleWishlist() {
        viewModelScope.launch {
            toggleWishlistUseCase(appId)
        }
    }

    private suspend fun getAppDetails(id: String) {
        _state.value = AppDetailsState.Loading

        getAppDetailsUseCase(id).catch {
            _state.value = AppDetailsState.Error
        }.collect { appDetails ->
            _state.value = AppDetailsState.Content(
                appDetails = appDetails,
                descriptionCollapsed = false,
            )
        }
    }

    fun retryLoading() {
        viewModelScope.launch {
            getAppDetails(appId)
        }
    }
}