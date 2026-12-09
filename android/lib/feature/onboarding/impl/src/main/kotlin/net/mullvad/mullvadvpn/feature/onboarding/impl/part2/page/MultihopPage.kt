package net.mullvad.mullvadvpn.feature.onboarding.impl.part2.page

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import net.mullvad.mullvadvpn.feature.onboarding.api.OnboardingInfoType
import net.mullvad.mullvadvpn.feature.onboarding.impl.part1.OnboardingBodyText
import net.mullvad.mullvadvpn.feature.onboarding.impl.part1.OnboardingIllustration
import net.mullvad.mullvadvpn.feature.onboarding.impl.part1.OnboardingTitleText
import net.mullvad.mullvadvpn.feature.onboarding.impl.part2.ExpandableSettingsCard
import net.mullvad.mullvadvpn.feature.onboarding.impl.part2.OneRowSettingsCard
import net.mullvad.mullvadvpn.lib.model.MultihopMode
import net.mullvad.mullvadvpn.lib.ui.component.text.FirstBaselineAlignedIconAndText
import net.mullvad.mullvadvpn.lib.ui.resource.R
import net.mullvad.mullvadvpn.lib.ui.theme.AppTheme
import net.mullvad.mullvadvpn.lib.ui.theme.Dimens

@Preview
@Composable
private fun PreviewMultihopPageWhenNeeded() {
    AppTheme {
        Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
            MultihopPage(
                onInfoClick = {},
                onSelectMultihopMode = {},
            )
        }
    }
}

@Composable
fun MultihopPage(
    modifier: Modifier = Modifier,
    onSelectMultihopMode: (MultihopMode) -> Unit,
    onInfoClick: (OnboardingInfoType) -> Unit,
) {
    var mode by rememberSaveable { mutableStateOf(MultihopMode.WHEN_NEEDED) }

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
            text = stringResource(R.string.multihop),
            modifier = Modifier.fillMaxWidth(),
        )
        OnboardingIllustration(drawableRes = R.drawable.multihop_slide_1_main)
        OnboardingBodyText(
            text = "Routes your traffic through two servers to make it harder to track.",
            modifier = Modifier.fillMaxWidth(),
        )
        FirstBaselineAlignedIconAndText(
            modifier = Modifier.fillMaxWidth(),
            text = "Multihopping reduces connection speed",
            icon = Icons.Outlined.Info,
            iconSize = Dimens.smallishIconSize,
            iconToTextPadding = Dimens.smallSpacer,
            shiftIconDown = true,
        )
        Column(
            modifier = Modifier.selectableGroup(),
            verticalArrangement = Arrangement.spacedBy(Dimens.mediumPadding),
        ) {
            OneRowSettingsCard(
                title = stringResource(R.string.always),
                badge = "Better privacy",
                selected = mode == MultihopMode.ALWAYS,
                onClick = {
                    mode = MultihopMode.ALWAYS
                    onSelectMultihopMode(mode)
                },
            )
            ExpandableSettingsCard(
                title = stringResource(R.string.when_needed),
                badge = "Better performance",
                selected = mode == MultihopMode.WHEN_NEEDED,
                onInfoClick = { onInfoClick(OnboardingInfoType.WhenNeededMultihop) },
                onClick = {
                    mode = MultihopMode.WHEN_NEEDED
                    onSelectMultihopMode(mode)
                },
            )
        }
    }
}
