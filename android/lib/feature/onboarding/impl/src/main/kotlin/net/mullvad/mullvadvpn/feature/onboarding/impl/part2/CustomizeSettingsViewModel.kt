package net.mullvad.mullvadvpn.feature.onboarding.impl.part2

import androidx.annotation.StringRes
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import arrow.core.raise.either
import co.touchlab.kermit.Logger
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import net.mullvad.mullvadvpn.feature.onboarding.api.OnboardingInfoType
import net.mullvad.mullvadvpn.lib.common.util.toggle
import net.mullvad.mullvadvpn.lib.model.DefaultDnsOptions
import net.mullvad.mullvadvpn.lib.model.MultihopMode
import net.mullvad.mullvadvpn.lib.repository.SettingsRepository
import net.mullvad.mullvadvpn.lib.repository.WireguardConstraintsRepository
import net.mullvad.mullvadvpn.lib.ui.resource.R

data class CustomizeSettingsUiState(
    val privacyPolicy: PrivacyPolicy = PrivacyPolicy.BetterPrivacyLowerPerf,
    val multihopMode: MultihopMode = MultihopMode.WHEN_NEEDED,
    val contentBlockers: Set<ContentBlocker> = emptySet(),
    val diataEnabled: Boolean = false,
)

sealed interface CustomizeSettingsSideEffect {
    data object CloseScreen : CustomizeSettingsSideEffect

    sealed interface ShowToast : CustomizeSettingsSideEffect {
        data object FailedToApplySettings : ShowToast
    }
}

class CustomizeSettingsViewModel(
    private val settingsRepository: SettingsRepository,
    private val wireguardConstraintsRepository: WireguardConstraintsRepository,
) : ViewModel() {

    private val _uiSideEffect = Channel<CustomizeSettingsSideEffect>()
    val uiSideEffect = _uiSideEffect.receiveAsFlow()

    val _uiState = MutableStateFlow(CustomizeSettingsUiState())
    val uiState = _uiState.asStateFlow()

    fun onPrivacyPolicySelected(policy: PrivacyPolicy) {
        _uiState.update { it.copy(privacyPolicy = policy) }
    }

    fun onSelectMultihopMode(mode: MultihopMode) {
        _uiState.update { it.copy(multihopMode = mode) }
    }

    fun onDaitaEnabledChange(enabled: Boolean) {
        _uiState.update { it.copy(diataEnabled = enabled) }
    }

    fun onUpdateContentBlocker(blocker: ContentBlocker) {
        _uiState.update {
            val updated = it.contentBlockers.toggle(blocker)
            it.copy(contentBlockers = updated)
        }
    }

    fun onEditSettingResult(result: OnboardingEditSettingNavResult) {
        _uiState.update {
            it.copy(
                contentBlockers = result.contentBlockers,
                diataEnabled = result.daitaEnabled,
                multihopMode = result.multihopMode,
            )
        }
    }

    fun onApplySettings() = viewModelScope.launch {
        val state = uiState.value

        either {
            wireguardConstraintsRepository.setMultihop(state.multihopMode).bind()
            settingsRepository.setDaitaEnabled(state.diataEnabled).bind()
            settingsRepository
                .updateContentBlockers {
                    state.contentBlockers.toDnsOptions()
                }
                .bind()
        }
            .onLeft { err ->
                Logger.e("Failed to apply onboarding settings: $err")
                _uiSideEffect.send(CustomizeSettingsSideEffect.ShowToast.FailedToApplySettings)
            }
            .onRight {
                _uiSideEffect.send(CustomizeSettingsSideEffect.CloseScreen)
            }
    }
}

enum class PrivacyPolicy {
    GoodPrivacyGoodPerf,
    BetterPrivacyLowerPerf,
}

enum class ContentBlocker(@StringRes val titleRes: Int, val infoType: OnboardingInfoType) {
    Ads(R.string.block_ads_title, OnboardingInfoType.Ads),
    Trackers(R.string.block_trackers_title, OnboardingInfoType.Trackers),
    Malware(R.string.block_malware_title, OnboardingInfoType.Malware),
    Gambling(R.string.block_gambling_title, OnboardingInfoType.Gambling),
    AdultContent(R.string.block_adult_content_title, OnboardingInfoType.AdultContent),
    SocialMedia(R.string.block_social_media_title, OnboardingInfoType.SocialMedia),
}

private fun Set<ContentBlocker>.toDnsOptions(): DefaultDnsOptions =
    DefaultDnsOptions(
        blockAds = contains(ContentBlocker.Ads),
        blockTrackers = contains(ContentBlocker.Trackers),
        blockMalware = contains(ContentBlocker.Malware),
        blockAdultContent = contains(ContentBlocker.AdultContent),
        blockGambling = contains(ContentBlocker.Gambling),
        blockSocialMedia = contains(ContentBlocker.SocialMedia),
    )
