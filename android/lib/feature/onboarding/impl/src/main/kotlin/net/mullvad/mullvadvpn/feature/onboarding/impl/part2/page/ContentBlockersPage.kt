@file:Suppress("MatchingDeclarationName")

package net.mullvad.mullvadvpn.feature.onboarding.impl.part2.page

import androidx.annotation.StringRes
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import net.mullvad.mullvadvpn.feature.onboarding.impl.part1.OnboardingBodyText
import net.mullvad.mullvadvpn.feature.onboarding.impl.part1.OnboardingIllustration
import net.mullvad.mullvadvpn.feature.onboarding.impl.part1.OnboardingTitleText
import net.mullvad.mullvadvpn.feature.onboarding.impl.part2.OneRowSettingsCard
import net.mullvad.mullvadvpn.lib.ui.component.text.FirstBaselineAlignedIconAndText
import net.mullvad.mullvadvpn.lib.ui.resource.R
import net.mullvad.mullvadvpn.lib.ui.theme.AppTheme
import net.mullvad.mullvadvpn.lib.ui.theme.Dimens

@Preview(name = "Content blockers", heightDp = 1000)
@Composable
private fun PreviewContentBlockersPage() {
    AppTheme {
        Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
            var selectedBlockers by remember { mutableStateOf(ContentBlocker.entries.toSet()) }
            ContentBlockersPage(
                selectedBlockers = selectedBlockers,
                onBlockerClick = { blocker ->
                    selectedBlockers =
                        if (blocker in selectedBlockers) {
                            selectedBlockers - blocker
                        } else {
                            selectedBlockers + blocker
                        }
                },
            )
        }
    }
}

enum class ContentBlocker(@StringRes val titleRes: Int) {
    Ads(R.string.block_ads_title),
    Trackers(R.string.block_trackers_title),
    Malware(R.string.block_malware_title),
    Gambling(R.string.block_gambling_title),
    AdultContent(R.string.block_adult_content_title),
    SocialMedia(R.string.block_social_media_title),
}

@Composable
fun ContentBlockersPage(
    modifier: Modifier = Modifier,
    selectedBlockers: Set<ContentBlocker> = ContentBlocker.entries.toSet(),
    onBlockerClick: (ContentBlocker) -> Unit = {},
    onBlockerInfoClick: (ContentBlocker) -> Unit = {},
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
            text = "Content blockers",
            modifier = Modifier.fillMaxWidth(),
        )
        OnboardingIllustration(drawableRes = R.drawable.dns_content_blockers_illustration)
        OnboardingBodyText(
            text =
                "Blocks different categories of content from being reachable or shown on your " +
                    "device using DNS.",
            modifier = Modifier.fillMaxWidth(),
        )
        FirstBaselineAlignedIconAndText(
            modifier = Modifier.fillMaxWidth(),
            text = "Can cause issues on certain websites, services and apps.",
            icon = Icons.Outlined.Info,
            iconSize = Dimens.smallishIconSize,
            iconToTextPadding = Dimens.smallSpacer,
        )
        Column(verticalArrangement = Arrangement.spacedBy(Dimens.mediumPadding)) {
            ContentBlocker.entries.forEach { blocker ->
                OneRowSettingsCard(
                    title = stringResource(blocker.titleRes),
                    selected = blocker in selectedBlockers,
                    isCheckbox = true,
                    onInfoClick = { onBlockerInfoClick(blocker) },
                    onClick = { onBlockerClick(blocker) },
                )
            }
        }
    }
}
