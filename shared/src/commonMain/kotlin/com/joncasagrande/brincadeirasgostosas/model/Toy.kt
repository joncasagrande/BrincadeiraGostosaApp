package com.joncasagrande.brincadeirasgostosas.model

import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf

data class Toy(
    val name: String,
    var isActive: MutableState<Boolean> = mutableStateOf(true)
)
