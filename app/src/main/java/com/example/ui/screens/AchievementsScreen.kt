package com.example.ui.screens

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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.RadioButtonUnchecked
import androidx.compose.material.icons.filled.RestartAlt
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.EducationalContent
import com.example.model.Medal
import com.example.model.UserProgress
import com.example.model.levelForPoints
import com.example.ui.components.AccessibleProgressBar
import com.example.ui.components.ConectaCard
import com.example.ui.theme.LocalSemanticColors

@Composable
fun AchievementsScreen(
    progress: UserProgress,
    medals: List<Medal>,
    onResetDemoProgress: () -> Unit
) {
    val semantic = LocalSemanticColors.current
    val levelInfo = remember(progress.points) { levelForPoints(progress.points) }
    var showResetDialog by remember { mutableStateOf(false) }

    val progressFraction = remember(progress.points, levelInfo) {
        val next = levelInfo.nextLevelPoints
        if (next == null) 1f
        else {
            val span = (next - levelInfo.minPoints).coerceAtLeast(1)
            (progress.points - levelInfo.minPoints).toFloat() / span.toFloat()
        }
    }

    if (showResetDialog) {
        AlertDialog(
            onDismissRequest = { showResetDialog = false },
            title = {
                Text(
                    text = "Reiniciar progresso?",
                    style = MaterialTheme.typography.titleLarge
                )
            },
            text = {
                Text(
                    text = "Isso apagará seus pontos, módulos concluídos, desafios e medalhas salvos neste aparelho para recomeçar a demonstração do zero.",
                    style = MaterialTheme.typography.bodyLarge
                )
            },
            confirmButton = {
                Button(
                    onClick = {
                        showResetDialog = false
                        onResetDemoProgress()
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.error,
                        contentColor = MaterialTheme.colorScheme.onError
                    ),
                    modifier = Modifier
                        .heightIn(min = 48.dp)
                        .testTag("confirm_reset_button")
                ) {
                    Text("Sim, reiniciar", style = MaterialTheme.typography.labelLarge)
                }
            },
            dismissButton = {
                OutlinedButton(
                    onClick = { showResetDialog = false },
                    modifier = Modifier.heightIn(min = 48.dp)
                ) {
                    Text("Cancelar", style = MaterialTheme.typography.labelLarge)
                }
            }
        )
    }

    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        LazyColumn(
            modifier = Modifier
                .widthIn(max = 680.dp)
                .fillMaxSize(),
            contentPadding = PaddingValues(14.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item(key = "achievements_summary") {
                ConectaCard(
                    containerColor = MaterialTheme.colorScheme.primaryContainer.copy(
                        alpha = if (semantic.highContrast) 1f else 0.5f
                    )
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "Seu nível",
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Text(
                                text = levelInfo.name,
                                style = MaterialTheme.typography.headlineSmall,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }
                        Surface(
                            shape = RoundedCornerShape(14.dp),
                            color = MaterialTheme.colorScheme.primary,
                            contentColor = MaterialTheme.colorScheme.onPrimary
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(Icons.Filled.Star, contentDescription = null, modifier = Modifier.size(22.dp))
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = "${progress.points} pts",
                                    style = MaterialTheme.typography.titleMedium
                                )
                            }
                        }
                    }
                    Spacer(modifier = Modifier.height(12.dp))
                    AccessibleProgressBar(progress = progressFraction)
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = if (levelInfo.nextLevelPoints != null && levelInfo.nextLevelName != null) {
                            "Próximo nível: ${levelInfo.nextLevelName} (${levelInfo.nextLevelPoints} pts)"
                        } else {
                            "Nível máximo alcançado! Você é um Guardião da Segurança."
                        },
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    Text(
                        text = "Módulos concluídos: ${progress.completedModules.size} de ${EducationalContent.modules.size}  •  Desafios resolvidos: ${progress.completedChallenges.size} de ${EducationalContent.challenges.size}",
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
            }

            item(key = "achievements_care_note") {
                ConectaCard(
                    containerColor = MaterialTheme.colorScheme.tertiaryContainer.copy(
                        alpha = if (semantic.highContrast) 1f else 0.7f
                    ),
                    borderColor = MaterialTheme.colorScheme.tertiary
                ) {
                    Text(
                        text = "Prática diária, sem falsa segurança",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onTertiaryContainer
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = "Pontos e medalhas celebram o seu aprendizado, mas não deixam ninguém imune a golpes. O que protege você todos os dias é manter a dúvida saudável, conferir pelo canal oficial (banco, gov.br ou telefone salvo) e pedir apoio diante de qualquer pressa — mesmo em situações ligadas a familiares ou cuidadores.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onTertiaryContainer
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "Celular compartilhado ou em grupo: este aparelho não guarda nome, CPF nem senha, e você pode praticar sozinho ou com apoio de alguém de confiança.",
                        style = MaterialTheme.typography.bodyMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onTertiaryContainer
                    )
                }
            }

            item(key = "medals_header") {
                Text(
                    text = "Galeria de Medalhas (${medals.count { it.unlocked }} de ${medals.size})",
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onBackground
                )
            }

            items(
                items = medals,
                key = { it.id }
            ) { medal ->
                ConectaCard(
                    modifier = Modifier.testTag("medal_card_${medal.id}"),
                    containerColor = if (medal.unlocked) semantic.safeContainer else MaterialTheme.colorScheme.surface,
                    borderColor = if (medal.unlocked) semantic.onSafeContainer else MaterialTheme.colorScheme.outline
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(54.dp)
                                .clip(CircleShape)
                                .background(
                                    if (medal.unlocked) MaterialTheme.colorScheme.tertiaryContainer
                                    else MaterialTheme.colorScheme.surfaceVariant
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = if (medal.unlocked) Icons.Filled.EmojiEvents else Icons.Filled.Lock,
                                contentDescription = if (medal.unlocked) "Medalha conquistada" else "Medalha bloqueada",
                                tint = if (medal.unlocked) MaterialTheme.colorScheme.tertiary else MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.size(28.dp)
                            )
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Text(
                                    text = medal.title,
                                    style = MaterialTheme.typography.titleMedium,
                                    color = if (medal.unlocked) semantic.onSafeContainer else MaterialTheme.colorScheme.onSurface
                                )
                                Surface(
                                    shape = RoundedCornerShape(8.dp),
                                    color = if (medal.unlocked) semantic.onSafeContainer else MaterialTheme.colorScheme.surfaceVariant
                                ) {
                                    Text(
                                        text = if (medal.unlocked) "Conquistada" else "A desbloquear",
                                        style = MaterialTheme.typography.labelMedium,
                                        color = if (medal.unlocked) MaterialTheme.colorScheme.surface else MaterialTheme.colorScheme.onSurfaceVariant,
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                                    )
                                }
                            }
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = if (medal.unlocked) medal.description else "Como conquistar: ${medal.requirementText}",
                                style = MaterialTheme.typography.bodyMedium,
                                color = if (medal.unlocked) semantic.onSafeContainer else MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }

            item(key = "modules_and_challenges_summary") {
                ConectaCard {
                    Text(
                        text = "Resumo dos Módulos e Desafios",
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Spacer(modifier = Modifier.height(10.dp))

                    Text(
                        text = "Módulos Essenciais (1 a 8):",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    EducationalContent.modules.take(8).forEach { mod ->
                        StatusRow(
                            label = "${mod.number}. ${mod.title}",
                            done = mod.id in progress.completedModules
                        )
                    }

                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = "Golpes Comuns no Dia a Dia (9 a 14):",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    EducationalContent.modules.drop(8).forEach { mod ->
                        StatusRow(
                            label = "${mod.number}. ${mod.title}",
                            done = mod.id in progress.completedModules
                        )
                    }

                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = "Desafios práticos:",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    EducationalContent.challenges.forEach { chal ->
                        StatusRow(
                            label = "${chal.code} – ${chal.title}",
                            done = chal.id in progress.completedChallenges
                        )
                    }
                }
            }

            item(key = "reset_demo_footer") {
                Box(
                    modifier = Modifier.fillMaxWidth(),
                    contentAlignment = Alignment.Center
                ) {
                    TextButton(
                        onClick = { showResetDialog = true },
                        modifier = Modifier
                            .heightIn(min = 48.dp)
                            .testTag("reset_demo_progress_button")
                    ) {
                        Icon(
                            imageVector = Icons.Filled.RestartAlt,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = "Reiniciar progresso de demonstração",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            fontWeight = FontWeight.Medium
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun StatusRow(label: String, done: Boolean) {
    val semantic = LocalSemanticColors.current
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = if (done) Icons.Filled.CheckCircle else Icons.Filled.RadioButtonUnchecked,
            contentDescription = if (done) "Concluído" else "Pendente",
            tint = if (done) semantic.onSafeContainer else MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.size(22.dp)
        )
        Spacer(modifier = Modifier.width(10.dp))
        Text(
            text = label,
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = if (done) FontWeight.Bold else FontWeight.Normal,
            color = if (done) MaterialTheme.colorScheme.onSurface else MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}
