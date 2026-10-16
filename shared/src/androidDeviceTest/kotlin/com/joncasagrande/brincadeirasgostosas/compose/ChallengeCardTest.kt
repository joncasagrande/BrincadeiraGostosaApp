package com.joncasagrande.brincadeirasgostosas.compose

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.joncasagrande.brincadeirasgostosas.BrincadeirasGostosasTheme
import com.joncasagrande.brincadeirasgostosas.model.Categories
import com.joncasagrande.brincadeirasgostosas.model.Challenge
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import kotlin.test.assertEquals

@RunWith(AndroidJUnit4::class)
class ChallengeCardTest {

    @get:Rule
    val composeRule = createComposeRule()

    @Test
    fun displaysChallengeTextAndTags() {
        composeRule.setContent {
            BrincadeirasGostosasTheme {
                ChallengeCard(
                    challenge = challenge(),
                    onClick = {}
                )
            }
        }

        composeRule.onNodeWithText("Sample challenge").assertIsDisplayed()
        composeRule.onNodeWithText("Aquecimento").assertIsDisplayed()
        composeRule.onNodeWithText("F").assertIsDisplayed()
    }

    @Test
    fun clickingCardInvokesCallback() {
        var clickCount = 0
        composeRule.setContent {
            BrincadeirasGostosasTheme {
                ChallengeCard(
                    challenge = challenge(),
                    onClick = { clickCount++ }
                )
            }
        }

        composeRule.onNodeWithText("Sample challenge").performClick()

        assertEquals(1, clickCount)
    }

    @Test
    fun previewDisplaysItsSampleChallenge() {
        composeRule.setContent {
            BrincadeirasGostosasTheme {
                ChallengeCardPreview()
            }
        }

        composeRule.onNodeWithText("Sample Challenge").assertIsDisplayed()
        composeRule.onNodeWithText("Masturbação").assertIsDisplayed()
        composeRule.onNodeWithText("Female").assertIsDisplayed()
    }

    private fun challenge() = Challenge(
        id = "sample",
        allowSelf = false,
        text = "Sample challenge",
        category = Categories.WARMUP,
        actorGender = "M",
        targetGender = "F",
        weight = 1L
    )
}
