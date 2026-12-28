package com.joncasagrande.brincadeirasgostosas.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.nestedscroll.nestedScroll
import brincadeirasgostosas.shared.generated.resources.Res
import brincadeirasgostosas.shared.generated.resources.actor_gender
import brincadeirasgostosas.shared.generated.resources.add
import brincadeirasgostosas.shared.generated.resources.add_challenge
import brincadeirasgostosas.shared.generated.resources.all_categories
import brincadeirasgostosas.shared.generated.resources.back
import brincadeirasgostosas.shared.generated.resources.cancel
import brincadeirasgostosas.shared.generated.resources.category
import brincadeirasgostosas.shared.generated.resources.challenge_text
import brincadeirasgostosas.shared.generated.resources.challenges
import brincadeirasgostosas.shared.generated.resources.edit_challenge
import brincadeirasgostosas.shared.generated.resources.filter_by_category
import brincadeirasgostosas.shared.generated.resources.gender_any
import brincadeirasgostosas.shared.generated.resources.gender_female
import brincadeirasgostosas.shared.generated.resources.gender_male
import brincadeirasgostosas.shared.generated.resources.ic_add
import brincadeirasgostosas.shared.generated.resources.ic_chevron_left
import brincadeirasgostosas.shared.generated.resources.ic_filter
import brincadeirasgostosas.shared.generated.resources.no_toy_selected
import brincadeirasgostosas.shared.generated.resources.save
import brincadeirasgostosas.shared.generated.resources.target_gender
import brincadeirasgostosas.shared.generated.resources.toys
import com.arkivanov.decompose.extensions.compose.subscribeAsState
import com.joncasagrande.brincadeirasgostosas.compose.ChallengeCard
import com.joncasagrande.brincadeirasgostosas.compose.DropdownField
import com.joncasagrande.brincadeirasgostosas.compose.utils.DEFAULT_PADDING
import com.joncasagrande.brincadeirasgostosas.compose.utils.SMALL_SPACE
import com.joncasagrande.brincadeirasgostosas.model.Categories
import com.joncasagrande.brincadeirasgostosas.model.Challenge
import com.joncasagrande.brincadeirasgostosas.model.Toy
import com.joncasagrande.brincadeirasgostosas.compose.toyName
import com.joncasagrande.brincadeirasgostosas.navigation.ChallengesComponent
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource
import kotlin.random.Random

@Composable
fun ChallengeScreen(component: ChallengesComponent) {
    val challenges by component.challengeState.subscribeAsState()
    val toys by component.toyState.subscribeAsState()

    var showAddDialog by remember { mutableStateOf(false) }
    var challengeToEdit by remember { mutableStateOf<Challenge?>(null) }
    var showCategoryFilter by remember { mutableStateOf(false) }
    var selectedCategory by remember { mutableStateOf<Categories?>(null) }
    val scrollBehavior = TopAppBarDefaults.enterAlwaysScrollBehavior(rememberTopAppBarState())

    Scaffold(
        modifier =
            Modifier
                .nestedScroll(scrollBehavior.nestedScrollConnection),
        topBar = {
            MediumTopAppBar(
                title = { Text(stringResource(Res.string.challenges)) },
                scrollBehavior = scrollBehavior,
                actions = {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        IconButton(onClick = { showAddDialog = true }) {
                            Icon(
                                painter = painterResource(Res.drawable.ic_add),
                                contentDescription = stringResource(Res.string.add_challenge)
                            )
                        }
                        Box {
                            IconButton(onClick = { showCategoryFilter = true }) {
                                Icon(
                                    painter = painterResource(Res.drawable.ic_filter),
                                    contentDescription = stringResource(Res.string.filter_by_category)
                                )
                            }
                            DropdownMenu(
                                expanded = showCategoryFilter,
                                onDismissRequest = { showCategoryFilter = false }
                            ) {
                                DropdownMenuItem(
                                    text = { Text(stringResource(Res.string.all_categories)) },
                                    onClick = {
                                        selectedCategory = null
                                        showCategoryFilter = false
                                    }
                                )
                                Categories.entries.forEach { category ->
                                    DropdownMenuItem(
                                        text = { Text(category.description) },
                                        onClick = {
                                            selectedCategory = category
                                            showCategoryFilter = false
                                        }
                                    )
                                }
                            }
                        }
                    }
                },
                navigationIcon = {
                    IconButton(onClick = { component.onBackClick() }) {
                        Icon(
                            painter = painterResource(Res.drawable.ic_chevron_left),
                            contentDescription = stringResource(Res.string.back)
                        )
                    }
                }
            )
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            verticalArrangement = Arrangement.spacedBy(SMALL_SPACE)
        ) {
            val sortedChallenges = challenges
                .filter { selectedCategory == null || it.category == selectedCategory }
                .sortedBy { it.category.ordinal }

            items(sortedChallenges.size, key = { it }) { index ->
                Box(modifier = Modifier.padding(horizontal = DEFAULT_PADDING)) {
                    val challenge = sortedChallenges[index]
                    ChallengeCard(
                        challenge = challenge,
                        onClick = { challengeToEdit = challenge }
                    )
                }
            }
        }
    }

    if (showAddDialog) {
        ChallengeDialog(
            challenge = null,
            toys = toys,
            onDismiss = { showAddDialog = false },
            onSave = component::addChallenge
        )
    }
    challengeToEdit?.let { challenge ->
        ChallengeDialog(
            challenge = challenge,
            toys = toys,
            onDismiss = { challengeToEdit = null },
            onSave = component::updateChallenge
        )
    }
}

@Composable
private fun ChallengeDialog(
    challenge: Challenge?,
    toys: List<Toy>,
    onDismiss: () -> Unit,
    onSave: (Challenge) -> Unit
) {
    var text by remember(challenge?.id) { mutableStateOf(challenge?.text.orEmpty()) }
    var selectedCategory by remember(challenge?.id) {
        mutableStateOf(challenge?.category ?: Categories.entries.first())
    }
    var actorGender by remember(challenge?.id) { mutableStateOf(challenge?.actorGender ?: "any") }
    var targetGender by remember(challenge?.id) { mutableStateOf(challenge?.targetGender ?: "any") }
    var weight by remember(challenge?.id) { mutableStateOf(challenge?.weight ?: 1L) }
    var allowSelf by remember(challenge?.id) { mutableStateOf(challenge?.allowSelf ?: false) }
    var selectedToy by remember(challenge?.id) { mutableStateOf(challenge?.toy) }
    val categories = Categories.entries.map { it.description }
    val genderValues = listOf("any", "M", "F")
    val genderLabels = listOf(
        stringResource(Res.string.gender_any),
        stringResource(Res.string.gender_male),
        stringResource(Res.string.gender_female)
    )
    val toyOptions = toys.map { toyName(it) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(
                stringResource(
                    if (challenge == null) Res.string.add_challenge
                    else Res.string.edit_challenge
                )
            )
        },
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
                if (toys.isNotEmpty()) {
                    DropdownField(
                        label = stringResource(Res.string.toys),
                        value = selectedToy?.let { toyName(it) }
                            ?: stringResource(Res.string.no_toy_selected),
                        options = toyOptions,
                        onOptionSelected = { selected ->
                            val selectedIndex = toyOptions.indexOf(selected)
                            selectedToy = toys.getOrNull(selectedIndex)
                        }
                    )
                }
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    onSave(
                        Challenge(
                            id = challenge?.id ?: createChallengeId(),
                            allowSelf = allowSelf,
                            text = text.trim(),
                            category = selectedCategory,
                            actorGender = actorGender,
                            targetGender = targetGender,
                            weight = weight,
                            toy = selectedToy
                        )
                    )
                    onDismiss()
                },
                enabled = text.isNotBlank()
            ) {
                Text(
                    stringResource(
                        if (challenge == null) Res.string.add
                        else Res.string.save
                    )
                )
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
