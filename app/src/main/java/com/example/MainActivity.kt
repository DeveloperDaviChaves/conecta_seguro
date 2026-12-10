package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Snackbar
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.model.AppTab
import com.example.ui.ConectaSeguroViewModel
import com.example.ui.components.AccessibilityModalSheet
import com.example.ui.components.ConectaBottomNav
import com.example.ui.components.ConectaTopBar
import com.example.ui.screens.AchievementsScreen
import com.example.ui.screens.ChallengesScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.LearnScreen
import com.example.ui.screens.TrustedHelpScreen
import com.example.ui.theme.ConectaSeguroTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ConectaSeguroApp()
        }
    }
}

@Composable
fun ConectaSeguroApp(
    viewModel: ConectaSeguroViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val isSpeaking by viewModel.ttsManager.isSpeaking.collectAsStateWithLifecycle()
    val activeUtteranceId by viewModel.ttsManager.activeUtteranceId.collectAsStateWithLifecycle()
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(uiState.statusBannerMessage) {
        val msg = uiState.statusBannerMessage
        if (msg != null) {
            snackbarHostState.showSnackbar(
                message = msg,
                duration = SnackbarDuration.Short
            )
            viewModel.clearBannerMessage()
        }
    }

    ConectaSeguroTheme(
        fontScale = uiState.accessibility.fontScale,
        highContrast = uiState.accessibility.highContrast,
        reduceAnimations = uiState.accessibility.reduceAnimations
    ) {
        val showSubScreenBack = (uiState.currentTab == AppTab.LEARN && uiState.activeModuleId != null) ||
            (uiState.currentTab == AppTab.CHALLENGES && uiState.activeChallengeId != null)

        val topBarTitle = when {
            uiState.currentTab == AppTab.LEARN && uiState.activeModuleId != null -> "Módulo Educativo"
            uiState.currentTab == AppTab.CHALLENGES && uiState.activeChallengeId != null -> "Desafio Prático"
            uiState.currentTab == AppTab.HOME -> "Conecta Seguro"
            uiState.currentTab == AppTab.LEARN -> "Aprender"
            uiState.currentTab == AppTab.CHALLENGES -> "Desafios"
            uiState.currentTab == AppTab.HELP -> "Ajuda de Confiança"
            else -> "Minhas Conquistas"
        }

        Scaffold(
            modifier = Modifier.fillMaxSize(),
            contentWindowInsets = WindowInsets(0, 0, 0, 0),
            topBar = {
                ConectaTopBar(
                    title = topBarTitle,
                    showBackButton = showSubScreenBack,
                    onBackClick = {
                        if (uiState.currentTab == AppTab.LEARN) viewModel.closeModule()
                        else if (uiState.currentTab == AppTab.CHALLENGES) viewModel.closeChallenge()
                    },
                    onOpenAccessibility = { viewModel.openAccessibilitySheet(true) }
                )
            },
            bottomBar = {
                ConectaBottomNav(
                    currentTab = uiState.currentTab,
                    onSelectTab = viewModel::selectTab
                )
            },
            snackbarHost = {
                SnackbarHost(hostState = snackbarHostState) { data ->
                    Snackbar(
                        snackbarData = data,
                        modifier = Modifier.padding(12.dp)
                    )
                }
            }
        ) { innerPadding ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                when (uiState.currentTab) {
                    AppTab.HOME -> HomeScreen(
                        progress = uiState.progress,
                        medals = uiState.medals,
                        onStartLearning = { viewModel.selectTab(AppTab.LEARN) },
                        onOpenDailyChallenge = { viewModel.selectTab(AppTab.CHALLENGES) },
                        onOpenTrustedHelp = { viewModel.selectTab(AppTab.HELP) },
                        onOpenAccessibility = { viewModel.openAccessibilitySheet(true) }
                    )

                    AppTab.LEARN -> LearnScreen(
                        progress = uiState.progress,
                        activeModuleId = uiState.activeModuleId,
                        isSpeaking = isSpeaking,
                        activeUtteranceId = activeUtteranceId,
                        onOpenModule = viewModel::openModule,
                        onCloseModule = viewModel::closeModule,
                        onMarkLessonRead = viewModel::markLessonRead,
                        onCompleteModule = viewModel::completeModule,
                        onOpenTrustedHelp = { viewModel.selectTab(AppTab.HELP) },
                        onToggleSpeak = viewModel::toggleSpeak
                    )

                    AppTab.CHALLENGES -> ChallengesScreen(
                        progress = uiState.progress,
                        activeChallengeId = uiState.activeChallengeId,
                        isSpeaking = isSpeaking,
                        activeUtteranceId = activeUtteranceId,
                        onOpenChallenge = viewModel::openChallenge,
                        onCloseChallenge = viewModel::closeChallenge,
                        onCompleteChallenge = viewModel::completeChallenge,
                        onOpenTrustedHelp = { viewModel.selectTab(AppTab.HELP) },
                        onToggleSpeak = viewModel::toggleSpeak
                    )

                    AppTab.HELP -> TrustedHelpScreen(
                        isSpeaking = isSpeaking,
                        activeUtteranceId = activeUtteranceId,
                        onToggleSpeak = viewModel::toggleSpeak,
                        onShowMessage = viewModel::showBannerMessage
                    )

                    AppTab.ACHIEVEMENTS -> AchievementsScreen(
                        progress = uiState.progress,
                        medals = uiState.medals,
                        onResetDemoProgress = viewModel::resetDemoProgress
                    )
                }
            }
        }

        if (uiState.showAccessibilitySheet) {
            AccessibilityModalSheet(
                settings = uiState.accessibility,
                isSpeaking = isSpeaking,
                activeUtteranceId = activeUtteranceId,
                onSelectFontScale = viewModel::setFontScale,
                onToggleHighContrast = viewModel::setHighContrast,
                onToggleReduceAnimations = viewModel::setReduceAnimations,
                onTestAudio = {
                    viewModel.toggleSpeak(
                        "test_audio",
                        "Olá! A leitura em voz alta do Conecta Seguro está funcionando em português."
                    )
                },
                onDismiss = { viewModel.openAccessibilitySheet(false) }
            )
        }
    }
}
