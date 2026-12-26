package com.joncasagrande.brincadeirasgostosas.events

sealed interface ConfigEvents {
    data object onBackClick: ConfigEvents
    data object onPlayerClick: ConfigEvents
    data object onChallengesClick: ConfigEvents
    data object onToysClick: ConfigEvents
    data object onTimerClick: ConfigEvents
    data object onResetClick: ConfigEvents
}