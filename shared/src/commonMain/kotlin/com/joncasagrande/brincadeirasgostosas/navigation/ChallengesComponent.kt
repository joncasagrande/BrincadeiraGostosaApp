package com.joncasagrande.brincadeirasgostosas.navigation

import com.arkivanov.decompose.ComponentContext
import com.arkivanov.decompose.value.MutableValue
import com.arkivanov.decompose.value.Value
import com.joncasagrande.brincadeirasgostosas.events.ChallengeEvents
import com.joncasagrande.brincadeirasgostosas.model.Challenge
import com.joncasagrande.brincadeirasgostosas.model.Player

class ChallengesComponent(
    componentContext: ComponentContext,
    val listChallenges: MutableList<Challenge>,
    val onBackClick: () -> Unit,
    val onAddClick: (Player) -> Unit,
    val onRemoveClick: (Player) -> Unit,
) : ComponentContext by componentContext {

    private var _challenge = MutableValue<List<Challenge>>(emptyList())
    val challengeState: Value<List<Challenge>> = _challenge

    fun onEvent(event: ChallengeEvents) {
        when (event) {
            ChallengeEvents.onBackClick -> onBackClick()
            ChallengeEvents.onAddClick -> {} // onAddClick()
            ChallengeEvents.onDeleteClick -> {} // onRemoveClick()
        }
    }

}