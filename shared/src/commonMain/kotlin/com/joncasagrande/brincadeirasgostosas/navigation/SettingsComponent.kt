package com.joncasagrande.brincadeirasgostosas.navigation

import com.arkivanov.decompose.ComponentContext
import com.joncasagrande.brincadeirasgostosas.events.ConfigEvents

class SettingsComponent(
    componentContext: ComponentContext,
    val onBackClick: () -> Unit,
    val onPlayerClick: () -> Unit,
    val onChallengesClick: () -> Unit,
    val onToysClick: () -> Unit,
    val onTimerClick: () -> Unit,
    val onResetClick: () -> Unit
) : ComponentContext by componentContext {

    fun onEvent(event: ConfigEvents) {
        when (event) {
            ConfigEvents.onBackClick -> onBackClick()
            ConfigEvents.onPlayerClick -> onPlayerClick()
            ConfigEvents.onChallengesClick -> onChallengesClick()
            ConfigEvents.onToysClick -> onToysClick()
            ConfigEvents.onTimerClick -> onTimerClick()
            ConfigEvents.onResetClick -> onResetClick()
        }
    }
}