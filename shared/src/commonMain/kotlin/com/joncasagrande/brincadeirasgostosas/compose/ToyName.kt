package com.joncasagrande.brincadeirasgostosas.compose

import androidx.compose.runtime.Composable
import brincadeirasgostosas.shared.generated.resources.Res
import brincadeirasgostosas.shared.generated.resources.toy_anal_beads
import brincadeirasgostosas.shared.generated.resources.toy_ball_gag
import brincadeirasgostosas.shared.generated.resources.toy_blindfold
import brincadeirasgostosas.shared.generated.resources.toy_butt_plug
import brincadeirasgostosas.shared.generated.resources.toy_dildo
import brincadeirasgostosas.shared.generated.resources.toy_flogger
import brincadeirasgostosas.shared.generated.resources.toy_onahole
import brincadeirasgostosas.shared.generated.resources.toy_rope
import brincadeirasgostosas.shared.generated.resources.toy_vibrator
import brincadeirasgostosas.shared.generated.resources.toy_wrist_cuffs
import com.joncasagrande.brincadeirasgostosas.model.Toy
import com.joncasagrande.brincadeirasgostosas.model.ToyNameKeys
import org.jetbrains.compose.resources.stringResource

@Composable
fun toyName(toy: Toy): String =
    when (toy.nameKey) {
        ToyNameKeys.VIBRATOR -> stringResource(Res.string.toy_vibrator)
        ToyNameKeys.ONAHOLE -> stringResource(Res.string.toy_onahole)
        ToyNameKeys.BUTT_PLUG -> stringResource(Res.string.toy_butt_plug)
        ToyNameKeys.BLINDFOLD -> stringResource(Res.string.toy_blindfold)
        ToyNameKeys.WRIST_CUFFS -> stringResource(Res.string.toy_wrist_cuffs)
        ToyNameKeys.FLOGGER -> stringResource(Res.string.toy_flogger)
        ToyNameKeys.ANAL_BEADS -> stringResource(Res.string.toy_anal_beads)
        ToyNameKeys.BALL_GAG -> stringResource(Res.string.toy_ball_gag)
        ToyNameKeys.DILDO -> stringResource(Res.string.toy_dildo)
        ToyNameKeys.ROPE -> stringResource(Res.string.toy_rope)
        else -> toy.name
    }