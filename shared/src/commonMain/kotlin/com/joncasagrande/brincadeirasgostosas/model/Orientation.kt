package com.joncasagrande.brincadeirasgostosas.model

enum class Orientation {
    HETEROSEXUAL,
    HOMOSEXUAL,
    BISEXUAL;

    fun getOrientationString(): String {
        return when (this) {
            HETEROSEXUAL -> "Heterosexual"
            HOMOSEXUAL -> "Homosexual"
            BISEXUAL -> "Bisexual"
        }
    }
    companion object {
        fun from(orientation: String): Orientation = requireNotNull(entries.find { it.getOrientationString() == orientation }) { "No Orientation with value $orientation" }
    }
}