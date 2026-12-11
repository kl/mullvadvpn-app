package net.mullvad.mullvadvpn.feature.onboarding.impl.part2.page

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import net.mullvad.mullvadvpn.feature.onboarding.api.OnboardingInfoType
import net.mullvad.mullvadvpn.feature.onboarding.impl.part1.OnboardingTitleText
import net.mullvad.mullvadvpn.feature.onboarding.impl.part2.ExpandableSettingsCard
import net.mullvad.mullvadvpn.feature.onboarding.impl.part2.PrivacyPolicy
import net.mullvad.mullvadvpn.lib.ui.theme.AppTheme
import net.mullvad.mullvadvpn.lib.ui.theme.Dimens

@Preview
@Composable
private fun PreviewPreferredSettingsPage() {
    AppTheme {
        Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
            PreferredSettingsPage(
                privacyPolicy = PrivacyPolicy.BetterPrivacyLowerPerf,
                onPrivacyPolicySelected = {},
                onInfoClick = {}
            )
        }
    }
}

@Composable
fun PreferredSettingsPage(
    privacyPolicy: PrivacyPolicy,
    onPrivacyPolicySelected: (PrivacyPolicy) -> Unit,
    onInfoClick: (OnboardingInfoType) -> Unit,
) {
    Column(
        modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(Dimens.mediumPadding),
    ) {
        OnboardingTitleText(
            modifier = Modifier.fillMaxWidth(),
            text = "What settings do you prefer?",
        )
        ExpandableSettingsCard(
            title = "Good privacy,\ngood performance",
            description = "A balance between privacy and performance.",
            badge = "Recommended",
            selected = privacyPolicy == PrivacyPolicy.GoodPrivacyGoodPerf,
            onInfoClick = { onInfoClick(OnboardingInfoType.GoodPrivacyGoodPerf) },
            onClick = {
                onPrivacyPolicySelected(PrivacyPolicy.GoodPrivacyGoodPerf)
            },
        )
        ExpandableSettingsCard(
            title = "Better privacy,\nlower performance",
            description =
                "Additional privacy measures that negatively impacts power usage, " +
                    "data usage and connection speed.",
            selected = privacyPolicy == PrivacyPolicy.BetterPrivacyLowerPerf,
            onInfoClick = { onInfoClick(OnboardingInfoType.BetterPrivacyLowerPerf) },
            onClick = {
                onPrivacyPolicySelected(PrivacyPolicy.BetterPrivacyLowerPerf)
            },
        )
    }
}
