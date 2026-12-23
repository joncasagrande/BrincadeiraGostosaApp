package com.joncasagrande.brincadeirasgostosas.compose

import androidx.compose.foundation.clickable
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import brincadeirasgostosas.shared.generated.resources.Res
import brincadeirasgostosas.shared.generated.resources.ic_player_female
import brincadeirasgostosas.shared.generated.resources.ic_player_male
import com.joncasagrande.brincadeirasgostosas.compose.utils.DEFAULT_PADDING
import com.joncasagrande.brincadeirasgostosas.compose.utils.SMALL_SPACE
import com.joncasagrande.brincadeirasgostosas.model.Gender
import com.joncasagrande.brincadeirasgostosas.model.Player
import org.jetbrains.compose.resources.painterResource


@Composable
fun PlayerItem(
    player: Player,
    onClick: () -> Unit,
    onCheckedChange: (checked: Boolean) -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(DEFAULT_PADDING),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(SMALL_SPACE)
        ) {
            Image(
                painter = painterResource(
                    if (player.gender == Gender.MALE) {
                        Res.drawable.ic_player_male
                    } else {
                        Res.drawable.ic_player_female
                    }
                ),
                contentDescription = player.gender.description,
                modifier = Modifier.size(64.dp),
                colorFilter = ColorFilter.tint(MaterialTheme.colorScheme.primary)
            )
            Text(
                text = player.name,
                style = MaterialTheme.typography.titleMedium
            )
            Text(
                text = player.gender.description,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Switch(
                checked = player.isActive.value,
                onCheckedChange = onCheckedChange
            )
        }
    }
}

@Preview
@Composable
fun PlayerItemPreview() {
    PlayerItem(
        player = Player(
            name = "John Doe",
            orientation = com.joncasagrande.brincadeirasgostosas.model.Orientation.HETEROSEXUAL,
            gender = Gender.MALE
        ),
        onClick = {},
        onCheckedChange = {}
    )
}