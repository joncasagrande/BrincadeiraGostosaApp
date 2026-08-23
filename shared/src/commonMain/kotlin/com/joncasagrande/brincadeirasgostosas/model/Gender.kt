package com.joncasagrande.brincadeirasgostosas.model

enum class Gender {
    MALE, FEMALE;

    fun getGenderString(): String {
        return when (this) {
            MALE -> "Male"
            FEMALE -> "Female"
        }
    }

    companion object {
        fun from(gender: String): Gender = requireNotNull(entries.find { it.getGenderString() == gender }) { "No Gender with value $gender" }
    }
}