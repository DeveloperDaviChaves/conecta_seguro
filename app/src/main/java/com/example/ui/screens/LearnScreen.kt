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
import androidx.compose.material.icons.automirrored.filled.ReceiptLong
import androidx.compose.material.icons.filled.AccountBalance
import androidx.compose.material.icons.filled.Badge
import androidx.compose.material.icons.filled.ChatBubble
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.LinkOff
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Payments
import androidx.compose.material.icons.filled.PersonSearch
import androidx.compose.material.icons.filled.PhoneInTalk
import androidx.compose.material.icons.filled.PhonelinkLock
import androidx.compose.material.icons.filled.PrivacyTip
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material.icons.filled.ShoppingBag
import androidx.compose.material.icons.filled.SupportAgent
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.EducationalContent
import com.example.model.LearningModule
import com.example.model.ModuleCategory
import com.example.model.ModuleIconKind
import com.example.model.UserProgress
import com.example.ui.components.AccessibleProgressBar
import com.example.ui.components.ConectaCard
import com.example.ui.components.SpeakAloudButton
import com.example.ui.theme.LocalSemanticColors

private enum class ModuleFilter(val label: String) {
    ESSENTIALS("Essenciais (1–8)"),
    DAILY_SCAMS("Dia a Dia (9–14)"),
    ALL("Todos (14)")
}

@Composable
fun LearnScreen(
    progress: UserProgress,
    activeModuleId: String?,
    isSpeaking: Boolean,
    activeUtteranceId: String?,
    onOpenModule: (String) -> Unit,
    onCloseModule: () -> Unit,
    onMarkLessonRead: (String) -> Unit,
    onCompleteModule: (String) -> Unit,
    onOpenTrustedHelp: () -> Unit,
    onToggleSpeak: (String, String) -> Unit
) {
    val activeModule = remember(activeModuleId) {
        EducationalContent.modules.firstOrNull { it.id == activeModuleId }
    }

    if (activeModule != null) {
        ModuleDetailFlow(
            module = activeModule,
            isAlreadyCompleted = activeModule.id in progress.completedModules,
            isSpeaking = isSpeaking,
            activeUtteranceId = activeUtteranceId,
            onBackToList = onCloseModule,
            onMarkLessonRead = { onMarkLessonRead(activeModule.id) },
            onCompleteModule = { onCompleteModule(activeModule.id) },
            onOpenNextModule = {
                val nextIndex = EducationalContent.modules.indexOfFirst { it.id == activeModule.id } + 1
                if (nextIndex in EducationalContent.modules.indices) {
                    onOpenModule(EducationalContent.modules[nextIndex].id)
                } else {
                    onCloseModule()
                }
            },
            hasNextModule = EducationalContent.modules.lastOrNull()?.id != activeModule.id,
            onOpenTrustedHelp = onOpenTrustedHelp,
            onToggleSpeak = onToggleSpeak
        )
    } else {
        ModuleListView(
            progress = progress,
            onOpenModule = onOpenModule
        )
    }
}

@Composable
private fun ModuleListView(
    progress: UserProgress,
    onOpenModule: (String) -> Unit
) {
    val semantic = LocalSemanticColors.current
    val allModules = EducationalContent.modules
    val completedCount = progress.completedModules.size
    var selectedFilter by rememberSaveable { mutableStateOf(ModuleFilter.ESSENTIALS) }

    val essentialsCompleted = remember(progress.completedModules) {
        allModules.count { it.category == ModuleCategory.ESSENTIALS && it.id in progress.completedModules }
    }
    val dailyCompleted = remember(progress.completedModules) {
        allModules.count { it.category == ModuleCategory.DAILY_SCAMS && it.id in progress.completedModules }
    }

    val displayedModules = remember(selectedFilter) {
        when (selectedFilter) {
            ModuleFilter.ESSENTIALS -> allModules.filter { it.category == ModuleCategory.ESSENTIALS }
            ModuleFilter.DAILY_SCAMS -> allModules.filter { it.category == ModuleCategory.DAILY_SCAMS }
            ModuleFilter.ALL -> allModules
        }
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
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item(key = "learn_header") {
                ConectaCard(
                    containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(
                        alpha = if (semantic.highContrast) 1f else 0.5f
                    )
                ) {
                    Text(
                        text = "Trilha de Aprendizagem",
                        style = MaterialTheme.typography.headlineSmall,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = "Escolha uma trilha abaixo. Cada módulo traz explicação simples, áudio em português, exemplo real e perguntas rápidas.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    AccessibleProgressBar(progress = completedCount.toFloat() / allModules.size.toFloat())
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = "$completedCount de ${allModules.size} módulos concluídos",
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
            }

            // Accessible Category Selector so older screens stay uncluttered
            item(key = "learn_category_selector") {
                ConectaCard(containerColor = MaterialTheme.colorScheme.surface) {
                    Text(
                        text = "Escolha a seção de módulos:",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        CategoryChoiceButton(
                            selected = selectedFilter == ModuleFilter.ESSENTIALS,
                            title = "Módulos Essenciais (1 a 8)",
                            status = "$essentialsCompleted de 8 concluídos",
                            tag = "filter_essentials",
                            onClick = { selectedFilter = ModuleFilter.ESSENTIALS }
                        )
                        CategoryChoiceButton(
                            selected = selectedFilter == ModuleFilter.DAILY_SCAMS,
                            title = "Golpes Comuns no Dia a Dia (9 a 14)",
                            status = "$dailyCompleted de 6 concluídos",
                            tag = "filter_daily_scams",
                            onClick = { selectedFilter = ModuleFilter.DAILY_SCAMS }
                        )
                        CategoryChoiceButton(
                            selected = selectedFilter == ModuleFilter.ALL,
                            title = "Ver todos os 14 módulos",
                            status = "$completedCount de 14 concluídos",
                            tag = "filter_all",
                            onClick = { selectedFilter = ModuleFilter.ALL }
                        )
                    }
                }
            }

            items(
                items = displayedModules,
                key = { it.id }
            ) { module ->
                val isCompleted = module.id in progress.completedModules
                val isLessonRead = module.id in progress.completedLessons

                ConectaCard(
                    modifier = Modifier.testTag("module_card_${module.id}"),
                    containerColor = MaterialTheme.colorScheme.surface,
                    borderColor = if (isCompleted) semantic.onSafeContainer else MaterialTheme.colorScheme.outline,
                    onClick = { onOpenModule(module.id) }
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
                                    else MaterialTheme.colorScheme.primaryContainer
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = if (isCompleted) Icons.Filled.CheckCircle else iconForModule(module.iconKind),
                                contentDescription = null,
                                tint = if (isCompleted) semantic.onSafeContainer else MaterialTheme.colorScheme.primary,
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
                                    text = "Módulo ${module.number}",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = MaterialTheme.colorScheme.primary,
                                    fontWeight = FontWeight.Bold
                                )
                                Surface(
                                    shape = RoundedCornerShape(8.dp),
                                    color = when {
                                        isCompleted -> semantic.safeContainer
                                        isLessonRead -> MaterialTheme.colorScheme.tertiaryContainer
                                        else -> MaterialTheme.colorScheme.surfaceVariant
                                    }
                                ) {
                                    Text(
                                        text = when {
                                            isCompleted -> "Concluído"
                                            isLessonRead -> "Em andamento"
                                            else -> "Disponível"
                                        },
                                        style = MaterialTheme.typography.labelMedium,
                                        color = when {
                                            isCompleted -> semantic.onSafeContainer
                                            isLessonRead -> MaterialTheme.colorScheme.onTertiaryContainer
                                            else -> MaterialTheme.colorScheme.onSurfaceVariant
                                        },
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                    )
                                }
                            }
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = module.title,
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = module.subtitle,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        Spacer(modifier = Modifier.width(8.dp))
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                            contentDescription = "Abrir módulo ${module.number}",
                            tint = MaterialTheme.colorScheme.primary
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun CategoryChoiceButton(
    selected: Boolean,
    title: String,
    status: String,
    tag: String,
    onClick: () -> Unit
) {
    val semantic = LocalSemanticColors.current
    Surface(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(min = 52.dp)
            .testTag(tag),
        shape = RoundedCornerShape(14.dp),
        color = if (selected) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surfaceVariant,
        border = BorderStroke(
            width = if (selected || semantic.highContrast) 2.dp else 1.dp,
            color = if (selected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outline
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 14.dp, vertical = 10.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = if (selected) "✓ $title" else title,
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = status,
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@Composable
private fun ModuleDetailFlow(
    module: LearningModule,
    isAlreadyCompleted: Boolean,
    isSpeaking: Boolean,
    activeUtteranceId: String?,
    onBackToList: () -> Unit,
    onMarkLessonRead: () -> Unit,
    onCompleteModule: () -> Unit,
    onOpenNextModule: () -> Unit,
    hasNextModule: Boolean,
    onOpenTrustedHelp: () -> Unit,
    onToggleSpeak: (String, String) -> Unit
) {
    val semantic = LocalSemanticColors.current
    var step by remember(module.id) { mutableIntStateOf(0) }
    val selectedAnswers = remember(module.id) { mutableStateMapOf<String, Int>() }

    BackHandler {
        if (step in 1..2) {
            step -= 1
        } else {
            onBackToList()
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
                .padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Step Progress Header
            ConectaCard(containerColor = MaterialTheme.colorScheme.surfaceVariant) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Módulo ${module.number} • Passo ${step + 1} de 4",
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Text(
                        text = when (step) {
                            0 -> "Explicação"
                            1 -> "Exemplo real"
                            2 -> "Fixação"
                            else -> "Conclusão"
                        },
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                Spacer(modifier = Modifier.height(8.dp))
                AccessibleProgressBar(progress = (step + 1) / 4f)
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = module.title,
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }

            when (step) {
                0 -> {
                    ConectaCard {
                        Text(
                            text = "Explicação simples",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Spacer(modifier = Modifier.height(10.dp))
                        SpeakAloudButton(
                            utteranceId = "${module.id}_exp",
                            activeUtteranceId = activeUtteranceId,
                            isSpeaking = isSpeaking,
                            labelIdle = "Ouvir explicação em voz alta",
                            onClick = {
                                onToggleSpeak(
                                    "${module.id}_exp",
                                    "${module.title}. ${module.simpleExplanation}. ${module.keyRule}"
                                )
                            }
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                        Text(
                            text = module.simpleExplanation,
                            style = MaterialTheme.typography.bodyLarge,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Spacer(modifier = Modifier.height(14.dp))
                        Surface(
                            shape = RoundedCornerShape(14.dp),
                            color = MaterialTheme.colorScheme.secondaryContainer,
                            border = if (semantic.highContrast) BorderStroke(2.dp, MaterialTheme.colorScheme.outline) else null
                        ) {
                            Row(
                                modifier = Modifier.padding(14.dp),
                                verticalAlignment = Alignment.Top
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.Info,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.onSecondaryContainer,
                                    modifier = Modifier.size(24.dp)
                                )
                                Spacer(modifier = Modifier.width(10.dp))
                                Text(
                                    text = module.keyRule,
                                    style = MaterialTheme.typography.bodyMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.onSecondaryContainer
                                )
                            }
                        }
                    }

                    Button(
                        onClick = {
                            onMarkLessonRead()
                            step = 1
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(min = 56.dp)
                            .testTag("module_step_next_1"),
                        shape = RoundedCornerShape(16.dp)
                    ) {
                        Text(
                            text = "Ver exemplo do cotidiano (+20 pts)",
                            style = MaterialTheme.typography.labelLarge
                        )
                    }
                }

                1 -> {
                    ConectaCard {
                        Text(
                            text = "Exemplo prático do dia a dia",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Spacer(modifier = Modifier.height(10.dp))
                        SpeakAloudButton(
                            utteranceId = "${module.id}_ex",
                            activeUtteranceId = activeUtteranceId,
                            isSpeaking = isSpeaking,
                            labelIdle = "Ouvir exemplo em voz alta",
                            onClick = {
                                onToggleSpeak(
                                    "${module.id}_ex",
                                    "Exemplo prático. ${module.everydayExample}"
                                )
                            }
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                        Text(
                            text = module.everydayExample,
                            style = MaterialTheme.typography.bodyLarge,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        OutlinedButton(
                            onClick = { step = 0 },
                            modifier = Modifier
                                .weight(1f)
                                .heightIn(min = 54.dp),
                            shape = RoundedCornerShape(16.dp)
                        ) {
                            Text("Anterior", style = MaterialTheme.typography.labelLarge)
                        }
                        Button(
                            onClick = { step = 2 },
                            modifier = Modifier
                                .weight(1.4f)
                                .heightIn(min = 54.dp)
                                .testTag("module_step_next_2"),
                            shape = RoundedCornerShape(16.dp)
                        ) {
                            Text("Responder perguntas", style = MaterialTheme.typography.labelLarge)
                        }
                    }
                }

                2 -> {
                    ConectaCard {
                        Text(
                            text = "Perguntas rápidas de fixação",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = "Sem pressa e sem perder pontos: toque na resposta que protege você.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }

                    module.quizQuestions.forEachIndexed { qIndex, quiz ->
                        val chosenIndex = selectedAnswers[quiz.id]
                        ConectaCard {
                            Text(
                                text = "Pergunta ${qIndex + 1} de ${module.quizQuestions.size}",
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.primary,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = quiz.question,
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Spacer(modifier = Modifier.height(10.dp))
                            SpeakAloudButton(
                                utteranceId = "${quiz.id}_tts",
                                activeUtteranceId = activeUtteranceId,
                                isSpeaking = isSpeaking,
                                labelIdle = "Ouvir pergunta",
                                onClick = {
                                    val fullText = buildString {
                                        append(quiz.question).append(". ")
                                        quiz.options.forEachIndexed { idx, opt ->
                                            append("Opção ${idx + 1}: $opt. ")
                                        }
                                    }
                                    onToggleSpeak("${quiz.id}_tts", fullText)
                                }
                            )
                            Spacer(modifier = Modifier.height(12.dp))

                            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                                quiz.options.forEachIndexed { optIndex, optionText ->
                                    val isSelected = chosenIndex == optIndex
                                    val isCorrect = optIndex == quiz.correctIndex
                                    val containerColor = when {
                                        chosenIndex == null -> MaterialTheme.colorScheme.surfaceVariant
                                        isSelected && isCorrect -> semantic.safeContainer
                                        isSelected && !isCorrect -> semantic.riskContainer
                                        isCorrect -> semantic.safeContainer.copy(alpha = 0.65f)
                                        else -> MaterialTheme.colorScheme.surfaceVariant
                                    }
                                    val borderColor = when {
                                        isSelected && isCorrect -> semantic.onSafeContainer
                                        isSelected && !isCorrect -> semantic.onRiskContainer
                                        else -> MaterialTheme.colorScheme.outline
                                    }

                                    Surface(
                                        onClick = { selectedAnswers[quiz.id] = optIndex },
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .heightIn(min = 54.dp)
                                            .testTag("quiz_${quiz.id}_opt_$optIndex"),
                                        shape = RoundedCornerShape(14.dp),
                                        color = containerColor,
                                        border = BorderStroke(
                                            width = if (isSelected || semantic.highContrast) 2.dp else 1.dp,
                                            color = borderColor
                                        )
                                    ) {
                                        Text(
                                            text = optionText,
                                            style = MaterialTheme.typography.bodyLarge,
                                            color = MaterialTheme.colorScheme.onSurface,
                                            modifier = Modifier.padding(14.dp)
                                        )
                                    }
                                }
                            }

                            if (chosenIndex != null) {
                                val isRight = chosenIndex == quiz.correctIndex
                                Spacer(modifier = Modifier.height(12.dp))
                                Surface(
                                    shape = RoundedCornerShape(14.dp),
                                    color = if (isRight) semantic.safeContainer else semantic.riskContainer,
                                    border = BorderStroke(
                                        1.5.dp,
                                        if (isRight) semantic.onSafeContainer else semantic.onRiskContainer
                                    )
                                ) {
                                    Column(modifier = Modifier.padding(14.dp)) {
                                        Text(
                                            text = if (isRight) "✓ Muito bem! Resposta segura." else "Vamos entender juntos:",
                                            style = MaterialTheme.typography.titleMedium,
                                            color = if (isRight) semantic.onSafeContainer else semantic.onRiskContainer
                                        )
                                        Spacer(modifier = Modifier.height(4.dp))
                                        Text(
                                            text = quiz.explanation,
                                            style = MaterialTheme.typography.bodyMedium,
                                            color = if (isRight) semantic.onSafeContainer else semantic.onRiskContainer
                                        )
                                    }
                                }
                            }
                        }
                    }

                    val allAnswered = module.quizQuestions.all { it.id in selectedAnswers }
                    Button(
                        onClick = {
                            onCompleteModule()
                            step = 3
                        },
                        enabled = allAnswered,
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(min = 58.dp)
                            .testTag("module_finish_button"),
                        shape = RoundedCornerShape(16.dp)
                    ) {
                        Text(
                            text = if (allAnswered) {
                                if (isAlreadyCompleted) "Concluir revisão do módulo" else "Concluir módulo (+50 pts)"
                            } else {
                                "Responda às perguntas acima para concluir"
                            },
                            style = MaterialTheme.typography.labelLarge
                        )
                    }
                }

                else -> {
                    ConectaCard(
                        containerColor = semantic.safeContainer,
                        borderColor = semantic.onSafeContainer
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Filled.EmojiEvents,
                                contentDescription = null,
                                tint = semantic.onSafeContainer,
                                modifier = Modifier.size(38.dp)
                            )
                            Spacer(modifier = Modifier.width(12.dp))
                            Text(
                                text = "Módulo concluído!",
                                style = MaterialTheme.typography.headlineSmall,
                                color = semantic.onSafeContainer
                            )
                        }
                        Spacer(modifier = Modifier.height(12.dp))
                        Text(
                            text = "Parabéns por concluir o Módulo ${module.number}: ${module.title}. Cada passo deixa você mais seguro e confiante ao usar o celular.",
                            style = MaterialTheme.typography.bodyLarge,
                            color = semantic.onSafeContainer
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = MaterialTheme.colorScheme.surface
                        ) {
                            Text(
                                text = if (isAlreadyCompleted) {
                                    "Módulo revisado com sucesso! (+20 pts pela lição e +50 pts pela conclusão já garantidos)"
                                } else {
                                    "Pontuação registrada: +20 pts pela lição e +50 pts pelo módulo!"
                                },
                                style = MaterialTheme.typography.labelLarge,
                                color = MaterialTheme.colorScheme.onSurface,
                                modifier = Modifier.padding(12.dp)
                            )
                        }
                    }

                    // Anti-false-sense-of-security reminder
                    ConectaCard(
                        containerColor = MaterialTheme.colorScheme.tertiaryContainer.copy(
                            alpha = if (semantic.highContrast) 1f else 0.75f
                        ),
                        borderColor = MaterialTheme.colorScheme.tertiary
                    ) {
                        Text(
                            text = "Lembrete importante: ninguém fica imune",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onTertiaryContainer
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = "Concluir lições ajuda você a perceber sinais de risco, mas os golpes mudam sempre. Diante de pressa, urgência ou pedidos incomuns (de banco, gov.br, benefícios, cuidadores ou familiares), mantenha a dúvida saudável, confira por um canal conhecido e use a Ajuda de Confiança.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onTertiaryContainer
                        )
                    }

                    if (hasNextModule) {
                        Button(
                            onClick = onOpenNextModule,
                            modifier = Modifier
                                .fillMaxWidth()
                                .heightIn(min = 56.dp)
                                .testTag("module_next_module_button"),
                            shape = RoundedCornerShape(16.dp),
                            contentPadding = PaddingValues(16.dp)
                        ) {
                            Text("Ir para o próximo módulo", style = MaterialTheme.typography.labelLarge)
                        }
                    }

                    OutlinedButton(
                        onClick = onOpenTrustedHelp,
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(min = 52.dp)
                            .testTag("module_trusted_help_button"),
                        shape = RoundedCornerShape(16.dp)
                    ) {
                        Text("Abrir Ajuda de Confiança", style = MaterialTheme.typography.labelLarge)
                    }

                    OutlinedButton(
                        onClick = onBackToList,
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(min = 54.dp)
                            .testTag("module_back_to_list_button"),
                        shape = RoundedCornerShape(16.dp)
                    ) {
                        Text("Voltar para todos os módulos", style = MaterialTheme.typography.labelLarge)
                    }
                }
            }

            Spacer(modifier = Modifier.height(8.dp))
        }
    }
}

private fun iconForModule(kind: ModuleIconKind): ImageVector {
    return when (kind) {
        ModuleIconKind.SHIELD -> Icons.Filled.Shield
        ModuleIconKind.CHAT -> Icons.Filled.ChatBubble
        ModuleIconKind.BANK -> Icons.Filled.AccountBalance
        ModuleIconKind.LINK -> Icons.Filled.LinkOff
        ModuleIconKind.LOCK -> Icons.Filled.Lock
        ModuleIconKind.PIX -> Icons.Filled.Payments
        ModuleIconKind.PRIVACY -> Icons.Filled.PrivacyTip
        ModuleIconKind.SUPPORT -> Icons.Filled.SupportAgent
        ModuleIconKind.VOICE_CALL -> Icons.Filled.PhoneInTalk
        ModuleIconKind.REMOTE_APP -> Icons.Filled.PhonelinkLock
        ModuleIconKind.RECEIPT -> Icons.AutoMirrored.Filled.ReceiptLong
        ModuleIconKind.BENEFIT -> Icons.Filled.Badge
        ModuleIconKind.PROFILE -> Icons.Filled.PersonSearch
        ModuleIconKind.SHOPPING -> Icons.Filled.ShoppingBag
    }
}
