package com.joncasagrande.brincadeirasgostosas.model

import androidx.compose.ui.graphics.Color

enum class Categories (val description: String, val color: Color) {
    WARMUP("Aquecimento", Color(0xFFE05555)),
    FOREPLAY("Preliminares", Color(0xFFB8A0D8)),
    MASTURBATION("Masturbação", Color(0xFFB8A0D8)),
    ORAL("Oral", Color(0xFFE8825C)),
    SUBMISSION("Submissão", Color(0xFFE06040)),
    HEAVY("Pesado", Color(0xFFE04040));

    companion object {
        fun from(category: String): Categories = requireNotNull(entries.find { it.description == category }) { "No Category with value $category" }
    }
}