package net.mullvad.mullvadvpn.feature.onboarding.impl.part2.page

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import net.mullvad.mullvadvpn.feature.onboarding.api.OnboardingInfoType
import net.mullvad.mullvadvpn.feature.onboarding.impl.part2.ExpandableSettingsCard
import net.mullvad.mullvadvpn.feature.onboarding.impl.part2.PrivacyPolicy
import net.mullvad.mullvadvpn.lib.ui.theme.Dimens

@Composable
fun PreferredSettingsPage(
    privacyPolicy: PrivacyPolicy,
    onPrivacyPolicySelected: (PrivacyPolicy) -> Unit,
    onInfoClick: (OnboardingInfoType) -> Unit,
) {
    Column(
        modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Column(
            modifier = Modifier.background(MaterialTheme.colorScheme.background).selectableGroup(),
            verticalArrangement = Arrangement.spacedBy(Dimens.mediumPadding),
        ) {
            Text(
                modifier = Modifier.fillMaxWidth(),
                text = "What settings do you prefer?",
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onSurface,
                textAlign = TextAlign.Center,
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
    //    OnboardingBodyText(
    //        text = stringResource(id = R.string.onboarding_notifications_description),
    //    )
    //    OnboardingBodyText(
    //        text = stringResource(id = R.string.onboarding_notifications_no_ads),
    //    )
}
