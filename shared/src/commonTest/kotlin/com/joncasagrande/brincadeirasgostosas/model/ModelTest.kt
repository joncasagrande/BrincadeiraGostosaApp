package com.joncasagrande.brincadeirasgostosas.model

import androidx.compose.runtime.mutableStateOf
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith

class ModelTest {

    @Test
    fun genderIsParsedFromItsDescription() {
        assertEquals(Gender.MALE, Gender.from("Male"))
        assertEquals(Gender.FEMALE, Gender.from("Female"))
        assertFailsWith<IllegalArgumentException> { Gender.from("male") }
    }

    @Test
    fun orientationDescriptionsRoundTrip() {
        Orientation.entries.forEach { orientation ->
            assertEquals(orientation, Orientation.from(orientation.getOrientationString()))
        }
        assertFailsWith<IllegalArgumentException> { Orientation.from("Unknown") }
    }

    @Test
    fun categoryIsParsedFromItsDescription() {
        Categories.entries.forEach { category ->
            assertEquals(category, Categories.from(category.description))
        }
        assertFailsWith<IllegalArgumentException> { Categories.from("Unknown") }
    }

    @Test
    fun challengeExposesCategoryAndTargetAsTags() {
        val challenge = challenge()

        assertEquals(listOf("Aquecimento", "F"), challenge.getTagList())
        assertEquals(Categories.WARMUP.color, challenge.getChallengeColor())
    }

    @Test
    fun challengeOmitsAnEmptyTargetTag() {
        assertEquals(listOf("Aquecimento"), challenge(targetGender = "").getTagList())
    }

    @Test
    fun playerSubtitleCombinesOrientationAndGender() {
        val player = Player(
            name = "Alex",
            orientation = Orientation.BISEXUAL,
            gender = Gender.FEMALE,
            isActive = mutableStateOf(false)
        )

        assertEquals("Bisexual - Female", player.getSubtitleString())
        assertEquals(false, player.isActive.value)
    }

    @Test
    fun defaultToysIncludeNamesAndImages() {
        val toys = Toy.defaultToys()

        assertEquals(10, toys.size)
        assertEquals(
            setOf(
                "Vibrador",
                "Onahole",
                "Plug anal",
                "Venda",
                "Algemas de pulso",
                "Açoitador",
                "Miçangas anais",
                "Mordaça",
                "Dildo",
                "Corda",
            ),
            toys.map { it.name }.toSet()
        )
        assertEquals(false, toys.any { it.imageKey == ToyImage.DEFAULT })
        assertEquals(
            setOf(
                ToyNameKeys.VIBRATOR,
                ToyNameKeys.ONAHOLE,
                ToyNameKeys.BUTT_PLUG,
                ToyNameKeys.BLINDFOLD,
                ToyNameKeys.WRIST_CUFFS,
                ToyNameKeys.FLOGGER,
                ToyNameKeys.ANAL_BEADS,
                ToyNameKeys.BALL_GAG,
                ToyNameKeys.DILDO,
                ToyNameKeys.ROPE,
            ),
            toys.mapNotNull { it.nameKey }.toSet()
        )
    }

    private fun challenge(targetGender: String = "F") = Challenge(
        id = "warmup-1",
        allowSelf = false,
        text = "Example",
        category = Categories.WARMUP,
        actorGender = "M",
        targetGender = targetGender,
        weight = 1L
    )
}
