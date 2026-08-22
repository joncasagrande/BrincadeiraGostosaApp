package com.joncasagrande.brincadeirasgostosas.navigation

import com.arkivanov.decompose.ComponentContext
import com.joncasagrande.brincadeirasgostosas.events.ConfigEvents

class SettingsComponent(
    componentContext: ComponentContext,
    val onBackClick: () -> Unit,
    val onNavigateSettings: () -> Unit,
    val onChallengesClick: () -> Unit,
    val onTimerClick: () -> Unit,
    val onResetClick: () -> Unit
) : ComponentContext by componentContext {

    fun onEvent(event: ConfigEvents) {
        when (event) {
            ConfigEvents.onBackClick -> onBackClick()
            ConfigEvents.onPlayerClick -> onNavigateSettings()
            ConfigEvents.onChallengesClick -> onChallengesClick()
            ConfigEvents.onTimerClick -> onTimerClick
            ConfigEvents.onResetClick -> onResetClick()
        }
    }
}