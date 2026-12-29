package com.joncasagrande.brincadeirasgostosas.navigation

import com.arkivanov.decompose.ComponentContext
import com.joncasagrande.brincadeirasgostosas.events.HomeEvents

class HomeComponent(
    componentContext: ComponentContext,
    val onNavigateSettings: () -> Unit,
    val onNavigatePlay: () -> Unit,
    val shouldShowTutorial: Boolean,
    private val saveTutorialCompletion: () -> Unit
) : ComponentContext by componentContext {

    fun onTutorialCompleted() {
        saveTutorialCompletion()
    }

    fun onEvent(event: HomeEvents) {
        when (event) {
            HomeEvents.onSettingsClick -> onNavigateSettings()
            HomeEvents.onPlayClick -> onNavigatePlay()
        }
    }
}
