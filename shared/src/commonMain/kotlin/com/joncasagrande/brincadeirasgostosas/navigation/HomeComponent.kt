package com.joncasagrande.brincadeirasgostosas.navigation

import com.arkivanov.decompose.ComponentContext
import com.joncasagrande.brincadeirasgostosas.events.HomeEvents

class HomeComponent(
    componentContext: ComponentContext,
    val onNavigateSettings: () -> Unit,
    // val onNavigatePlay: () -> Unit
) : ComponentContext by componentContext {

    fun onEvent(event: HomeEvents) {
        when (event) {
            HomeEvents.onSettingsClick -> onNavigateSettings()
            HomeEvents.onPlayClick -> {} // onNavigatePlay()
        }
    }
}
