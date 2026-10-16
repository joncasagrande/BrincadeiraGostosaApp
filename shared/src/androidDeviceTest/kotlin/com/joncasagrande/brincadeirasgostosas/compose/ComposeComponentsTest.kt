package com.joncasagrande.brincadeirasgostosas.compose

import androidx.compose.ui.test.assertCountEquals
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertIsNotEnabled
import androidx.compose.ui.test.assertIsOff
import androidx.compose.ui.test.assertIsOn
import androidx.compose.ui.test.isToggleable
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onAllNodesWithText
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextInput
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.joncasagrande.brincadeirasgostosas.BrincadeirasGostosasTheme
import com.joncasagrande.brincadeirasgostosas.model.Gender
import com.joncasagrande.brincadeirasgostosas.model.Orientation
import com.joncasagrande.brincadeirasgostosas.model.Player
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import kotlin.test.assertEquals

@RunWith(AndroidJUnit4::class)
class ComposeComponentsTest {

    @get:Rule
    val composeRule = createComposeRule()

    @Test
    fun chipDisplaysTextAndInvokesClickWhenEnabled() {
        var clicks = 0
        composeRule.setContent {
            BrincadeirasGostosasTheme {
                Chip(text = "Enabled chip", enabled = true, onClick = { clicks++ })
            }
        }

        composeRule.onNodeWithText("Enabled chip").assertIsDisplayed().performClick()

        assertEquals(1, clicks)
    }

    @Test
    fun chipPreviewDisplaysSampleText() {
        composeRule.setContent {
            BrincadeirasGostosasTheme {
                ChipPreview()
            }
        }

        composeRule.onNodeWithText("Sample Chip").assertIsDisplayed()
    }

    @Test
    fun chipIsDisabledByDefault() {
        composeRule.setContent {
            BrincadeirasGostosasTheme {
                Chip(text = "Disabled chip")
            }
        }

        composeRule.onNodeWithText("Disabled chip")
            .assertIsDisplayed()
            .assertIsNotEnabled()
    }

    @Test
    fun playerItemDisplaysPlayerAndSwitchReflectsActiveState() {
        val player = Player(
            name = "Taylor",
            orientation = Orientation.BISEXUAL,
            gender = Gender.FEMALE
        )
        var rowClickValue: Boolean? = null
        composeRule.setContent {
            BrincadeirasGostosasTheme {
                PlayerItem(player = player, onCheckedChange = { rowClickValue = it })
            }
        }

        composeRule.onNodeWithText("Taylor").assertIsDisplayed()
        composeRule.onNodeWithText("Bisexual - Female").assertIsDisplayed()
        composeRule.onNode(isToggleable())
            .assertIsOn()
            .performClick()
            .assertIsOff()
        composeRule.onNodeWithText("Taylor").performClick()

        assertEquals(false, rowClickValue)
    }

    @Test
    fun playerItemPreviewDisplaysSamplePlayer() {
        composeRule.setContent {
            BrincadeirasGostosasTheme {
                PlayerItemPreview()
            }
        }

        composeRule.onNodeWithText("John Doe").assertIsDisplayed()
        composeRule.onNodeWithText("Heterosexual - Male").assertIsDisplayed()
    }

    @Test
    fun dropdownFieldSelectsAnOptionAndClosesTheMenu() {
        var selectedOption: String? = null
        composeRule.setContent {
            BrincadeirasGostosasTheme {
                DropdownField(
                    label = "Choice",
                    value = "First option",
                    options = listOf("First option", "Second option"),
                    onOptionSelected = { selectedOption = it }
                )
            }
        }

        composeRule.onNodeWithText("▼").performClick()
        composeRule.onNodeWithText("Second option").assertIsDisplayed().performClick()

        assertEquals("Second option", selectedOption)
        composeRule.onAllNodesWithText("Second option").assertCountEquals(0)
    }

    @Test
    fun addPlayerDialogRequiresAllFieldsAndReturnsTheSelectedValues() {
        var addedPlayer: List<String>? = null
        var dismissed = false
        composeRule.setContent {
            BrincadeirasGostosasTheme {
                AddItemDialog(
                    onDismiss = { dismissed = true },
                    onAdd = { name, orientation, gender ->
                        addedPlayer = listOf(name, orientation, gender)
                    }
                )
            }
        }

        composeRule.onNodeWithText("Add").assertIsNotEnabled()
        composeRule.onNodeWithText("Name").performTextInput("Jordan")
        composeRule.onAllNodesWithText("▼")[0].performClick()
        composeRule.onNodeWithText("Heterosexual").performClick()
        composeRule.onAllNodesWithText("▼")[1].performClick()
        composeRule.onNodeWithText("Male").performClick()
        composeRule.onNodeWithText("Add").performClick()

        assertEquals(listOf("Jordan", "Heterosexual", "Male"), addedPlayer)
        assertEquals(true, dismissed)
    }

    @Test
    fun addPlayerDialogCancelDismissesWithoutAdding() {
        var addCalled = false
        var dismissed = false
        composeRule.setContent {
            BrincadeirasGostosasTheme {
                AddItemDialog(
                    onDismiss = { dismissed = true },
                    onAdd = { _, _, _ -> addCalled = true }
                )
            }
        }

        composeRule.onNodeWithText("Cancel").performClick()

        assertEquals(false, addCalled)
        assertEquals(true, dismissed)
    }
}
