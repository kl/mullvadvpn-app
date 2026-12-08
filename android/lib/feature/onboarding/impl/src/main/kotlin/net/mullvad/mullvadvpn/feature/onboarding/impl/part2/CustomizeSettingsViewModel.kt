package net.mullvad.mullvadvpn.feature.onboarding.impl.part2

import androidx.lifecycle.ViewModel

class CustomizeSettingsViewModel: ViewModel() {

    fun onPrivacyPolicySelected(policy: PrivacyPolicy) {

    }
}

enum class PrivacyPolicy {
    GoodPrivacyGoodPerf,
    BettePrivacyLowerPerf
}
