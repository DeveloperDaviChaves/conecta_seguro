package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.automirrored.filled.Chat
import androidx.compose.material.icons.filled.AccountBalance
import androidx.compose.material.icons.filled.CardGiftcard
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Payments
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Security
import androidx.compose.material.icons.filled.Sms
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import com.example.data.EducationalContent
import com.example.model.ChallengeOption
import com.example.model.ChallengeScenario
import com.example.model.SimulationType
import com.example.model.UserProgress
import com.example.ui.components.AccessibleProgressBar
import com.example.ui.components.ConectaCard
import com.example.ui.components.SpeakAloudButton
import com.example.ui.theme.LocalSemanticColors

@Composable
fun ChallengesScreen(
    progress: UserProgress,
    activeChallengeId: String?,
    isSpeaking: Boolean,
    activeUtteranceId: String?,
    onOpenChallenge: (String) -> Unit,
    onCloseChallenge: () -> Unit,
    onCompleteChallenge: (String) -> Unit,
    onOpenTrustedHelp: () -> Unit,
    onToggleSpeak: (String, String) -> Unit
) {
    val activeChallenge = remember(activeChallengeId) {
        EducationalContent.challenges.firstOrNull { it.id == activeChallengeId }
    }

    if (activeChallenge != null) {
        ChallengePlayView(
            scenario = activeChallenge,
            isAlreadyCompleted = activeChallenge.id in progress.completedChallenges,
            isSpeaking = isSpeaking,
            activeUtteranceId = activeUtteranceId,
            onBackToList = onCloseChallenge,
            onSolvedSafely = { onCompleteChallenge(activeChallenge.id) },
            onOpenTrustedHelp = onOpenTrustedHelp,
            onToggleSpeak = onToggleSpeak
        )
    } else {
        ChallengeListView(
            progress = progress,
            onOpenChallenge = onOpenChallenge
        )
    }
}

@Composable
private fun ChallengeListView(
    progress: UserProgress,
    onOpenChallenge: (String) -> Unit
) {
    val semantic = LocalSemanticColors.current
    val challenges = EducationalContent.challenges
    val completedCount = progress.completedChallenges.size

    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        LazyColumn(
            modifier = Modifier
                .widthIn(max = 680.dp)
                .fillMaxSize(),
            contentPadding = PaddingValues(14.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item(key = "challenges_header") {
                ConectaCard(containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = if (semantic.highContrast) 1f else 0.45f)) {
                    Text(
                        text = "Desafios Práticos",
                        style = MaterialTheme.typography.headlineSmall,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = "Aqui você treina com situações fictícias e seguras, sem nenhum risco real e sem perder pontos se errar.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    AccessibleProgressBar(progress = completedCount.toFloat() / challenges.size.toFloat())
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = "$completedCount de ${challenges.size} desafios resolvidos com segurança (+10 pts cada)",
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
            }

            items(
                items = challenges,
                key = { it.id }
            ) { scenario ->
                val isCompleted = scenario.id in progress.completedChallenges

                ConectaCard(
                    modifier = Modifier.testTag("challenge_card_${scenario.id}"),
                    borderColor = if (isCompleted) semantic.onSafeContainer else MaterialTheme.colorScheme.outline,
                    onClick = { onOpenChallenge(scenario.id) }
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(50.dp)
                                .clip(CircleShape)
                                .background(
                                    if (isCompleted) semantic.safeContainer
                                    else MaterialTheme.colorScheme.tertiaryContainer
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = if (isCompleted) Icons.Filled.CheckCircle else iconForSimulation(scenario.type),
                                contentDescription = null,
                                tint = if (isCompleted) semantic.onSafeContainer else MaterialTheme.colorScheme.onTertiaryContainer,
                                modifier = Modifier.size(26.dp)
                            )
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Text(
                                    text = scenario.code,
                                    style = MaterialTheme.typography.labelMedium,
                                    color = MaterialTheme.colorScheme.primary,
                                    fontWeight = FontWeight.Bold
                                )
                                Surface(
                                    shape = RoundedCornerShape(8.dp),
                                    color = if (isCompleted) semantic.safeContainer else MaterialTheme.colorScheme.surfaceVariant
                                ) {
                                    Text(
                                        text = if (isCompleted) "Praticado ✓" else "Treinar agora",
                                        style = MaterialTheme.typography.labelMedium,
                                        color = if (isCompleted) semantic.onSafeContainer else MaterialTheme.colorScheme.onSurfaceVariant,
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                    )
                                }
                            }
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = scenario.title,
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = scenario.subtitle,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        Spacer(modifier = Modifier.width(8.dp))
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                            contentDescription = "Abrir ${scenario.code}",
                            tint = MaterialTheme.colorScheme.primary
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun ChallengePlayView(
    scenario: ChallengeScenario,
    isAlreadyCompleted: Boolean,
    isSpeaking: Boolean,
    activeUtteranceId: String?,
    onBackToList: () -> Unit,
    onSolvedSafely: () -> Unit,
    onOpenTrustedHelp: () -> Unit,
    onToggleSpeak: (String, String) -> Unit
) {
    val semantic = LocalSemanticColors.current
    var selectedOption by remember(scenario.id) { mutableStateOf<ChallengeOption?>(null) }

    BackHandler {
        onBackToList()
    }

    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        Column(
            modifier = Modifier
                .widthIn(max = 680.dp)
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Safe simulation disclaimer banner
            Surface(
                shape = RoundedCornerShape(14.dp),
                color = MaterialTheme.colorScheme.secondaryContainer,
                border = BorderStroke(
                    width = if (semantic.highContrast) 2.dp else 1.dp,
                    color = MaterialTheme.colorScheme.secondary
                )
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Filled.Security,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onSecondaryContainer,
                        modifier = Modifier.size(22.dp)
                    )
                    Spacer(modifier = Modifier.width(10.dp))
                    Text(
                        text = "${scenario.code}: ${scenario.title} — Simulação fictícia e segura",
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.onSecondaryContainer
                    )
                }
            }

            // Simulated Device / Message Interface
            SimulatedScenarioCard(scenario = scenario)

            SpeakAloudButton(
                utteranceId = "chal_${scenario.id}_tts",
                activeUtteranceId = activeUtteranceId,
                isSpeaking = isSpeaking,
                labelIdle = "Ouvir situação em voz alta",
                onClick = {
                    val text = buildString {
                        append("${scenario.code}: ${scenario.title}. ")
                        append("Remetente: ${scenario.senderLabel}. ")
                        append(scenario.simulatedBody)
                        if (scenario.simulatedExtra != null) {
                            append(". ${scenario.simulatedExtra}")
                        }
                    }
                    onToggleSpeak("chal_${scenario.id}_tts", text)
                }
            )

            // Decision Options
            ConectaCard {
                Text(
                    text = "Como você agiria nessa situação?",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.primary
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = "Escolha uma das opções abaixo com calma:",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(modifier = Modifier.height(12.dp))

                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    scenario.options.forEach { option ->
                        val isSelected = selectedOption?.id == option.id
                        val bg = when {
                            selectedOption == null -> MaterialTheme.colorScheme.surfaceVariant
                            isSelected && option.isSafe -> semantic.safeContainer
                            isSelected && !option.isSafe -> semantic.riskContainer
                            else -> MaterialTheme.colorScheme.surfaceVariant
                        }
                        val borderColor = when {
                            isSelected && option.isSafe -> semantic.onSafeContainer
                            isSelected && !option.isSafe -> semantic.onRiskContainer
                            else -> MaterialTheme.colorScheme.outline
                        }

                        Surface(
                            onClick = {
                                selectedOption = option
                                if (option.isSafe) {
                                    onSolvedSafely()
                                }
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .heightIn(min = 56.dp)
                                .testTag("challenge_option_${option.id}"),
                            shape = RoundedCornerShape(14.dp),
                            color = bg,
                            border = BorderStroke(
                                width = if (isSelected || semantic.highContrast) 2.dp else 1.dp,
                                color = borderColor
                            )
                        ) {
                            Text(
                                text = option.text,
                                style = MaterialTheme.typography.bodyLarge,
                                color = MaterialTheme.colorScheme.onSurface,
                                modifier = Modifier.padding(14.dp)
                            )
                        }
                    }
                }
            }

            // Immediate Feedback Section
            val chosen = selectedOption
            if (chosen != null) {
                ConectaCard(
                    modifier = Modifier.testTag("challenge_feedback_card"),
                    containerColor = if (chosen.isSafe) semantic.safeContainer else semantic.riskContainer,
                    borderColor = if (chosen.isSafe) semantic.onSafeContainer else semantic.onRiskContainer
                ) {
                    val accentColor = if (chosen.isSafe) semantic.onSafeContainer else semantic.onRiskContainer

                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = if (chosen.isSafe) Icons.Filled.CheckCircle else Icons.Filled.Warning,
                            contentDescription = null,
                            tint = accentColor,
                            modifier = Modifier.size(30.dp)
                        )
                        Spacer(modifier = Modifier.width(10.dp))
                        Text(
                            text = chosen.feedbackTitle,
                            style = MaterialTheme.typography.titleLarge,
                            color = accentColor
                        )
                    }

                    if (chosen.isSafe) {
                        Spacer(modifier = Modifier.height(8.dp))
                        Surface(
                            shape = RoundedCornerShape(10.dp),
                            color = MaterialTheme.colorScheme.surface
                        ) {
                            Text(
                                text = if (isAlreadyCompleted) {
                                    "Você praticou com segurança! (+10 pts já registrados)"
                                } else {
                                    "+10 pontos conquistados pela resposta segura!"
                                },
                                style = MaterialTheme.typography.labelLarge,
                                color = MaterialTheme.colorScheme.onSurface,
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
                            )
                        }
                    } else {
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = "Não se preocupe: você não perdeu pontos. Aqui é um espaço seguro para praticar!",
                            style = MaterialTheme.typography.bodyMedium,
                            fontWeight = FontWeight.Bold,
                            color = accentColor
                        )
                    }

                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = "Por que isso é um sinal de golpe?",
                        style = MaterialTheme.typography.titleMedium,
                        color = accentColor
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = chosen.whyScam,
                        style = MaterialTheme.typography.bodyLarge,
                        color = accentColor
                    )

                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = "Como agir na vida real:",
                        style = MaterialTheme.typography.titleMedium,
                        color = accentColor
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    chosen.howToAct.forEachIndexed { index, stepText ->
                        Text(
                            text = "${index + 1}. $stepText",
                            style = MaterialTheme.typography.bodyLarge,
                            color = accentColor,
                            modifier = Modifier.padding(bottom = 4.dp)
                        )
                    }

                    Spacer(modifier = Modifier.height(10.dp))
                    SpeakAloudButton(
                        utteranceId = "chal_fb_${chosen.id}",
                        activeUtteranceId = activeUtteranceId,
                        isSpeaking = isSpeaking,
                        labelIdle = "Ouvir explicação da resposta",
                        onClick = {
                            val fbText = buildString {
                                append(chosen.feedbackTitle).append(". ")
                                append("Por que isso é um sinal de golpe: ").append(chosen.whyScam).append(". ")
                                append("Como agir na vida real: ")
                                chosen.howToAct.forEachIndexed { idx, line ->
                                    append("Passo ${idx + 1}: $line. ")
                                }
                            }
                            onToggleSpeak("chal_fb_${chosen.id}", fbText)
                        }
                    )
                }

                ConectaCard(
                    containerColor = MaterialTheme.colorScheme.tertiaryContainer.copy(
                        alpha = if (semantic.highContrast) 1f else 0.75f
                    ),
                    borderColor = MaterialTheme.colorScheme.tertiary
                ) {
                    Text(
                        text = "Cuidado contínuo: ninguém fica imune",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onTertiaryContainer
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "Acertar um desafio ajuda a treinar o olhar, mas os golpes mudam sempre. Se houver pressa ou pedido incomum (banco, gov.br, benefício, cuidador ou familiar), pare, confira pelo canal oficial e peça apoio na Ajuda de Confiança.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onTertiaryContainer
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    OutlinedButton(
                        onClick = onOpenTrustedHelp,
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(min = 50.dp)
                            .testTag("challenge_trusted_help_button"),
                        shape = RoundedCornerShape(14.dp)
                    ) {
                        Text("Ir para Ajuda de Confiança", style = MaterialTheme.typography.labelLarge)
                    }
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    OutlinedButton(
                        onClick = { selectedOption = null },
                        modifier = Modifier
                            .weight(1f)
                            .heightIn(min = 54.dp)
                            .testTag("challenge_retry_button"),
                        shape = RoundedCornerShape(16.dp)
                    ) {
                        Icon(Icons.Filled.Refresh, contentDescription = null)
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Refazer desafio", style = MaterialTheme.typography.labelLarge)
                    }
                    Button(
                        onClick = onBackToList,
                        modifier = Modifier
                            .weight(1f)
                            .heightIn(min = 54.dp)
                            .testTag("challenge_back_list_button"),
                        shape = RoundedCornerShape(16.dp),
                        contentPadding = PaddingValues(12.dp)
                    ) {
                        Text("Outros desafios", style = MaterialTheme.typography.labelLarge)
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))
        }
    }
}

@Composable
private fun SimulatedScenarioCard(scenario: ChallengeScenario) {
    val semantic = LocalSemanticColors.current

    val headerColor = when {
        semantic.highContrast -> MaterialTheme.colorScheme.surfaceVariant
        scenario.type == SimulationType.WHATSAPP -> Color(0xFF1F5C4B)
        scenario.type == SimulationType.SMS -> MaterialTheme.colorScheme.primary
        scenario.type == SimulationType.PRIZE -> Color(0xFF8C4E12)
        scenario.type == SimulationType.PASSWORD -> MaterialTheme.colorScheme.primary
        scenario.type == SimulationType.PIX -> Color(0xFF163A54)
        else -> MaterialTheme.colorScheme.primary
    }
    val headerContentColor = if (semantic.highContrast) {
        MaterialTheme.colorScheme.primary
    } else {
        Color.White
    }

    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(2.dp, MaterialTheme.colorScheme.outline)
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            // Simulated App Header Bar
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(headerColor)
                    .padding(horizontal = 16.dp, vertical = 14.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(42.dp)
                        .clip(CircleShape)
                        .background(headerContentColor.copy(alpha = 0.2f)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = if (scenario.type == SimulationType.WHATSAPP) Icons.Filled.Person else iconForSimulation(scenario.type),
                        contentDescription = null,
                        tint = headerContentColor,
                        modifier = Modifier.size(24.dp)
                    )
                }
                Spacer(modifier = Modifier.width(12.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = scenario.senderLabel,
                        style = MaterialTheme.typography.titleMedium,
                        color = headerContentColor
                    )
                    Text(
                        text = scenario.senderSubLabel,
                        style = MaterialTheme.typography.labelMedium,
                        color = headerContentColor.copy(alpha = 0.9f)
                    )
                }
            }

            // Simulated Message Body
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text(
                    text = scenario.simulatedHeadline,
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.primary
                )

                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = MaterialTheme.colorScheme.surfaceVariant,
                    border = BorderStroke(
                        1.dp,
                        MaterialTheme.colorScheme.outline
                    )
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Text(
                            text = scenario.simulatedBody,
                            style = MaterialTheme.typography.bodyLarge,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        if (scenario.simulatedExtra != null) {
                            Spacer(modifier = Modifier.height(10.dp))
                            Text(
                                text = scenario.simulatedExtra,
                                style = MaterialTheme.typography.bodyMedium,
                                fontWeight = FontWeight.Bold,
                                textDecoration = if (scenario.type == SimulationType.SMS) TextDecoration.Underline else TextDecoration.None,
                                color = if (scenario.type == SimulationType.SMS) {
                                    MaterialTheme.colorScheme.error
                                } else {
                                    MaterialTheme.colorScheme.onSurface
                                }
                            )
                        }
                    }
                }

                if (scenario.simulatedFakeActionLabel != null) {
                    Surface(
                        shape = RoundedCornerShape(10.dp),
                        color = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.6f)
                    ) {
                        Text(
                            text = "ⓘ ${scenario.simulatedFakeActionLabel}",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onTertiaryContainer,
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
                        )
                    }
                }
            }
        }
    }
}

private fun iconForSimulation(type: SimulationType): ImageVector {
    return when (type) {
        SimulationType.WHATSAPP -> Icons.AutoMirrored.Filled.Chat
        SimulationType.SMS -> Icons.Filled.Sms
        SimulationType.PRIZE -> Icons.Filled.CardGiftcard
        SimulationType.PASSWORD -> Icons.Filled.Lock
        SimulationType.PIX -> Icons.Filled.Payments
    }
}
