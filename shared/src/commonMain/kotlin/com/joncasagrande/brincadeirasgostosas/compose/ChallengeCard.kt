package com.joncasagrande.brincadeirasgostosas.compose

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.joncasagrande.brincadeirasgostosas.compose.utils.DEFAULT_PADDING
import com.joncasagrande.brincadeirasgostosas.compose.utils.SMALL_SPACE
import com.joncasagrande.brincadeirasgostosas.model.Categories
import com.joncasagrande.brincadeirasgostosas.model.Challenge

@Composable
fun ChallengeCard(
    challenge: Challenge,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(challenge.getChallengeColor())
                .padding(DEFAULT_PADDING),
        ) {
            Text(
                text = challenge.text,
                style = MaterialTheme.typography.titleMedium
            )
            Spacer(modifier = Modifier.height(SMALL_SPACE))
            LazyRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(SMALL_SPACE)
            ) {
                items(challenge.getTagList()) { tag ->
                    Chip(text = tag)
                }
            }
        }
    }
}

@Preview
@Composable
fun ChallengeCardPreview() {
    val challenge = Challenge(
        text = "Sample Challenge",
        id = "9812hs",
        allowSelf = true,
        category = Categories.MASTURBATION,
        actorGender = "Male",
        targetGender = "Female",
        weight = 1,
    )
    ChallengeCard(challenge = challenge, onClick = {})
}