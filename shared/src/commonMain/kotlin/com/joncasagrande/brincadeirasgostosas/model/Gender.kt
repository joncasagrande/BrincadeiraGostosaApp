package com.joncasagrande.brincadeirasgostosas.model

enum class Gender(val description: String) {
    MALE("Male"), FEMALE("Female");

    companion object {
        fun from(gender: String): Gender = requireNotNull(entries.find { it.description == gender }) { "No Gender with value $gender" }
    }
}