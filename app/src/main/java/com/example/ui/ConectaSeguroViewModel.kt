package com.example.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.audio.TtsManager
import com.example.data.EducationalContent
import com.example.data.ProgressRepository
import com.example.model.AccessibilitySettings
import com.example.model.AppTab
import com.example.model.FontScaleOption
import com.example.model.Medal
import com.example.model.UserProgress
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class ConectaUiState(
    val currentTab: AppTab = AppTab.HOME,
    val activeModuleId: String? = null,
    val activeChallengeId: String? = null,
    val showAccessibilitySheet: Boolean = false,
    val progress: UserProgress = UserProgress(),
    val accessibility: AccessibilitySettings = AccessibilitySettings(),
    val medals: List<Medal> = EducationalContent.buildMedals(UserProgress()),
    val statusBannerMessage: String? = null
)

class ConectaSeguroViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = ProgressRepository(application)
    val ttsManager = TtsManager(application)

    private val _currentTab = MutableStateFlow(AppTab.HOME)
    private val _activeModuleId = MutableStateFlow<String?>(null)
    private val _activeChallengeId = MutableStateFlow<String?>(null)
    private val _showAccessibilitySheet = MutableStateFlow(false)
    private val _statusBannerMessage = MutableStateFlow<String?>(null)

    private val navFlow = combine(
        _currentTab,
        _activeModuleId,
        _activeChallengeId,
        _showAccessibilitySheet,
        _statusBannerMessage
    ) { tab, modId, chalId, showSheet, banner ->
        NavSnapshot(tab, modId, chalId, showSheet, banner)
    }

    val uiState: StateFlow<ConectaUiState> = combine(
        navFlow,
        repository.userProgress,
        repository.accessibilitySettings
    ) { nav, progress, accessibility ->
        ConectaUiState(
            currentTab = nav.tab,
            activeModuleId = nav.moduleId,
            activeChallengeId = nav.challengeId,
            showAccessibilitySheet = nav.showSheet,
            progress = progress,
            accessibility = accessibility,
            medals = EducationalContent.buildMedals(progress),
            statusBannerMessage = nav.banner
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = ConectaUiState()
    )

    fun selectTab(tab: AppTab) {
        ttsManager.stop()
        _activeModuleId.value = null
        _activeChallengeId.value = null
        _currentTab.value = tab
    }

    fun openModule(moduleId: String) {
        ttsManager.stop()
        _currentTab.value = AppTab.LEARN
        _activeModuleId.value = moduleId
    }

    fun closeModule() {
        ttsManager.stop()
        _activeModuleId.value = null
    }

    fun openChallenge(challengeId: String) {
        ttsManager.stop()
        _currentTab.value = AppTab.CHALLENGES
        _activeChallengeId.value = challengeId
    }

    fun closeChallenge() {
        ttsManager.stop()
        _activeChallengeId.value = null
    }

    fun openAccessibilitySheet(open: Boolean) {
        _showAccessibilitySheet.value = open
    }

    fun markLessonRead(moduleId: String) {
        viewModelScope.launch {
            val pts = repository.markLessonRead(moduleId)
            if (pts > 0) {
                _statusBannerMessage.value = "Parabéns! Você ganhou +$pts pontos pela leitura da lição."
            }
        }
    }

    fun completeModule(moduleId: String) {
        viewModelScope.launch {
            val pts = repository.completeModule(moduleId)
            if (pts > 0) {
                _statusBannerMessage.value = "Módulo concluído! Você ganhou +$pts pontos."
            }
        }
    }

    fun completeChallenge(challengeId: String) {
        viewModelScope.launch {
            val pts = repository.completeChallenge(challengeId)
            if (pts > 0) {
                _statusBannerMessage.value = "Desafio concluído com segurança! Você ganhou +$pts pontos."
            }
        }
    }

    fun setFontScale(option: FontScaleOption) {
        viewModelScope.launch {
            repository.setFontScale(option)
        }
    }

    fun setHighContrast(enabled: Boolean) {
        viewModelScope.launch {
            repository.setHighContrast(enabled)
        }
    }

    fun setReduceAnimations(enabled: Boolean) {
        viewModelScope.launch {
            repository.setReduceAnimations(enabled)
        }
    }

    fun resetDemoProgress() {
        viewModelScope.launch {
            ttsManager.stop()
            repository.resetDemoProgress()
            _statusBannerMessage.value = "Progresso reiniciado para demonstração."
        }
    }

    fun showBannerMessage(message: String) {
        _statusBannerMessage.value = message
    }

    fun clearBannerMessage() {
        _statusBannerMessage.value = null
    }

    fun toggleSpeak(id: String, text: String) {
        ttsManager.toggleSpeak(id, text)
    }

    fun stopSpeaking() {
        ttsManager.stop()
    }

    override fun onCleared() {
        super.onCleared()
        ttsManager.shutdown()
    }

    private data class NavSnapshot(
        val tab: AppTab,
        val moduleId: String?,
        val challengeId: String?,
        val showSheet: Boolean,
        val banner: String?
    )
}
