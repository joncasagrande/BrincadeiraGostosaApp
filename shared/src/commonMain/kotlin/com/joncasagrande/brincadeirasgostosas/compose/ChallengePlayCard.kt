package com.joncasagrande.brincadeirasgostosas.compose

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import brincadeirasgostosas.shared.generated.resources.Res
import brincadeirasgostosas.shared.generated.resources.finish
import brincadeirasgostosas.shared.generated.resources.next_challenge
import com.joncasagrande.brincadeirasgostosas.compose.utils.DEFAULT_PADDING
import com.joncasagrande.brincadeirasgostosas.model.Categories
import com.joncasagrande.brincadeirasgostosas.model.Challenge
import com.joncasagrande.brincadeirasgostosas.model.Gender
import com.joncasagrande.brincadeirasgostosas.model.Orientation
import com.joncasagrande.brincadeirasgostosas.model.Player
import com.joncasagrande.brincadeirasgostosas.navigation.GameRound
import org.jetbrains.compose.resources.stringResource

@Composable
fun ChallengePlayCard(
    round: GameRound,
    isLastCategory: Boolean = false,
    nextCategory: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(round.challenge.getChallengeColor())
                .padding(DEFAULT_PADDING),
        ) {
            Text(
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Center,
                text = round.actor.name,
                fontWeight = FontWeight.Bold,
                style = MaterialTheme.typography.headlineMedium
            )
            Text(
                text = round.challenge.text.replace(
                    "{player}",
                    round.target.name,
                    ignoreCase = true
                ),
                fontWeight = FontWeight.Bold,
                style = MaterialTheme.typography.bodyLarge,
                modifier = Modifier.padding(vertical = DEFAULT_PADDING)
                        .fillMaxWidth(),
                textAlign = TextAlign.Center,
            )
            Box(
                modifier = Modifier.fillMaxWidth(),
                contentAlignment = Alignment.Center
            ){
                OutlinedButton(
                    onClick = { nextCategory() },
                    colors = ButtonDefaults.outlinedButtonColors(
                        containerColor = Color.Black,
                        contentColor = MaterialTheme.colorScheme.primary
                    )
                ) {
                    Text(stringResource(Res.string.next_challenge))
                }
            }
        }

    }
}


@Preview
@Composable
fun ChallengePlayCardPreview() {
    val challenge = Challenge(
        text = "Sample Challenge",
        id = "9812hs",
        allowSelf = true,
        category = Categories.MASTURBATION,
        actorGender = "Male",
        targetGender = "Female",
        weight = 1,
    )
    val round = GameRound(
        challenge = challenge,
        actor = Player(name = "John", gender = Gender.MALE, orientation = Orientation.HETEROSEXUAL),
        target = Player(name = "Jane", gender = Gender.FEMALE, orientation = Orientation.HETEROSEXUAL)
    )
    ChallengePlayCard(round = round, nextCategory = {})
}