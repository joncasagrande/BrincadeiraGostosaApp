package com.joncasagrande.brincadeirasgostosas.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.joncasagrande.brincadeirasgostosas.compose.ChallengeCard
import com.joncasagrande.brincadeirasgostosas.compose.utils.DEFAULT_PADDING
import com.joncasagrande.brincadeirasgostosas.compose.utils.SMALL_SPACE
import com.joncasagrande.brincadeirasgostosas.events.HomeEvents
import com.joncasagrande.brincadeirasgostosas.model.Categories
import com.joncasagrande.brincadeirasgostosas.model.Challenge
import com.joncasagrande.brincadeirasgostosas.model.Player
import com.joncasagrande.brincadeirasgostosas.navigation.HomeComponent

@Composable
fun ChallengeScreen(challenges: MutableList<Challenge>, component: HomeComponent) {
    ChallengeView(
        challenges = challenges,
        onPlayClick = { component.onEvent(HomeEvents.onPlayClick) },
        onSettingsClick = { component.onEvent(HomeEvents.onSettingsClick) }
    )
}

@Composable
private fun ChallengeView(
    challenges: MutableList<Challenge> = mutableListOf(),
    onPlayClick: () -> Unit,
    onSettingsClick: () -> Unit
) {
    LazyColumn(

        modifier = Modifier
            .fillMaxSize()
            .padding(all = DEFAULT_PADDING),
        verticalArrangement = Arrangement.spacedBy(SMALL_SPACE),
        contentPadding = PaddingValues(SMALL_SPACE)
    ) {

        items(challenges.size) { index ->
            challenges.let { challenge ->
                ChallengeCard(
                    challenge = challenge[index],
                    onClick = { /* Handle challenge click */ }
                )
            }
        }
    }
}

@Preview
@Composable
fun ChallengeScreenPreview() {
    ChallengeView(
        challenges = mutableListOf(
            Challenge(
                text = "Sample Challenge 1",
                id = "1",
                allowSelf = false,
                category = Categories.MASTURBATION,
                actorGender = "Male",
                targetGender = "Female",
                weight = 1
            ),
            Challenge(
                text = "Sample Challenge 2",
                id = "2",
                allowSelf = false,
                category = Categories.SUBMISSION,
                actorGender = "Male",
                targetGender = "Female",
                weight = 1
            )
        ),
        onPlayClick = {},
        onSettingsClick = {}
    )
}