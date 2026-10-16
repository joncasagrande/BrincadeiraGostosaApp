package com.joncasagrande.brincadeirasgostosas.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MediumTopAppBar
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.rememberTopAppBarState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.Alignment
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.unit.dp
import brincadeirasgostosas.shared.generated.resources.Res
import brincadeirasgostosas.shared.generated.resources.add_challenge
import brincadeirasgostosas.shared.generated.resources.add
import brincadeirasgostosas.shared.generated.resources.actor_gender
import brincadeirasgostosas.shared.generated.resources.allow_self
import brincadeirasgostosas.shared.generated.resources.back
import brincadeirasgostosas.shared.generated.resources.cancel
import brincadeirasgostosas.shared.generated.resources.category
import brincadeirasgostosas.shared.generated.resources.challenges
import brincadeirasgostosas.shared.generated.resources.challenge_text
import brincadeirasgostosas.shared.generated.resources.gender_any
import brincadeirasgostosas.shared.generated.resources.gender_female
import brincadeirasgostosas.shared.generated.resources.gender_male
import brincadeirasgostosas.shared.generated.resources.ic_chevron_left
import brincadeirasgostosas.shared.generated.resources.target_gender
import brincadeirasgostosas.shared.generated.resources.weight
import com.arkivanov.decompose.extensions.compose.subscribeAsState
import com.joncasagrande.brincadeirasgostosas.compose.ChallengeCard
import com.joncasagrande.brincadeirasgostosas.compose.DropdownField
import com.joncasagrande.brincadeirasgostosas.compose.utils.DEFAULT_PADDING
import com.joncasagrande.brincadeirasgostosas.compose.utils.SMALL_SPACE
import com.joncasagrande.brincadeirasgostosas.model.Categories
import com.joncasagrande.brincadeirasgostosas.model.Challenge
import com.joncasagrande.brincadeirasgostosas.navigation.ChallengesComponent
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource
import kotlin.random.Random

@Composable
fun ChallengeScreen(component: ChallengesComponent) {
    val challenges by component.challengeState.subscribeAsState()

    var showAddDialog by remember { mutableStateOf(false) }
    val scrollBehavior = TopAppBarDefaults.enterAlwaysScrollBehavior(rememberTopAppBarState())

    Scaffold(
        // snackbarHost = snackBarHost,
        modifier =
            Modifier
                .nestedScroll(scrollBehavior.nestedScrollConnection),
        topBar = {
            MediumTopAppBar(
                title = { Text(stringResource(Res.string.challenges)) },
                scrollBehavior = scrollBehavior,
                navigationIcon = {
                    IconButton(onClick = { component.onBackClick() }) {
                        Icon(
                            painter = painterResource(Res.drawable.ic_chevron_left),
                            contentDescription = stringResource(Res.string.back)
                        )
                    }
                }
            )
        },
        bottomBar = {
            Button(
                modifier = Modifier
                    .fillMaxWidth()
                    .navigationBarsPadding()
                    .padding(
                        start = DEFAULT_PADDING,
                        end = DEFAULT_PADDING,
                        bottom = SMALL_SPACE
                    ),
                onClick = {
                    showAddDialog = true
                }
            ) {
                Text(stringResource(Res.string.add_challenge))
            }
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            verticalArrangement = Arrangement.spacedBy(SMALL_SPACE)
        ) {

            items(challenges.size) { index ->
                Box(modifier = Modifier.padding(horizontal = DEFAULT_PADDING)) {
                    ChallengeCard(
                        challenge = challenges[index],
                        onClick = { }
                    )
                }
            }
        }
    }

    if (showAddDialog) {
        AddChallengeDialog(
            onDismiss = { showAddDialog = false },
            onAdd = component::addChallenge
        )
    }
}

@Composable
private fun AddChallengeDialog(
    onDismiss: () -> Unit,
    onAdd: (Challenge) -> Unit
) {
    var text by remember { mutableStateOf("") }
    var selectedCategory by remember { mutableStateOf(Categories.entries.first()) }
    var actorGender by remember { mutableStateOf("any") }
    var targetGender by remember { mutableStateOf("any") }
    var weight by remember { mutableStateOf(1L) }
    var allowSelf by remember { mutableStateOf(false) }
    val categories = Categories.entries.map { it.description }
    val genderValues = listOf("any", "M", "F")
    val genderLabels = listOf(
        stringResource(Res.string.gender_any),
        stringResource(Res.string.gender_male),
        stringResource(Res.string.gender_female)
    )

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(stringResource(Res.string.add_challenge)) },
        text = {
            androidx.compose.foundation.layout.Column(
                verticalArrangement = Arrangement.spacedBy(SMALL_SPACE)
            ) {
                OutlinedTextField(
                    value = text,
                    onValueChange = { text = it },
                    label = { Text(stringResource(Res.string.challenge_text)) },
                    modifier = Modifier.fillMaxWidth()
                )
                DropdownField(
                    label = stringResource(Res.string.category),
                    value = selectedCategory.description,
                    options = categories,
                    onOptionSelected = { selected ->
                        selectedCategory = Categories.from(selected)
                    }
                )
                DropdownField(
                    label = stringResource(Res.string.actor_gender),
                    value = genderLabels[genderValues.indexOf(actorGender)],
                    options = genderLabels,
                    onOptionSelected = { selected ->
                        actorGender = genderValues[genderLabels.indexOf(selected)]
                    }
                )
                DropdownField(
                    label = stringResource(Res.string.target_gender),
                    value = genderLabels[genderValues.indexOf(targetGender)],
                    options = genderLabels,
                    onOptionSelected = { selected ->
                        targetGender = genderValues[genderLabels.indexOf(selected)]
                    }
                )
                DropdownField(
                    label = stringResource(Res.string.weight),
                    value = weight.toString(),
                    options = listOf("1", "2"),
                    onOptionSelected = { weight = it.toLong() }
                )
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Checkbox(
                        checked = allowSelf,
                        onCheckedChange = { allowSelf = it }
                    )
                    Text(stringResource(Res.string.allow_self))
                }
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    onAdd(
                        Challenge(
                            id = createChallengeId(),
                            allowSelf = allowSelf,
                            text = text.trim(),
                            category = selectedCategory,
                            actorGender = actorGender,
                            targetGender = targetGender,
                            weight = weight
                        )
                    )
                    onDismiss()
                },
                enabled = text.isNotBlank()
            ) {
                Text(stringResource(Res.string.add))
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text(stringResource(Res.string.cancel))
            }
        }
    )
}

private fun createChallengeId(): String {
    val alphabet = "abcdefghijklmnopqrstuvwxyz0123456789"
    return buildString {
        repeat(8) {
            append(alphabet[Random.nextInt(alphabet.length)])
        }
    }
}
