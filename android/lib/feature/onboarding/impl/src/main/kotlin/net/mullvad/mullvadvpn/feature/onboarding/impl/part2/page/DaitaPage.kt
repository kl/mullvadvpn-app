package net.mullvad.mullvadvpn.feature.onboarding.impl.part2.page

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import net.mullvad.mullvadvpn.feature.onboarding.api.OnboardingInfoType
import net.mullvad.mullvadvpn.feature.onboarding.impl.part1.OnboardingBodyText
import net.mullvad.mullvadvpn.feature.onboarding.impl.part1.OnboardingIllustration
import net.mullvad.mullvadvpn.feature.onboarding.impl.part1.OnboardingTitleText
import net.mullvad.mullvadvpn.feature.onboarding.impl.part2.OneRowSettingsCard
import net.mullvad.mullvadvpn.lib.ui.component.text.FirstBaselineAlignedIconAndText
import net.mullvad.mullvadvpn.lib.ui.designsystem.PrimaryTextButton
import net.mullvad.mullvadvpn.lib.ui.resource.R
import net.mullvad.mullvadvpn.lib.ui.tag.MANAGE_DEVICES_BUTTON_TEST_TAG
import net.mullvad.mullvadvpn.lib.ui.theme.AppTheme
import net.mullvad.mullvadvpn.lib.ui.theme.Dimens

@Preview(name = "DAITA enabled")
@Composable
private fun PreviewDaitaPageEnabled() {
    AppTheme {
        Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
            DaitaPage(
                enabled = true,
                onEnabledChange = {},
                onInfoClick = {},
            )
        }
    }
}

@Preview(name = "DAITA disabled")
@Composable
private fun PreviewDaitaPageDisabled() {
    AppTheme {
        Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
            DaitaPage(
                enabled = false,
                onEnabledChange = {},
                onInfoClick = {},
            )
        }
    }
}

@Composable
fun DaitaPage(
    modifier: Modifier = Modifier,
    enabled: Boolean,
    onEnabledChange: (Boolean) -> Unit = {},
    onLearnMoreClick: () -> Unit = {},
    onInfoClick: (OnboardingInfoType) -> Unit,
) {
    Column(
        modifier =
            modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(Dimens.mediumPadding),
    ) {
        OnboardingTitleText(
            text = "Defense against AI-guided Traffic Analysis (DAITA)",
            modifier = Modifier.fillMaxWidth(),
        )
        OnboardingIllustration(drawableRes = R.drawable.daita_illustration_1)

        Column(verticalArrangement = Arrangement.spacedBy(Dimens.tinyPadding)) {
            OnboardingBodyText(
                text =
                    "Hides patterns in your encrypted VPN traffic to protect against " +
                        "sophisticated AI-guided traffic analysis.",
                modifier = Modifier.fillMaxWidth(),
            )
            PrimaryTextButton(
                modifier = Modifier.align(Alignment.Start),
                text = "Learn more about DAITA",
                textDecoration = TextDecoration.Underline,
                onClick = onLearnMoreClick,
            )
            FirstBaselineAlignedIconAndText(
                modifier = Modifier.fillMaxWidth(),
                text = "Significantly increases energy and data usage.\nCan slow connection.",
                icon = Icons.Outlined.Info,
                iconSize = Dimens.smallishIconSize,
                iconToTextPadding = Dimens.smallSpacer,
                shiftIconDown = true,
            )
        }

        Column(
            modifier = Modifier.selectableGroup(),
            verticalArrangement = Arrangement.spacedBy(Dimens.mediumPadding),
        ) {
            OneRowSettingsCard(
                title = "Enabled",
                badge = "Better privacy",
                selected = enabled,
                onClick = { onEnabledChange(true) },
            )
            OneRowSettingsCard(
                title = "Disabled",
                badge = "Better performance",
                selected = !enabled,
                onClick = { onEnabledChange(false) },
            )
        }
    }
}
