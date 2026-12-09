package net.mullvad.mullvadvpn.feature.onboarding.impl.part2.navigation

import androidx.navigation3.runtime.EntryProviderScope
import androidx.navigation3.scene.DialogSceneStrategy
import net.mullvad.mullvadvpn.core.NavKey2
import net.mullvad.mullvadvpn.core.Navigator
import net.mullvad.mullvadvpn.core.animation.slideInHorizontalTransition
import net.mullvad.mullvadvpn.core.scene.SingleOverlaySceneStrategy
import net.mullvad.mullvadvpn.feature.onboarding.api.OnboardingInfoNavKey
import net.mullvad.mullvadvpn.feature.onboarding.api.OnboardingInitiatePart2NavKey
import net.mullvad.mullvadvpn.feature.onboarding.api.OnboardingPart2NavKey
import net.mullvad.mullvadvpn.feature.onboarding.impl.part2.CustomizeSettings
import net.mullvad.mullvadvpn.feature.onboarding.impl.part2.OnboardingInfo
import net.mullvad.mullvadvpn.feature.onboarding.impl.part2.OnboardingPart2BottomSheet

fun EntryProviderScope<NavKey2>.onboardingPart2Entry(navigator: Navigator) {
    entry<OnboardingPart2NavKey>(
        metadata = slideInHorizontalTransition(),
    ) {
        CustomizeSettings(navigator = navigator)
    }

    entry<OnboardingInitiatePart2NavKey>(metadata = SingleOverlaySceneStrategy.overlay()) {
        OnboardingPart2BottomSheet(navigator = navigator)
    }

    entry<OnboardingInfoNavKey>(metadata = DialogSceneStrategy.dialog()) { navKey ->
        OnboardingInfo(navigator = navigator, infoType = navKey.infoType)
    }
}
