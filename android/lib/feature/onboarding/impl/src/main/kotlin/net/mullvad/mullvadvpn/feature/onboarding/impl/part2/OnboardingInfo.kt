package net.mullvad.mullvadvpn.feature.onboarding.impl.part2

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import net.mullvad.mullvadvpn.core.EmptyNavigator
import net.mullvad.mullvadvpn.core.Navigator
import net.mullvad.mullvadvpn.feature.onboarding.api.OnboardingInfoType
import net.mullvad.mullvadvpn.lib.ui.component.dialog.InfoDialog
import net.mullvad.mullvadvpn.lib.ui.theme.AppTheme

@Preview
@Composable
private fun PreviewOnboardingInfo() {
    AppTheme {
        OnboardingInfo(
            navigator = EmptyNavigator,
            infoType = OnboardingInfoType.GoodPrivacyGoodPerf,
        )
    }
}

@Composable
fun OnboardingInfo(navigator: Navigator, infoType: OnboardingInfoType) {
    InfoDialog(
        message = "test",
        onDismiss = navigator::goBack,
    )
}
