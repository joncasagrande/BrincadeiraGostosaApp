package com.joncasagrande.brincadeirasgostosas.model

import kotlinx.serialization.Serializable

@Serializable
data class Player(
    val name: String,
    val orientation: Orientation,
    val gender: Gender,
    var isActive: Boolean = true
) {

    fun getSubtitleString(): String {
        return "${orientation.getOrientationString()} - ${gender.getGenderString()}"
    }
    companion object {
        val EMPTY_PLAYER = Player(
            name = "",
            orientation = Orientation.HETEROSEXUAL,
            gender = Gender.FEMALE,
            isActive = true
        )
    }
}
