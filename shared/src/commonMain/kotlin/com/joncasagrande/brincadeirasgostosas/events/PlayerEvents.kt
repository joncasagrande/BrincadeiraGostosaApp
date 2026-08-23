package com.joncasagrande.brincadeirasgostosas.events

import com.joncasagrande.brincadeirasgostosas.model.Player

sealed interface PlayerEvents {
    data object onBackClick: PlayerEvents
    data class onAddPlayer(val player: Player) : PlayerEvents
    data class onRemovePlayer(val player: Player) : PlayerEvents
}