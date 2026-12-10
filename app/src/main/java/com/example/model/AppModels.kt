package com.example.model

enum class AppTab(val label: String) {
    HOME("Início"),
    LEARN("Aprender"),
    CHALLENGES("Desafios"),
    HELP("Ajuda"),
    ACHIEVEMENTS("Conquistas")
}

enum class FontScaleOption(val label: String, val multiplier: Float) {
    NORMAL("Normal", 1.0f),
    LARGE("Grande", 1.22f),
    EXTRA_LARGE("Extra Grande", 1.44f)
}

data class AccessibilitySettings(
    val fontScale: FontScaleOption = FontScaleOption.NORMAL,
    val highContrast: Boolean = false,
    val reduceAnimations: Boolean = false
)

data class LevelInfo(
    val name: String,
    val minPoints: Int,
    val nextLevelPoints: Int?,
    val nextLevelName: String?
)

fun levelForPoints(points: Int): LevelInfo {
    return when {
        points < 50 -> LevelInfo(
            name = "Aprendiz Digital",
            minPoints = 0,
            nextLevelPoints = 50,
            nextLevelName = "Explorador da Internet"
        )
        points < 150 -> LevelInfo(
            name = "Explorador da Internet",
            minPoints = 50,
            nextLevelPoints = 150,
            nextLevelName = "Detetive Digital"
        )
        points < 300 -> LevelInfo(
            name = "Detetive Digital",
            minPoints = 150,
            nextLevelPoints = 300,
            nextLevelName = "Protetor Digital"
        )
        points < 500 -> LevelInfo(
            name = "Protetor Digital",
            minPoints = 300,
            nextLevelPoints = 500,
            nextLevelName = "Guardião da Segurança"
        )
        else -> LevelInfo(
            name = "Guardião da Segurança",
            minPoints = 500,
            nextLevelPoints = null,
            nextLevelName = null
        )
    }
}

data class QuizQuestion(
    val id: String,
    val question: String,
    val options: List<String>,
    val correctIndex: Int,
    val explanation: String
)

enum class ModuleCategory(val label: String, val shortLabel: String) {
    ESSENTIALS("Módulos Essenciais (1 a 8)", "Essenciais (1–8)"),
    DAILY_SCAMS("Golpes Comuns no Dia a Dia (9 a 14)", "Dia a Dia (9–14)")
}

enum class ModuleIconKind {
    SHIELD,
    CHAT,
    BANK,
    LINK,
    LOCK,
    PIX,
    PRIVACY,
    SUPPORT,
    VOICE_CALL,
    REMOTE_APP,
    RECEIPT,
    BENEFIT,
    PROFILE,
    SHOPPING
}

data class LearningModule(
    val id: String,
    val number: Int,
    val category: ModuleCategory,
    val title: String,
    val subtitle: String,
    val iconKind: ModuleIconKind,
    val simpleExplanation: String,
    val everydayExample: String,
    val keyRule: String,
    val quizQuestions: List<QuizQuestion>
)

enum class SimulationType {
    WHATSAPP,
    SMS,
    PRIZE,
    PASSWORD,
    PIX
}

data class ChallengeOption(
    val id: String,
    val text: String,
    val isSafe: Boolean,
    val feedbackTitle: String,
    val whyScam: String,
    val howToAct: List<String>
)

data class ChallengeScenario(
    val id: String,
    val code: String,
    val title: String,
    val subtitle: String,
    val type: SimulationType,
    val senderLabel: String,
    val senderSubLabel: String,
    val simulatedHeadline: String,
    val simulatedBody: String,
    val simulatedExtra: String? = null,
    val simulatedFakeActionLabel: String? = null,
    val options: List<ChallengeOption>
)

data class Medal(
    val id: String,
    val title: String,
    val description: String,
    val requirementText: String,
    val unlocked: Boolean
)

data class UserProgress(
    val points: Int = 0,
    val completedLessons: Set<String> = emptySet(),
    val completedModules: Set<String> = emptySet(),
    val completedChallenges: Set<String> = emptySet(),
    val dailyMissionCompleted: Boolean = false
)
