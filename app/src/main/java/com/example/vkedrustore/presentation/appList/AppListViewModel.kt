package com.example.vkedrustore.presentation.appList

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.vkedrustore.domain.AppListRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AppListViewModel @Inject constructor(
    private val repository: AppListRepository
) : ViewModel() {

    private val _state = MutableStateFlow<AppListState>(AppListState.Loading)
    val state: StateFlow<AppListState> = _state

    private val _events = Channel<AppListEvent>(Channel.BUFFERED)
    val events = _events.receiveAsFlow()

    fun sayHi() {
        viewModelScope.launch {
            _events.send(AppListEvent.ShowSnackBar(message = "Привет!"))
        }
    }

    init {
        getAppItems()
    }

    fun getAppItems() {
        viewModelScope.launch {
            _state.value = AppListState.Loading
            runCatching {
                val mockAppList = repository.getListApp()
                _state.value = AppListState.Success(mockAppList)
            }.onFailure {
                _state.value = AppListState.Error
            }

        }


    }

}