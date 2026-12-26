package com.joncasagrande.brincadeirasgostosas.navigation

import com.arkivanov.decompose.ComponentContext
import com.arkivanov.decompose.value.Value
import com.joncasagrande.brincadeirasgostosas.events.ChallengeEvents
import com.joncasagrande.brincadeirasgostosas.model.Challenge
import com.joncasagrande.brincadeirasgostosas.model.Toy

class ChallengesComponent(
    componentContext: ComponentContext,
    val challengeState: Value<List<Challenge>>,
    val toyState: Value<List<Toy>>,
    val onBackClick: () -> Unit,
    val onAddClick: (Challenge) -> Unit,
    val onUpdateClick: (Challenge) -> Unit,
    val onRemoveClick: (Challenge) -> Unit,
) : ComponentContext by componentContext {

    fun addChallenge(challenge: Challenge) {
        onAddClick(challenge)
    }

    fun updateChallenge(challenge: Challenge) {
        onUpdateClick(challenge)
    }

    fun removeChallenge(challenge: Challenge) {
        onRemoveClick(challenge)
    }

    fun onEvent(event: ChallengeEvents) {
        when (event) {
            ChallengeEvents.onBackClick -> onBackClick()
            is ChallengeEvents.onAddClick -> addChallenge(event.challenge)
            is ChallengeEvents.onDeleteClick -> removeChallenge(event.challenge)
        }
    }

}