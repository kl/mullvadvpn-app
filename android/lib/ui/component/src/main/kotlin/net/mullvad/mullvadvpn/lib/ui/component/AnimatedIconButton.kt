package net.mullvad.mullvadvpn.lib.ui.component

import androidx.compose.animation.AnimatedContent
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import kotlin.time.Duration
import kotlin.time.Duration.Companion.milliseconds
import kotlinx.coroutines.delay

@Suppress("LongParameterList")
@Composable
fun AnimatedIconButton(
    modifier: Modifier = Modifier,
    defaultIcon: ImageVector,
    secondaryIcon: ImageVector,
    pressEffectDuration: Duration = AnimatedIconButtonDefaults.pressEffectDuration,
    defaultIconTint: Color,
    secondaryIconTint: Color,
    contentDescription: String,
    isToggleButton: Boolean = false,
    onClick: () -> Unit,
) {
    var state by remember { mutableStateOf(AnimatedIconButtonState.IDLE) }
    if (state == AnimatedIconButtonState.PRESSED) {
        LaunchedEffect(Unit) {
            delay(pressEffectDuration)
            state = AnimatedIconButtonState.IDLE
        }
    }

    IconButton(
        modifier = modifier,
        onClick = {
            when (state) {
                AnimatedIconButtonState.IDLE -> {
                    state = if (isToggleButton) AnimatedIconButtonState.TOGGLED else AnimatedIconButtonState.PRESSED
                    onClick()
                }
                AnimatedIconButtonState.TOGGLED -> {
                    state = AnimatedIconButtonState.IDLE
                    onClick()
                }
                AnimatedIconButtonState.PRESSED -> {}
            }
        },
    ) {
        AnimatedContent(targetState = state, label = contentDescription) { targetState ->
            val imageVector: ImageVector
            val tint: Color
            when (targetState) {
                AnimatedIconButtonState.IDLE -> {
                    imageVector = defaultIcon
                    tint = defaultIconTint
                }
                AnimatedIconButtonState.TOGGLED -> {
                    imageVector = secondaryIcon
                    tint = secondaryIconTint
                }
                AnimatedIconButtonState.PRESSED -> {
                    imageVector = secondaryIcon
                    tint = secondaryIconTint
                }
            }

            Icon(imageVector = imageVector, contentDescription = contentDescription, tint = tint)
        }
    }
}

@Suppress("LongParameterList")
@Composable
fun AnimatedIcon(
    modifier: Modifier = Modifier,
    defaultIcon: ImageVector,
    secondaryIcon: ImageVector,
    defaultIconTint: Color,
    secondaryIconTint: Color,
    contentDescription: String,
    state: AnimatedIconState,
) {

    Box(
        modifier = modifier.size(40.dp),
        contentAlignment = Alignment.Center,
    ) {
        AnimatedContent(targetState = state, label = contentDescription) { targetState ->
            val imageVector: ImageVector
            val tint: Color
            when (targetState) {
                AnimatedIconState.DEFAULT -> {
                    imageVector = defaultIcon
                    tint = defaultIconTint
                }
                AnimatedIconState.SECONDARY -> {
                    imageVector = secondaryIcon
                    tint = secondaryIconTint
                }
            }

            Icon(imageVector = imageVector, contentDescription = contentDescription, tint = tint)
        }
    }
}

enum class AnimatedIconButtonState {
    IDLE,
    TOGGLED,
    PRESSED,
}

enum class AnimatedIconState {
    DEFAULT,
    SECONDARY,
}

object AnimatedIconButtonDefaults {
    val pressEffectDuration: Duration = 1000.milliseconds
}
