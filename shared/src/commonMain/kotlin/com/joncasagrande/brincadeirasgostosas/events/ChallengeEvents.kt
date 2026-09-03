package com.joncasagrande.brincadeirasgostosas.events

import com.joncasagrande.brincadeirasgostosas.model.Challenge
import com.joncasagrande.brincadeirasgostosas.model.Player

sealed interface ChallengeEvents {
    data object onBackClick : ChallengeEvents
    data class onAddClick(val challenge: Challenge) : ChallengeEvents
    data class onRemoveClick(val challenge: Challenge) : ChallengeEvents
}