package com.joncasagrande.brincadeirasgostosas.navigation

import androidx.compose.runtime.mutableStateOf
import com.joncasagrande.brincadeirasgostosas.model.Categories
import com.joncasagrande.brincadeirasgostosas.model.Challenge
import com.joncasagrande.brincadeirasgostosas.model.Gender
import com.joncasagrande.brincadeirasgostosas.model.Orientation
import com.joncasagrande.brincadeirasgostosas.model.Player
import com.joncasagrande.brincadeirasgostosas.model.Toy
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull

class PlayComponentTest {

    @Test
    fun gameNeedsAtLeastTwoActivePlayers() {
        val players = listOf(player("Alex", active = true), player("Sam", active = false))

        val component = playComponent(players, challenges = listOf(challenge()))

        assertEquals(PlayStatus.NEEDS_PLAYERS, component.state.value.status)
        assertNull(component.state.value.round)
    }

    @Test
    fun firstRoundUsesCompatibleChallengeAndAdvancesActorIndex() {
        val changedActorIndices = mutableListOf<Int>()
        val players = listOf(
            player("Alex", Gender.MALE, Orientation.HETEROSEXUAL),
            player("Sam", Gender.FEMALE, Orientation.HOMOSEXUAL)
        )
        val challenges = listOf(
            challenge(id = "wrong-genders", actorGender = "F", targetGender = "M"),
            challenge(id = "compatible", actorGender = "M", targetGender = "F")
        )

        val component = playComponent(players, challenges) {
            changedActorIndices += it
        }

        assertEquals(PlayStatus.READY, component.state.value.status)
        assertEquals("Alex", component.state.value.round?.actor?.name)
        assertEquals("Sam", component.state.value.round?.target?.name)
        assertEquals("compatible", component.state.value.round?.challenge?.id)
        assertEquals(listOf(1), changedActorIndices)
    }

    @Test
    fun priorityChallengesAreDrawnBeforeRegularChallenges() {
        val players = listOf(
            player("Alex", Gender.MALE, Orientation.BISEXUAL),
            player("Sam", Gender.FEMALE, Orientation.BISEXUAL)
        )
        val component = playComponent(
            players,
            listOf(
                challenge(id = "regular", weight = 2L),
                challenge(id = "priority", weight = 1L)
            )
        )

        assertEquals("priority", component.state.value.round?.challenge?.id)
        component.nextChallenge()
        assertEquals("regular", component.state.value.round?.challenge?.id)
    }

    @Test
    fun noCompatibleChallengeIsReported() {
        val players = listOf(
            player("Alex", Gender.MALE, Orientation.HETEROSEXUAL),
            player("Sam", Gender.FEMALE, Orientation.HOMOSEXUAL)
        )

        val component = playComponent(
            players,
            listOf(challenge(actorGender = "X", targetGender = "X"))
        )

        assertEquals(PlayStatus.NO_COMPATIBLE_CHALLENGE, component.state.value.status)
        assertNull(component.state.value.round)
    }

    @Test
    fun toyChallengesRequireAnAvailableToy() {
        val players = listOf(
            player("Alex", orientation = Orientation.BISEXUAL),
            player("Sam", Gender.FEMALE, Orientation.BISEXUAL)
        )
        val challengeWithToy = challenge(toy = Toy("Vibrator"))

        val unavailableToyComponent = playComponent(players, listOf(challengeWithToy))
        val availableToyComponent = playComponent(
            players,
            listOf(challengeWithToy),
            toys = listOf(Toy("Vibrator"))
        )
        val inactiveToy = Toy("Vibrator").apply { isActive.value = false }
        val inactiveToyComponent = playComponent(
            players,
            listOf(challengeWithToy),
            toys = listOf(inactiveToy)
        )

        assertEquals(PlayStatus.NO_COMPATIBLE_CHALLENGE, unavailableToyComponent.state.value.status)
        assertEquals("challenge", availableToyComponent.state.value.round?.challenge?.id)
        assertEquals(PlayStatus.NO_COMPATIBLE_CHALLENGE, inactiveToyComponent.state.value.status)
    }

    @Test
    fun advancingPastTheLastCategoryFinishesAndReturnsToPreviousScreen() {
        var backCalls = 0
        val component = PlayComponent(
            componentContext = testComponentContext(),
            players = emptyList(),
            challenges = emptyList(),
            onGoBack = { backCalls++ }
        )

        repeat(Categories.entries.lastIndex) {
            component.nextCategory()
        }
        assertEquals(Categories.entries.last(), component.state.value.category)

        component.nextCategory()

        assertEquals(PlayStatus.FINISHED, component.state.value.status)
        assertEquals(1, backCalls)
        component.nextChallenge()
        assertEquals(1, backCalls)
    }

    private fun playComponent(
        players: List<Player>,
        challenges: List<Challenge>,
        toys: List<Toy> = emptyList(),
        onActorIndexChanged: (Int) -> Unit = {}
    ) = PlayComponent(
        componentContext = testComponentContext(),
        players = players,
        challenges = challenges,
        availableToys = toys,
        onActorIndexChanged = onActorIndexChanged,
        onGoBack = {}
    )

    private fun player(
        name: String,
        gender: Gender = Gender.MALE,
        orientation: Orientation = Orientation.BISEXUAL,
        active: Boolean = true
    ) = Player(name, orientation, gender, mutableStateOf(active))

    private fun challenge(
        id: String = "challenge",
        actorGender: String = "",
        targetGender: String = "",
        weight: Long = 1L,
        toy: Toy? = null
    ) = Challenge(
        id = id,
        allowSelf = false,
        text = "Example",
        category = Categories.WARMUP,
        actorGender = actorGender,
        targetGender = targetGender,
        weight = weight,
        toy = toy
    )
}
