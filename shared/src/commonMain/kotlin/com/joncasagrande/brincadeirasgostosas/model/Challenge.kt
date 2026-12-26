package com.joncasagrande.brincadeirasgostosas.model

import androidx.compose.ui.graphics.Color
const val ANY = "any"
data class Challenge(
    val id: String,
    val allowSelf: Boolean,
    val text: String,
    val category: Categories,
    val actorGender: String,
    val targetGender: String,
    val weight: Long,
    val toy: Toy? = null,
) {
    fun getTagList(): List<String> {
        val tags = mutableListOf<String>()
        if (category.description.isNotEmpty()) tags.add(category.description)
        if (targetGender.isNotEmpty() && targetGender != ANY ) tags.add(targetGender)
        toy?.let { tags.add(it.name) }
        return tags
    }

    fun getChallengeColor(): Color {
        return category.color
    }
}