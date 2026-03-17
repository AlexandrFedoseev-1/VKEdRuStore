package com.example.vkedrustore.presentation.appList

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch
import kotlin.time.Duration.Companion.seconds

class AppListViewModel : ViewModel() {

    private val _state = MutableStateFlow<AppListState>(AppListState.Loading)
    val state: StateFlow<AppListState> = _state

    private val _events = Channel<AppListEvent>(Channel.BUFFERED)
    val events = _events.receiveAsFlow()

    fun sayHi() {
        viewModelScope.launch {
            _events.send(AppListEvent.ShowSnackBar(message = "Привет!"))
        }
    }
    init { getAppItems() }

    fun getAppItems() {
        viewModelScope.launch {
            _state.value = AppListState.Loading
            runCatching {
                delay(1.seconds)
                val mockAppList = listOf(
                    AppItem(
                        id = "1",
                        title = "СберБанк Онлайн — с Салютом",
                        subtitle = "Больше чем банк",
                        category = "Финансы",
                        iconUrl = "https://img.icons8.com/external-others-inmotus-design/1200/external-Yandex-browser-others-inmotus-design-2.jpg"
                    ),
                    AppItem(
                        id = "2",
                        title = "Яндекс.Браузер — с Алисой",
                        subtitle = "Быстрый и безопасный браузер",
                        category = "Инструменты",
                        iconUrl = "https://img.icons8.com/external-others-inmotus-design/1200/external-Yandex-browser-others-inmotus-design-2.jpg"
                    ),
                    AppItem(
                        id = "3",
                        title = "Почта Mail.ru",
                        subtitle = "Почтовый клиент для любых ящиков",
                        category = "Инструменты",
                        iconUrl = "https://img.icons8.com/external-others-inmotus-design/1200/external-Yandex-browser-others-inmotus-design-2.jpg"
                    ),
                    AppItem(
                        id = "4",
                        title = "Яндекс Навигатор",
                        subtitle = "Парковки и заправки — по пути",
                        category = "Транспорт",
                        iconUrl = "https://img.icons8.com/external-others-inmotus-design/1200/external-Yandex-browser-others-inmotus-design-2.jpg"
                    ),
                    AppItem(
                        id = "5",
                        title = "Мой МТС",
                        subtitle = "Мой МТС — центр экосистемы МТС",
                        category = "Инструменты",
                        iconUrl = "https://img.icons8.com/external-others-inmotus-design/1200/external-Yandex-browser-others-inmotus-design-2.jpg"
                    ), AppItem(
                        id = "6",
                        title = "Мой МТС",
                        subtitle = "Мой МТС — центр экосистемы МТС",
                        category = "Инструменты",
                        iconUrl = "https://img.icons8.com/external-others-inmotus-design/1200/external-Yandex-browser-others-inmotus-design-2.jpg"
                    ), AppItem(
                        id = "7",
                        title = "Мой МТС",
                        subtitle = "Мой МТС — центр экосистемы МТС",
                        category = "Инструменты",
                        iconUrl = "https://img.icons8.com/external-others-inmotus-design/1200/external-Yandex-browser-others-inmotus-design-2.jpg"
                    ), AppItem(
                        id = "8",
                        title = "Мой МТС",
                        subtitle = "Мой МТС — центр экосистемы МТС",
                        category = "Инструменты",
                        iconUrl = "https://img.icons8.com/external-others-inmotus-design/1200/external-Yandex-browser-others-inmotus-design-2.jpg"
                    ), AppItem(
                        id = "9",
                        title = "Мой МТС",
                        subtitle = "Мой МТС — центр экосистемы МТС",
                        category = "Инструменты",
                        iconUrl = "https://img.icons8.com/external-others-inmotus-design/1200/external-Yandex-browser-others-inmotus-design-2.jpg"
                    ),
                    AppItem(
                        id = "10",
                        title = "Яндекс — с Алисой",
                        subtitle = "Яндекс — поиск всегда под рукой",
                        category = "Инструменты",
                        iconUrl = "https://img.icons8.com/external-others-inmotus-design/1200/external-Yandex-browser-others-inmotus-design-2.jpg"
                    )
                )
                _state.value = AppListState.Success(mockAppList)
            }.onFailure {
                _state.value = AppListState.Error
            }

        }


    }

}