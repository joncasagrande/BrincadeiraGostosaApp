package com.joncasagrande.brincadeirasgostosas.navigation

import com.arkivanov.decompose.ComponentContext
import com.arkivanov.decompose.value.MutableValue
import com.arkivanov.decompose.value.Value
import com.joncasagrande.brincadeirasgostosas.events.PlayerEvents
import com.joncasagrande.brincadeirasgostosas.model.Player

class PlayerComponent(
    componentContext: ComponentContext,
    val listPlayers: MutableList<Player>,
    val onBackClick: () -> Unit,
    val onAddClick: (Player) -> Unit,
    val onRemoveClick: (Player) -> Unit,
) : ComponentContext by componentContext {

    private var _player = MutableValue<Player>(Player.EMPTY_PLAYER)
    val playerState: Value<Player> = _player

    fun onEvent(event: PlayerEvents) {
        when (event) {
            PlayerEvents.onBackClick -> onBackClick()
            is PlayerEvents.onAddPlayer ->{
                _player.value = event.player
            }
            is PlayerEvents.onRemovePlayer -> {
                _player.value = event.player
            }
        }
    }
}