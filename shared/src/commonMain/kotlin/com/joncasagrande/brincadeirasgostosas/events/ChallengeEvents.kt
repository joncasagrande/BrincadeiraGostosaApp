package com.joncasagrande.brincadeirasgostosas.events

import com.joncasagrande.brincadeirasgostosas.model.Challenge

sealed interface ChallengeEvents {
    data object onBackClick : ChallengeEvents
    data class onAddClick(val challenge: Challenge) : ChallengeEvents
    data class onDeleteClick(val challenge: Challenge) : ChallengeEvents
}