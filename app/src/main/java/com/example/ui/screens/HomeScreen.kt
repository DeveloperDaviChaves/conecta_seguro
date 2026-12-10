package com.example.ui.screens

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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.AccessibilityNew
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Handshake
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.VerifiedUser
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.model.Medal
import com.example.model.UserProgress
import com.example.model.levelForPoints
import com.example.ui.components.AccessibleProgressBar
import com.example.ui.components.ConectaCard
import com.example.ui.theme.LocalSemanticColors
import java.util.Calendar

@Composable
fun HomeScreen(
    progress: UserProgress,
    medals: List<Medal>,
    onStartLearning: () -> Unit,
    onOpenDailyChallenge: () -> Unit,
    onOpenTrustedHelp: () -> Unit,
    onOpenAccessibility: () -> Unit
) {
    val semantic = LocalSemanticColors.current
    val levelInfo = remember(progress.points) { levelForPoints(progress.points) }
    val unlockedMedalsCount = remember(medals) { medals.count { it.unlocked } }

    val greeting = remember {
        val hour = Calendar.getInstance().get(Calendar.HOUR_OF_DAY)
        when {
            hour < 12 -> "Bom dia! Que bom ver você por aqui."
            hour < 18 -> "Boa tarde! Vamos aprender com calma."
            else -> "Boa noite! Seu espaço seguro está pronto."
        }
    }

    val progressFraction = remember(progress.points, levelInfo) {
        val next = levelInfo.nextLevelPoints
        if (next == null) {
            1f
        } else {
            val span = (next - levelInfo.minPoints).coerceAtLeast(1)
            (progress.points - levelInfo.minPoints).toFloat() / span.toFloat()
        }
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
                .padding(horizontal = 14.dp, vertical = 14.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Lightweight Vector-Based Welcome Card (zero heavy bitmaps)
            ConectaCard(containerColor = MaterialTheme.colorScheme.surface) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(56.dp)
                            .clip(CircleShape)
                            .background(MaterialTheme.colorScheme.secondaryContainer),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Filled.VerifiedUser,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.secondary,
                            modifier = Modifier.size(32.dp)
                        )
                    }
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = greeting,
                            style = MaterialTheme.typography.titleLarge,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = "Aprender, reconhecer e se proteger",
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                }
                Spacer(modifier = Modifier.height(10.dp))
                Text(
                    text = "Tudo no seu ritmo, com letras confortáveis e funcionamento completo mesmo sem internet.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            // Progress Summary Card
            ConectaCard(
                containerColor = MaterialTheme.colorScheme.primaryContainer.copy(
                    alpha = if (semantic.highContrast) 1f else 0.45f
                )
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "Seu nível atual",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = levelInfo.name,
                            style = MaterialTheme.typography.titleLarge,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = MaterialTheme.colorScheme.primary,
                        contentColor = MaterialTheme.colorScheme.onPrimary
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Star,
                                contentDescription = null,
                                modifier = Modifier.size(20.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = "${progress.points} pts",
                                style = MaterialTheme.typography.labelLarge
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))
                AccessibleProgressBar(progress = progressFraction)
                Spacer(modifier = Modifier.height(8.dp))

                val nextLevelPoints = levelInfo.nextLevelPoints
                val nextLevelName = levelInfo.nextLevelName
                Text(
                    text = if (nextLevelPoints != null && nextLevelName != null) {
                        "Faltam ${nextLevelPoints - progress.points} pts para alcançar $nextLevelName"
                    } else {
                        "Você alcançou o nível máximo: Guardião da Segurança!"
                    },
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )

                Spacer(modifier = Modifier.height(10.dp))
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(
                        imageVector = Icons.Filled.EmojiEvents,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.secondary,
                        modifier = Modifier.size(22.dp)
                    )
                    Text(
                        text = "Medalhas conquistadas: $unlockedMedalsCount de ${medals.size}",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
            }

            // Daily Mission Card
            val missionDone = progress.dailyMissionCompleted
            ConectaCard(
                containerColor = if (missionDone) {
                    semantic.safeContainer
                } else {
                    MaterialTheme.colorScheme.tertiaryContainer.copy(
                        alpha = if (semantic.highContrast) 1f else 0.7f
                    )
                },
                borderColor = if (missionDone) semantic.onSafeContainer else MaterialTheme.colorScheme.tertiary
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.weight(1f)
                    ) {
                        Icon(
                            imageVector = if (missionDone) Icons.Filled.CheckCircle else Icons.Filled.Quiz,
                            contentDescription = null,
                            tint = if (missionDone) semantic.onSafeContainer else MaterialTheme.colorScheme.tertiary,
                            modifier = Modifier.size(26.dp)
                        )
                        Spacer(modifier = Modifier.width(10.dp))
                        Text(
                            text = "Missão do Dia",
                            style = MaterialTheme.typography.titleLarge,
                            color = if (missionDone) semantic.onSafeContainer else MaterialTheme.colorScheme.onTertiaryContainer
                        )
                    }
                    Surface(
                        shape = RoundedCornerShape(10.dp),
                        color = if (missionDone) semantic.onSafeContainer else MaterialTheme.colorScheme.tertiary
                    ) {
                        Text(
                            text = if (missionDone) "Concluída" else "+15 pts",
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Bold,
                            color = if (missionDone) MaterialTheme.colorScheme.surface else MaterialTheme.colorScheme.onTertiary,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                        )
                    }
                }
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = if (missionDone) {
                        "Muito bem! Você já praticou um desafio hoje e garantiu +15 pontos extras."
                    } else {
                        "Complete 1 desafio de simulação hoje para ganhar +15 pontos extras."
                    },
                    style = MaterialTheme.typography.bodyLarge,
                    color = if (missionDone) semantic.onSafeContainer else MaterialTheme.colorScheme.onTertiaryContainer
                )
                if (!missionDone) {
                    Spacer(modifier = Modifier.height(12.dp))
                    OutlinedButton(
                        onClick = onOpenDailyChallenge,
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(min = 50.dp)
                            .testTag("home_daily_mission_button"),
                        shape = RoundedCornerShape(14.dp),
                        border = BorderStroke(
                            width = 2.dp,
                            color = MaterialTheme.colorScheme.tertiary
                        )
                    ) {
                        Text(
                            text = "Praticar 1 desafio agora",
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.onTertiaryContainer
                        )
                    }
                }
            }

            // Primary CTA: Começar a aprender
            Button(
                onClick = onStartLearning,
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 58.dp)
                    .testTag("home_start_learning_button"),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    contentColor = MaterialTheme.colorScheme.onPrimary
                ),
                contentPadding = PaddingValues(horizontal = 20.dp, vertical = 14.dp)
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.MenuBook,
                    contentDescription = null,
                    modifier = Modifier.size(26.dp)
                )
                Spacer(modifier = Modifier.width(12.dp))
                Text(
                    text = "Começar a aprender",
                    style = MaterialTheme.typography.titleMedium
                )
            }

            // Secondary CTA: Preciso de ajuda
            Button(
                onClick = onOpenTrustedHelp,
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 56.dp)
                    .testTag("home_trusted_help_button"),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.secondaryContainer,
                    contentColor = MaterialTheme.colorScheme.onSecondaryContainer
                ),
                border = BorderStroke(
                    width = if (semantic.highContrast) 2.dp else 1.5.dp,
                    color = MaterialTheme.colorScheme.secondary
                ),
                contentPadding = PaddingValues(horizontal = 20.dp, vertical = 14.dp)
            ) {
                Icon(
                    imageVector = Icons.Filled.Handshake,
                    contentDescription = null,
                    modifier = Modifier.size(24.dp)
                )
                Spacer(modifier = Modifier.width(12.dp))
                Text(
                    text = "Preciso de ajuda (Ajuda de Confiança)",
                    style = MaterialTheme.typography.labelLarge
                )
            }

            // Accessibility Settings Shortcut Button
            OutlinedButton(
                onClick = onOpenAccessibility,
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 54.dp)
                    .testTag("home_accessibility_button"),
                shape = RoundedCornerShape(16.dp),
                border = BorderStroke(
                    width = if (semantic.highContrast) 2.dp else 1.dp,
                    color = MaterialTheme.colorScheme.outline
                ),
                contentPadding = PaddingValues(horizontal = 20.dp, vertical = 12.dp)
            ) {
                Icon(
                    imageVector = Icons.Filled.AccessibilityNew,
                    contentDescription = null,
                    modifier = Modifier.size(24.dp)
                )
                Spacer(modifier = Modifier.width(10.dp))
                Text(
                    text = "Configurações de Acessibilidade",
                    style = MaterialTheme.typography.labelLarge
                )
            }

            Spacer(modifier = Modifier.height(6.dp))
        }
    }
}
