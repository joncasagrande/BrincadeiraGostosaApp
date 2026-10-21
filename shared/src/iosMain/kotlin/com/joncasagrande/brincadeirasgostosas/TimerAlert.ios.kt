package com.joncasagrande.brincadeirasgostosas

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import platform.AudioToolbox.AudioServicesPlayAlertSound
import platform.UIKit.UIImpactFeedbackGenerator
import platform.UIKit.UIImpactFeedbackStyle

private const val kSystemSoundID_UserPreferredAlert: UInt = 0x00001000u

@Composable
internal actual fun rememberTimerAlert(): () -> Unit = remember {
    {
        AudioServicesPlayAlertSound(kSystemSoundID_UserPreferredAlert)
        val feedbackGenerator =
            UIImpactFeedbackGenerator(UIImpactFeedbackStyle.UIImpactFeedbackStyleLight)
        feedbackGenerator.prepare()
        feedbackGenerator.impactOccurred()
    }
}
