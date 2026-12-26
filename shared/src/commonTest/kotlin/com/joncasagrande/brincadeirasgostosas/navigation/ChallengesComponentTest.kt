package com.joncasagrande.brincadeirasgostosas.navigation

import com.arkivanov.decompose.value.MutableValue
import com.joncasagrande.brincadeirasgostosas.events.ChallengeEvents
import com.joncasagrande.brincadeirasgostosas.model.Categories
import com.joncasagrande.brincadeirasgostosas.model.Challenge
import com.joncasagrande.brincadeirasgostosas.model.Toy
import kotlin.test.Test
import kotlin.test.assertEquals

class ChallengesComponentTest {

    @Test
    fun challengeActionsInvokeTheirCallbacks() {
        val added = mutableListOf<Challenge>()
        val updated = mutableListOf<Challenge>()
        val removed = mutableListOf<Challenge>()
        val component = ChallengesComponent(
            componentContext = testComponentContext(),
            challengeState = MutableValue<List<Challenge>>(emptyList()),
            toyState = MutableValue(emptyList<Toy>()),
            onBackClick = {},
            onAddClick = { added += it },
            onUpdateClick = { updated += it },
            onRemoveClick = { removed += it }
        )
        val challenge = challenge("A challenge")

        component.addChallenge(challenge)
        component.updateChallenge(challenge)
        component.removeChallenge(challenge)

        assertEquals(listOf(challenge), added)
        assertEquals(listOf(challenge), updated)
        assertEquals(listOf(challenge), removed)
    }

    @Test
    fun challengeEventsDispatchBackAddAndDeleteActions() {
        val calls = mutableListOf<String>()
        val challenge = challenge("Event challenge")
        val component = ChallengesComponent(
            componentContext = testComponentContext(),
            challengeState = MutableValue<List<Challenge>>(emptyList()),
            toyState = MutableValue<List<Toy>>(emptyList()),
            onBackClick = { calls += "back" },
            onAddClick = { calls += "add:${it.text}" },
            onUpdateClick = {},
            onRemoveClick = { calls += "delete:${it.text}" }
        )

        component.onEvent(ChallengeEvents.onBackClick)
        component.onEvent(ChallengeEvents.onAddClick(challenge))
        component.onEvent(ChallengeEvents.onDeleteClick(challenge))

        assertEquals(listOf("back", "add:Event challenge", "delete:Event challenge"), calls)
    }

    private fun challenge(text: String) = Challenge(
        id = text,
        allowSelf = false,
        text = text,
        category = Categories.WARMUP,
        actorGender = "any",
        targetGender = "any",
        weight = 1L
    )
}
