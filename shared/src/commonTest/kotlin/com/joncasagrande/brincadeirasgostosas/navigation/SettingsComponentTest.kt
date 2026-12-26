package com.joncasagrande.brincadeirasgostosas.navigation

import com.joncasagrande.brincadeirasgostosas.events.ConfigEvents
import kotlin.test.Test
import kotlin.test.assertEquals

class SettingsComponentTest {

    @Test
    fun settingsEventsInvokeTheirMatchingCallbacks() {
        val calls = mutableListOf<String>()
        val component = SettingsComponent(
            componentContext = testComponentContext(),
            onBackClick = { calls += "back" },
            onPlayerClick = { calls += "players" },
            onChallengesClick = { calls += "challenges" },
            onToysClick = { calls += "toys" },
            onTimerClick = { calls += "timer" },
            onResetClick = { calls += "reset" }
        )

        listOf(
            ConfigEvents.onBackClick,
            ConfigEvents.onPlayerClick,
            ConfigEvents.onChallengesClick,
            ConfigEvents.onToysClick,
            ConfigEvents.onTimerClick,
            ConfigEvents.onResetClick
        ).forEach(component::onEvent)

        assertEquals(
            listOf("back", "players", "challenges", "toys", "timer", "reset"),
            calls
        )
    }
}
