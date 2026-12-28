package com.joncasagrande.brincadeirasgostosas.navigation

import com.arkivanov.decompose.ComponentContext
import com.arkivanov.decompose.value.MutableValue
import com.arkivanov.decompose.value.Value
import com.joncasagrande.brincadeirasgostosas.model.Categories
import com.joncasagrande.brincadeirasgostosas.model.Challenge
import com.joncasagrande.brincadeirasgostosas.model.Gender
import com.joncasagrande.brincadeirasgostosas.model.GameDataStore
import com.joncasagrande.brincadeirasgostosas.model.Orientation
import com.joncasagrande.brincadeirasgostosas.model.Player
import com.joncasagrande.brincadeirasgostosas.model.Toy
import kotlin.time.TimeMark
import kotlin.time.TimeSource

data class GameRound(
    val actor: Player,
    val target: Player,
    val challenge: Challenge
)

enum class PlayStatus {
    READY,
    NEEDS_PLAYERS,
    NO_COMPATIBLE_CHALLENGE,
    FINISHED
}

data class PlayState(
    val category: Categories? = null,
    val round: GameRound? = null,
    val status: PlayStatus = PlayStatus.READY,
    val timerRemainingSeconds: Int? = null,
    val isTimerRunning: Boolean = false
)

class PlayComponent(
    componentContext: ComponentContext,
    private val players: List<Player>,
    private val challenges: List<Challenge>,
    private val availableToys: List<Toy> = emptyList(),
    private val timerDurationSeconds: Int = GameDataStore.DEFAULT_TIMER_DURATION_SECONDS,
    startingActorIndex: Int = 0,
    private val onActorIndexChanged: (Int) -> Unit = {},
    private val onGoBack: () -> Unit
) : ComponentContext by componentContext {

    private data class ChallengeDeck(
        val priority: MutableList<Challenge>,
        val regular: MutableList<Challenge>
    )

    private val decks = mutableMapOf<Categories, ChallengeDeck>()
    private var nextActorIndex = startingActorIndex.coerceAtLeast(0)
    private var categoryIndex = 0
    private var timerStartMark: TimeMark? = null

    private val _state = MutableValue(PlayState())
    val state: Value<PlayState> = _state

    init {
        startGame()
    }

    fun onBackClick() {
        onGoBack()
    }

    private fun startTimer() {
        timerStartMark = TimeSource.Monotonic.markNow()
        _state.value = _state.value.copy(
            timerRemainingSeconds = timerDurationSeconds,
            isTimerRunning = true
        )
    }

    fun updateTimer() {
        val startMark = timerStartMark ?: return
        val elapsedSeconds = startMark.elapsedNow().inWholeSeconds.toInt()
        val remainingSeconds = (timerDurationSeconds - elapsedSeconds).coerceAtLeast(0)
        if (remainingSeconds != _state.value.timerRemainingSeconds) {
            _state.value = _state.value.copy(
                timerRemainingSeconds = remainingSeconds,
                isTimerRunning = remainingSeconds > 0
            )
            if (remainingSeconds == 0) timerStartMark = null
        }
    }

    fun nextChallenge() {
        if (_state.value.status == PlayStatus.FINISHED) return
        clearTimer()
        drawRound()
    }

    fun nextCategory() {
        if (_state.value.status == PlayStatus.FINISHED) return

        clearTimer()
        if (categoryIndex >= Categories.entries.lastIndex) {
            _state.value = PlayState(status = PlayStatus.FINISHED)
            onGoBack()
            return
        }

        categoryIndex++
        drawRound(resetDeck = true)
    }

    private fun startGame() {
        categoryIndex = 0
        drawRound(resetDeck = true)
    }

    private fun clearTimer() {
        timerStartMark = null
        _state.value = _state.value.copy(
            timerRemainingSeconds = null,
            isTimerRunning = false
        )
    }

    private fun drawRound(resetDeck: Boolean = false) {
        val activePlayers = players.filter { it.isActive.value }
        if (activePlayers.size < 2) {
            _state.value = PlayState(
                category = Categories.entries.getOrNull(categoryIndex),
                status = PlayStatus.NEEDS_PLAYERS
            )
            return
        }

        val category = Categories.entries.getOrNull(categoryIndex)
        if (category == null) {
            _state.value = PlayState(status = PlayStatus.FINISHED)
            return
        }

        val deck = if (resetDeck || category !in decks) {
            createDeck(category).also { decks[category] = it }
        } else {
            decks.getValue(category)
        }

        val playerCount = players.size
        val startIndex = nextActorIndex % playerCount
        for (offset in players.indices) {
            val actorIndex = (startIndex + offset) % playerCount
            val actor = players[actorIndex]
            if (!actor.isActive.value) continue

            val targets = players.filter { target ->
                target.isActive.value &&
                    target !== actor &&
                    isEligibleTarget(actor, target)
            }
            if (targets.isEmpty()) continue

            val target = targets.random()
            val selectedChallenge =
                takeCompatible(deck.priority, actor, target)
                    ?: takeCompatible(deck.regular, actor, target)
                    ?: challenges
                        .asSequence()
                        .filter { it.category == category }
                        .filter { isCompatible(it, actor, target) }
                        .toList()
                        .randomOrNull()

            if (selectedChallenge != null) {
                nextActorIndex = (actorIndex + 1) % playerCount
                onActorIndexChanged(nextActorIndex)
                _state.value = PlayState(
                    category = category,
                    round = GameRound(actor, target, selectedChallenge),
                    status = PlayStatus.READY
                )
                startTimer()
                return
            }
        }

        _state.value = PlayState(
            category = category,
            status = PlayStatus.NO_COMPATIBLE_CHALLENGE
        )
    }

    private fun createDeck(category: Categories): ChallengeDeck {
        val categoryChallenges = challenges.filter { it.category == category }
        return ChallengeDeck(
            priority = categoryChallenges.filter { it.weight == 1L }.shuffled().toMutableList(),
            regular = categoryChallenges.filter { it.weight != 1L }.shuffled().toMutableList()
        )
    }

    private fun takeCompatible(
        pool: MutableList<Challenge>,
        actor: Player,
        target: Player
    ): Challenge? {
        val matchIndex = pool.indexOfFirst { isCompatible(it, actor, target) }
        return if (matchIndex >= 0) pool.removeAt(matchIndex) else null
    }

    private fun isEligibleTarget(actor: Player, target: Player): Boolean =
        when (actor.orientation) {
            Orientation.HETEROSEXUAL -> actor.gender != target.gender
            Orientation.HOMOSEXUAL -> actor.gender == target.gender
            Orientation.BISEXUAL -> true
        }

    private fun isCompatible(
        challenge: Challenge,
        actor: Player,
        target: Player
    ): Boolean =
        matchesGender(challenge.actorGender, actor.gender) &&
            matchesGender(challenge.targetGender, target.gender) &&
            (challenge.allowSelf || actor !== target) &&
        (challenge.toy?.let { requiredToy ->
            availableToys.any { toy ->
                (
                    if (requiredToy.nameKey != null)
                        toy.nameKey == requiredToy.nameKey
                    else
                        toy.name == requiredToy.name
                ) && toy.isActive.value
            }
        } ?: true)

    private fun matchesGender(challengeGender: String, playerGender: Gender): Boolean =
        challengeGender.isBlank() ||
            challengeGender.equals("any", ignoreCase = true) ||
            challengeGender.equals(playerGender.name.first().toString(), ignoreCase = true)
}
