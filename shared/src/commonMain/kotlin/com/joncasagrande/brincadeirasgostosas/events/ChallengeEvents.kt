package com.joncasagrande.brincadeirasgostosas.events

sealed interface ChallengeEvents {
    data object onBackClick : ChallengeEvents
    data object onAddClick : ChallengeEvents
    data object onDeleteClick : ChallengeEvents
}