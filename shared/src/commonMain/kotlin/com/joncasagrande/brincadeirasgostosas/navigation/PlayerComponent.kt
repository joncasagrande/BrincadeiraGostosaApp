package com.joncasagrande.brincadeirasgostosas.navigation

import com.arkivanov.decompose.ComponentContext
import com.arkivanov.decompose.value.MutableValue
import com.arkivanov.decompose.value.Value
import com.joncasagrande.brincadeirasgostosas.events.PlayerEvents
import com.joncasagrande.brincadeirasgostosas.model.Player

class PlayerComponent(
    componentContext: ComponentContext,
    initialPlayers: List<Player>,
    val onBackClick: () -> Unit,
    val onAddClick: (Player) -> Unit,
    val onRemoveClick: (Player) -> Unit,
    val onPlayerUpdated: (Player) -> Unit = {},
) : ComponentContext by componentContext {

    private val _players = MutableValue(initialPlayers)
    val players: Value<List<Player>> = _players

    fun addPlayer(player: Player) {
        if (player !in _players.value) {
            _players.value = _players.value + player
            onAddClick(player)
        }
    }

    fun removePlayer(player: Player) {
        _players.value = _players.value - player
        onRemoveClick(player)
    }

    fun setPlayerActive(player: Player, isActive: Boolean) {
        player.isActive.value = isActive
        onPlayerUpdated(player)
    }

    fun onEvent(event: PlayerEvents) {
        when (event) {
            PlayerEvents.onBackClick -> onBackClick()
            is PlayerEvents.onAddPlayer -> addPlayer(event.player)
            is PlayerEvents.onRemovePlayer -> removePlayer(event.player)
        }
    }
}