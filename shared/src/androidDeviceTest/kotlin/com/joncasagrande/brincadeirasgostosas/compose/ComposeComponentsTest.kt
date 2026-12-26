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
import com.arkivanov.decompose.DefaultComponentContext
import com.arkivanov.essenty.lifecycle.LifecycleRegistry
import com.joncasagrande.brincadeirasgostosas.BrincadeirasGostosasTheme
import com.joncasagrande.brincadeirasgostosas.model.Gender
import com.joncasagrande.brincadeirasgostosas.model.Orientation
import com.joncasagrande.brincadeirasgostosas.model.Player
import com.joncasagrande.brincadeirasgostosas.navigation.SettingsComponent
import com.joncasagrande.brincadeirasgostosas.ui.SettingsScreen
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
        var cardClicked = false
        composeRule.setContent {
            BrincadeirasGostosasTheme {
                PlayerItem(
                    player = player,
                    onClick = { cardClicked = true },
                    onCheckedChange = { player.isActive.value = it }
                )
            }
        }

        composeRule.onNodeWithText("Taylor").assertIsDisplayed()
        composeRule.onNodeWithText("Female").assertIsDisplayed()
        composeRule.onNode(isToggleable())
            .assertIsOn()
            .performClick()
            .assertIsOff()
        composeRule.onNodeWithText("Taylor").performClick()

        assertEquals(true, cardClicked)
    }

    @Test
    fun playerItemPreviewDisplaysSamplePlayer() {
        composeRule.setContent {
            BrincadeirasGostosasTheme {
                PlayerItemPreview()
            }
        }

        composeRule.onNodeWithText("John Doe").assertIsDisplayed()
        composeRule.onNodeWithText("Male").assertIsDisplayed()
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

    @Test
    fun editPlayerDialogStartsWithPlayerDataAndSavesChanges() {
        val player = Player("Jordan", Orientation.HOMOSEXUAL, Gender.FEMALE)
        var savedPlayer: List<String>? = null
        composeRule.setContent {
            BrincadeirasGostosasTheme {
                AddItemDialog(
                    onDismiss = {},
                    onAdd = { name, orientation, gender ->
                        savedPlayer = listOf(name, orientation, gender)
                    },
                    player = player
                )
            }
        }

        composeRule.onNodeWithText("Edit Player").assertIsDisplayed()
        composeRule.onNodeWithText("Jordan").assertIsDisplayed()
        composeRule.onNodeWithText("Homosexual").assertIsDisplayed()
        composeRule.onNodeWithText("Female").assertIsDisplayed()
        composeRule.onNodeWithText("Save").performClick()

        assertEquals(listOf("Jordan", "Homosexual", "Female"), savedPlayer)
    }

    @Test
    fun resetOnlyRunsAfterConfirmation() {
        var resetCount = 0
        val component = SettingsComponent(
            componentContext = DefaultComponentContext(LifecycleRegistry()),
            onBackClick = {},
            onPlayerClick = {},
            onChallengesClick = {},
            onToysClick = {},
            onTimerClick = {},
            onResetClick = { resetCount++ }
        )
        composeRule.setContent {
            BrincadeirasGostosasTheme {
                SettingsScreen(component)
            }
        }

        composeRule.onNodeWithText("Reset").performClick()
        composeRule.onNodeWithText("Confirm reset").assertIsDisplayed()
        composeRule.onNodeWithText("Cancel").performClick()
        assertEquals(0, resetCount)

        composeRule.onNodeWithText("Reset").performClick()
        composeRule.onNodeWithText("Confirm").performClick()
        assertEquals(1, resetCount)
    }
}
