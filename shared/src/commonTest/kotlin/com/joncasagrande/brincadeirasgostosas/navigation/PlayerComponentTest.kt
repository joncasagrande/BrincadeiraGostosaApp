package com.joncasagrande.brincadeirasgostosas.navigation

import com.joncasagrande.brincadeirasgostosas.events.PlayerEvents
import com.joncasagrande.brincadeirasgostosas.model.Gender
import com.joncasagrande.brincadeirasgostosas.model.Orientation
import com.joncasagrande.brincadeirasgostosas.model.Player
import kotlin.test.Test
import kotlin.test.assertEquals

class PlayerComponentTest {

    @Test
    fun addEventUpdatesPlayersAndDoesNotAddTheSamePlayerTwice() {
        val addedPlayers = mutableListOf<Player>()
        val player = Player("Alex", Orientation.BISEXUAL, Gender.FEMALE)
        val component = PlayerComponent(
            componentContext = testComponentContext(),
            initialPlayers = emptyList(),
            onBackClick = {},
            onAddClick = { addedPlayers += it },
            onRemoveClick = {}
        )

        component.onEvent(PlayerEvents.onAddPlayer(player))
        component.onEvent(PlayerEvents.onAddPlayer(player))

        assertEquals(listOf(player), component.players.value)
        assertEquals(listOf(player), addedPlayers)
    }

    @Test
    fun removeAndActiveUpdatesInvokeTheirCallbacks() {
        val player = Player("Alex", Orientation.BISEXUAL, Gender.FEMALE)
        val removedPlayers = mutableListOf<Player>()
        val updatedPlayers = mutableListOf<Player>()
        val component = PlayerComponent(
            componentContext = testComponentContext(),
            initialPlayers = listOf(player),
            onBackClick = {},
            onAddClick = {},
            onRemoveClick = { removedPlayers += it },
            onPlayerUpdated = { updatedPlayers += it }
        )

        component.setPlayerActive(player, false)
        component.onEvent(PlayerEvents.onRemovePlayer(player))

        assertEquals(false, player.isActive.value)
        assertEquals(listOf(player), updatedPlayers)
        assertEquals(emptyList(), component.players.value)
        assertEquals(listOf(player), removedPlayers)
    }

    @Test
    fun backEventInvokesCallback() {
        var backCalls = 0
        val component = PlayerComponent(
            componentContext = testComponentContext(),
            initialPlayers = emptyList(),
            onBackClick = { backCalls++ },
            onAddClick = {},
            onRemoveClick = {}
        )

        component.onEvent(PlayerEvents.onBackClick)

        assertEquals(1, backCalls)
    }
}
