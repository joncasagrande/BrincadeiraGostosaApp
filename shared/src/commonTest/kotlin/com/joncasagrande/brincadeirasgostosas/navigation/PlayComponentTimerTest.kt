package com.joncasagrande.brincadeirasgostosas.navigation

import androidx.compose.runtime.mutableStateOf
import com.joncasagrande.brincadeirasgostosas.model.Categories
import com.joncasagrande.brincadeirasgostosas.model.Challenge
import com.joncasagrande.brincadeirasgostosas.model.Gender
import com.joncasagrande.brincadeirasgostosas.model.Orientation
import com.joncasagrande.brincadeirasgostosas.model.Player
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotEquals
import kotlin.test.assertTrue

class PlayComponentTimerTest {

    @Test
    fun configuredTimerStartsAutomaticallyForEachNewChallenge() {
        val component = PlayComponent(
            componentContext = testComponentContext(),
            players = listOf(
                Player("Alex", Orientation.BISEXUAL, Gender.MALE, mutableStateOf(true)),
                Player("Sam", Orientation.BISEXUAL, Gender.FEMALE, mutableStateOf(true))
            ),
            challenges = listOf(challenge("first"), challenge("second")),
            timerDurationSeconds = 90,
            onGoBack = {}
        )
        val firstChallengeId = requireNotNull(component.state.value.round).challenge.id

        assertEquals(90, component.state.value.timerRemainingSeconds)
        assertTrue(component.state.value.isTimerRunning)

        component.nextChallenge()
        val nextChallengeId = requireNotNull(component.state.value.round).challenge.id

        assertNotEquals(firstChallengeId, nextChallengeId)
        assertEquals(90, component.state.value.timerRemainingSeconds)
        assertTrue(component.state.value.isTimerRunning)
    }

    private fun challenge(id: String) = Challenge(
        id = id,
        allowSelf = false,
        text = "Example",
        category = Categories.WARMUP,
        actorGender = "",
        targetGender = "",
        weight = 1L
    )
}
