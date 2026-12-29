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

    fun loadToys(): List<Toy> {
        val storedToys = settings.getStringOrNull(TOYS_KEY)
            ?.let { json.decodeFromString<List<StoredToy>>(it) }

        if (storedToys == null) {
            val defaultToys = Toy.defaultToys()
            saveToys(defaultToys)
            return defaultToys
        }

        return storedToys.map(StoredToy::toToy)
    }

    fun saveToys(toys: List<Toy>) {
        settings.putString(
            TOYS_KEY,
            json.encodeToString(toys.map(Toy::toStoredToy))
        )
    }

    fun clearToys() {
        settings.remove(TOYS_KEY)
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

    fun hasCompletedTutorial(): Boolean =
        settings.getBoolean(TUTORIAL_COMPLETED_KEY, false)

    fun saveTutorialCompleted() {
        settings.putBoolean(TUTORIAL_COMPLETED_KEY, true)
    }

    companion object {
        const val DEFAULT_TIMER_DURATION_SECONDS = 30

        private const val PLAYERS_KEY = "players"
        private const val TOYS_KEY = "toys"
        private const val CHALLENGES_KEY = "challenges"
        private const val TIMER_DURATION_SECONDS_KEY = "timer_duration_seconds"
        private const val TUTORIAL_COMPLETED_KEY = "tutorial_completed"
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
private data class StoredToy(
    val name: String,
    val imageKey: String = ToyImage.DEFAULT,
    val isActive: Boolean = true,
    val nameKey: String? = null
)

@Serializable
private data class StoredChallenge(
    val id: String,
    val allowSelf: Boolean,
    val text: String,
    val category: String,
    val actorGender: String,
    val targetGender: String,
    val weight: Long,
    val toyName: String? = null,
    val toyKey: String? = null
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

private fun Toy.toStoredToy() = StoredToy(
    name = name,
    imageKey = imageKey,
    isActive = isActive.value,
    nameKey = nameKey
)

private fun StoredToy.toToy() = Toy(
    name = name,
    imageKey = imageKey,
    isActive = androidx.compose.runtime.mutableStateOf(isActive),
    nameKey = nameKey
)

private fun Challenge.toStoredChallenge() = StoredChallenge(
    id = id,
    allowSelf = allowSelf,
    text = text,
    category = category.description,
    actorGender = actorGender,
    targetGender = targetGender,
    weight = weight,
    toyName = toy?.name,
    toyKey = toy?.nameKey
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
    weight = weight,
    toy = toyName?.let { Toy(name = it, nameKey = toyKey) }
)
