package com.joncasagrande.brincadeirasgostosas.model

import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf

data class Toy(
    val name: String,
    val imageKey: String = ToyImage.DEFAULT,
    var isActive: MutableState<Boolean> = mutableStateOf(true),
    val nameKey: String? = null,
) {
    companion object {
        fun defaultToys(): List<Toy> = listOf(
            Toy("Vibrador", ToyImage.VIBRATOR, nameKey = ToyNameKeys.VIBRATOR),
            Toy("Onahole", ToyImage.ONAHOLE, nameKey = ToyNameKeys.ONAHOLE),
            Toy("Plug anal", ToyImage.BUTT_PLUG, nameKey = ToyNameKeys.BUTT_PLUG),
            Toy("Venda", ToyImage.BLINDFOLD, nameKey = ToyNameKeys.BLINDFOLD),
            Toy("Algemas de pulso", ToyImage.WRIST_CUFFS, nameKey = ToyNameKeys.WRIST_CUFFS),
            Toy("Açoitador", ToyImage.FLOGGER, nameKey = ToyNameKeys.FLOGGER),
            Toy("Miçangas anais", ToyImage.ANAL_BEADS, nameKey = ToyNameKeys.ANAL_BEADS),
            Toy("Mordaça", ToyImage.BALL_GAG, nameKey = ToyNameKeys.BALL_GAG),
            Toy("Dildo", ToyImage.DILDO, nameKey = ToyNameKeys.DILDO),
            Toy("Corda", ToyImage.ROPE, nameKey = ToyNameKeys.ROPE),
        )
    }
}

object ToyNameKeys {
    const val VIBRATOR = "toy_vibrator"
    const val ONAHOLE = "toy_onahole"
    const val BUTT_PLUG = "toy_butt_plug"
    const val BLINDFOLD = "toy_blindfold"
    const val WRIST_CUFFS = "toy_wrist_cuffs"
    const val FLOGGER = "toy_flogger"
    const val ANAL_BEADS = "toy_anal_beads"
    const val BALL_GAG = "toy_ball_gag"
    const val DILDO = "toy_dildo"
    const val ROPE = "toy_rope"
}

object ToyImage {
    const val DEFAULT = "toy_default"
    const val VIBRATOR = "toy_vibrator"
    const val ONAHOLE = "toy_onahole"
    const val BUTT_PLUG = "toy_butt_plug"
    const val BLINDFOLD = "toy_blindfold"
    const val WRIST_CUFFS = "toy_wrist_cuffs"
    const val FLOGGER = "toy_flogger"
    const val ANAL_BEADS = "toy_anal_beads"
    const val BALL_GAG = "toy_ball_gag"
    const val DILDO = "toy_dildo"
    const val ROPE = "toy_rope"

    const val LEGACY_HANDCUFFS = "toy_handcuffs"
    const val LEGACY_DILDOS = "toy_dildos"
}
