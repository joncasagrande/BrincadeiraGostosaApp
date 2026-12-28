package com.joncasagrande.brincadeirasgostosas.compose

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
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
import androidx.compose.ui.unit.dp
import brincadeirasgostosas.shared.generated.resources.Res
import brincadeirasgostosas.shared.generated.resources.ic_toy_default
import brincadeirasgostosas.shared.generated.resources.ic_toy_anal_beads
import brincadeirasgostosas.shared.generated.resources.ic_toy_ball_gag
import brincadeirasgostosas.shared.generated.resources.ic_toy_blindfold
import brincadeirasgostosas.shared.generated.resources.ic_toy_butt_plug
import brincadeirasgostosas.shared.generated.resources.ic_toy_dildo
import brincadeirasgostosas.shared.generated.resources.ic_toy_flogger
import brincadeirasgostosas.shared.generated.resources.ic_toy_onahole
import brincadeirasgostosas.shared.generated.resources.ic_toy_rope
import brincadeirasgostosas.shared.generated.resources.ic_toy_vibrator
import brincadeirasgostosas.shared.generated.resources.ic_toy_wrist_cuffs
import com.joncasagrande.brincadeirasgostosas.compose.utils.DEFAULT_PADDING
import com.joncasagrande.brincadeirasgostosas.compose.utils.SMALL_SPACE
import com.joncasagrande.brincadeirasgostosas.model.Toy
import com.joncasagrande.brincadeirasgostosas.model.ToyImage
import org.jetbrains.compose.resources.painterResource

@Composable
fun ToyCard(
    toy: Toy,
    onClick: () -> Unit,
    onCheckedChange: (checked: Boolean) -> Unit = {}
) {
    val localizedName = toyName(toy)
    val toyImage = when (toy.imageKey) {
        ToyImage.VIBRATOR -> Res.drawable.ic_toy_vibrator
        ToyImage.ONAHOLE -> Res.drawable.ic_toy_onahole
        ToyImage.BUTT_PLUG -> Res.drawable.ic_toy_butt_plug
        ToyImage.BLINDFOLD -> Res.drawable.ic_toy_blindfold
        ToyImage.WRIST_CUFFS -> Res.drawable.ic_toy_wrist_cuffs
        ToyImage.FLOGGER -> Res.drawable.ic_toy_flogger
        ToyImage.ANAL_BEADS -> Res.drawable.ic_toy_anal_beads
        ToyImage.BALL_GAG -> Res.drawable.ic_toy_ball_gag
        ToyImage.DILDO -> Res.drawable.ic_toy_dildo
        ToyImage.ROPE -> Res.drawable.ic_toy_rope
        ToyImage.LEGACY_HANDCUFFS -> Res.drawable.ic_toy_wrist_cuffs
        ToyImage.LEGACY_DILDOS -> Res.drawable.ic_toy_dildo
        else -> Res.drawable.ic_toy_default
    }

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
                painter = painterResource(toyImage),
                contentDescription = localizedName,
                modifier = Modifier.size(64.dp),
                colorFilter = ColorFilter.tint(MaterialTheme.colorScheme.primary)
            )
            Text(
                text = localizedName,
                style = MaterialTheme.typography.titleMedium
            )
            Switch(
                checked = toy.isActive.value,
                onCheckedChange = onCheckedChange
            )
        }
    }
}