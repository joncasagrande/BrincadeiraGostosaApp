package com.joncasagrande.brincadeirasgostosas.navigation

import com.arkivanov.decompose.ComponentContext
import com.arkivanov.decompose.value.MutableValue
import com.arkivanov.decompose.value.Value
import com.joncasagrande.brincadeirasgostosas.events.ChallengeEvents
import com.joncasagrande.brincadeirasgostosas.model.Challenge
import com.joncasagrande.brincadeirasgostosas.model.Player

class ChallengesComponent(
    componentContext: ComponentContext,
    val challengeState: Value<List<Challenge>>,
    val onBackClick: () -> Unit,
    val onAddClick: (Player) -> Unit,
    val onRemoveClick: (Player) -> Unit,
) : ComponentContext by componentContext {

    fun onEvent(event: ChallengeEvents) {
        when (event) {
            ChallengeEvents.onBackClick -> onBackClick()
            ChallengeEvents.onAddClick -> {} // onAddClick()
            ChallengeEvents.onDeleteClick -> {} // onRemoveClick()
        }
    }

}