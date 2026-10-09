package com.joncasagrande.brincadeirasgostosas.model

import brincadeirasgostosas.shared.generated.resources.Res
import kotlinx.serialization.Serializable
import kotlinx.serialization.decodeFromString
import kotlinx.serialization.json.Json

private val challengeJson = Json {
    ignoreUnknownKeys = true
}

@Serializable
private data class ChallengeFile(
    val challenges: List<ChallengeEntry>
)

@Serializable
private data class ChallengeEntry(
    val id: String,
    val allowSelf: Boolean,
    val text: String,
    val category: String,
    val actorGender: String,
    val targetGender: String,
    val weight: Long
)

suspend fun loadBundledChallenges(): List<Challenge> {
    val jsonText = Res.readBytes("files/challenges.json").decodeToString()
    return challengeJson.decodeFromString<ChallengeFile>(jsonText)
        .challenges
        .map { entry ->
            Challenge(
                id = entry.id,
                allowSelf = entry.allowSelf,
                text = entry.text,
                category = Categories.from(entry.category),
                actorGender = entry.actorGender,
                targetGender = entry.targetGender,
                weight = entry.weight
            )
        }
}
