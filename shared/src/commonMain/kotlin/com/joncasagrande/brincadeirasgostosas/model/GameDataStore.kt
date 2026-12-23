package com.joncasagrande.brincadeirasgostosas.model

import com.russhwolf.settings.Settings
import kotlinx.serialization.Serializable
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json

class GameDataStore(
    private val settings: Settings = Settings()
) {
    private val json = Json {
        ignoreUnknownKeys = true
    }

    fun loadPlayers(): List<Player> =
        settings.getStringOrNull(PLAYERS_KEY)
            ?.let { json.decodeFromString<List<StoredPlayer>>(it) }
            .orEmpty()
            .map { it.toPlayer() }

    fun savePlayers(players: List<Player>) {
        settings.putString(
            PLAYERS_KEY,
            json.encodeToString(players.map(Player::toStoredPlayer))
        )
    }

    fun loadChallenges(): List<Challenge>? =
        settings.getStringOrNull(CHALLENGES_KEY)
            ?.let { json.decodeFromString<List<StoredChallenge>>(it) }
            ?.map { it.toChallenge() }

    fun saveChallenges(challenges: List<Challenge>) {
        settings.putString(
            CHALLENGES_KEY,
            json.encodeToString(challenges.map(Challenge::toStoredChallenge))
        )
    }

    fun clearChallenges() {
        settings.remove(CHALLENGES_KEY)
    }

    fun loadTimerDurationSeconds(): Int =
        settings.getInt(TIMER_DURATION_SECONDS_KEY, DEFAULT_TIMER_DURATION_SECONDS)

    fun saveTimerDurationSeconds(durationSeconds: Int) {
        require(durationSeconds > 0) { "Timer duration must be greater than zero" }
        settings.putInt(TIMER_DURATION_SECONDS_KEY, durationSeconds)
    }

    companion object {
        const val DEFAULT_TIMER_DURATION_SECONDS = 30

        private const val PLAYERS_KEY = "players"
        private const val CHALLENGES_KEY = "challenges"
        private const val TIMER_DURATION_SECONDS_KEY = "timer_duration_seconds"
    }
}

@Serializable
private data class StoredPlayer(
    val name: String,
    val orientation: String,
    val gender: String,
    val isActive: Boolean
)

@Serializable
private data class StoredChallenge(
    val id: String,
    val allowSelf: Boolean,
    val text: String,
    val category: String,
    val actorGender: String,
    val targetGender: String,
    val weight: Long
)

private fun Player.toStoredPlayer() = StoredPlayer(
    name = name,
    orientation = orientation.name,
    gender = gender.name,
    isActive = isActive.value
)

private fun StoredPlayer.toPlayer() = Player(
    name = name,
    orientation = Orientation.valueOf(orientation),
    gender = Gender.valueOf(gender),
    isActive = androidx.compose.runtime.mutableStateOf(isActive)
)

private fun Challenge.toStoredChallenge() = StoredChallenge(
    id = id,
    allowSelf = allowSelf,
    text = text,
    category = category.description,
    actorGender = actorGender,
    targetGender = targetGender,
    weight = weight
)

private fun StoredChallenge.toChallenge() = Challenge(
    id = id,
    allowSelf = allowSelf,
    text = text,
    category = Categories.entries.firstOrNull {
        it.description == category || it.name == category
    } ?: error("Unknown challenge category: $category"),
    actorGender = actorGender,
    targetGender = targetGender,
    weight = weight
)
