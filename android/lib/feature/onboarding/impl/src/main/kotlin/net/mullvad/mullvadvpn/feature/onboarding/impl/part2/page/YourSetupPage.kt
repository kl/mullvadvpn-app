@file:Suppress("MatchingDeclarationName")

package net.mullvad.mullvadvpn.feature.onboarding.impl.part2.page

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import net.mullvad.mullvadvpn.feature.onboarding.impl.part1.OnboardingTitleText
import net.mullvad.mullvadvpn.feature.onboarding.impl.part2.SectionNavigationCard
import net.mullvad.mullvadvpn.lib.ui.resource.R
import net.mullvad.mullvadvpn.lib.ui.theme.AppTheme
import net.mullvad.mullvadvpn.lib.ui.theme.Dimens

/** The settings shown on the summary page. Used to navigate back to the corresponding page. */
enum class SetupSection {
    LocalNetworkSharing,
    ContentBlockers,
    Daita,
    Multihop,
}

@Composable
fun YourSetupPage(
    modifier: Modifier = Modifier,
    localNetworkSharing: String = "Disabled",
    contentBlockers: String = "Ads, Trackers, Malware, Gambling, Adult content, Social media",
    daita: String = "Enabled",
    multihop: String = "Always",
    onSectionClick: (SetupSection) -> Unit = {},
) {
    Column(
        modifier =
            modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(vertical = Dimens.screenTopMargin),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(Dimens.mediumPadding),
    ) {
        OnboardingTitleText(
            text = "Your setup",
            modifier = Modifier.fillMaxWidth(),
        )
        Column(verticalArrangement = Arrangement.spacedBy(Dimens.mediumPadding)) {
            SectionNavigationCard(
                title = stringResource(R.string.local_network_sharing),
                selection = localNetworkSharing,
                onClick = { onSectionClick(SetupSection.LocalNetworkSharing) },
            )
            SectionNavigationCard(
                title = "Content blockers",
                selection = contentBlockers,
                onClick = { onSectionClick(SetupSection.ContentBlockers) },
            )
            SectionNavigationCard(
                title = stringResource(R.string.daita),
                selection = daita,
                onClick = { onSectionClick(SetupSection.Daita) },
            )
            SectionNavigationCard(
                title = stringResource(R.string.multihop),
                selection = multihop,
                onClick = { onSectionClick(SetupSection.Multihop) },
            )
        }
    }
}

@Preview(name = "Your setup")
@Composable
private fun PreviewYourSetupPage() {
    AppTheme {
        Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
            YourSetupPage()
        }
    }
}
