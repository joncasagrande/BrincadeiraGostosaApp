package com.joncasagrande.brincadeirasgostosas

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import platform.AudioToolbox.AudioServicesPlayAlertSound
import platform.AudioToolbox.kSystemSoundID_UserPreferredAlert
import platform.UIKit.UIImpactFeedbackGenerator
import platform.UIKit.UIImpactFeedbackStyle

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
