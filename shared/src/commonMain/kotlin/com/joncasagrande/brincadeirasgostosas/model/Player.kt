package com.joncasagrande.brincadeirasgostosas.model

import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import kotlinx.serialization.Serializable

@Serializable
data class Player(
    val name: String,
    val orientation: Orientation,
    val gender: Gender,
    var isActive: MutableState<Boolean> = mutableStateOf(true)
) {

    fun getSubtitleString(): String {
        return "${orientation.getOrientationString()} - ${gender.description}"
    }
    companion object {
        val EMPTY_PLAYER = Player(
            name = "",
            orientation = Orientation.HETEROSEXUAL,
            gender = Gender.FEMALE,
            isActive = mutableStateOf(true)
        )
    }
}
