package com.example.vkedrustore.presentation.appDetails


sealed interface AppDetailsEvent {
    data object UnderDevelopment : AppDetailsEvent
}