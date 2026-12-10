package com.example

import com.example.data.EducationalContent
import com.example.model.ModuleCategory
import com.example.model.UserProgress
import com.example.model.levelForPoints
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class ConectaSeguroLogicTest {

    @Test
    fun educationalContent_hasFourteenModulesAndFiveChallenges() {
        val modules = EducationalContent.modules
        assertEquals(14, modules.size)
        assertEquals(14, modules.map { it.id }.toSet().size)
        assertEquals(8, modules.count { it.category == ModuleCategory.ESSENTIALS })
        assertEquals(6, modules.count { it.category == ModuleCategory.DAILY_SCAMS })

        modules.forEachIndexed { index, module ->
            assertEquals(index + 1, module.number)
            assertTrue(module.simpleExplanation.isNotBlank())
            assertTrue(module.everydayExample.isNotBlank())
            assertTrue(module.keyRule.isNotBlank())
            assertTrue(module.quizQuestions.size in 1..2)
            module.quizQuestions.forEach { q ->
                assertTrue(q.correctIndex in q.options.indices)
                assertTrue(q.explanation.isNotBlank())
            }
        }

        val challenges = EducationalContent.challenges
        assertEquals(5, challenges.size)
        assertEquals(5, challenges.map { it.id }.toSet().size)
        challenges.forEach { scenario ->
            assertTrue(scenario.options.any { it.isSafe })
            assertTrue(scenario.options.any { !it.isSafe })
            scenario.options.forEach { opt ->
                assertTrue(opt.whyScam.isNotBlank())
                assertTrue(opt.howToAct.isNotEmpty())
            }
        }
    }

    @Test
    fun levelProgression_matchesExactThresholds() {
        assertEquals("Aprendiz Digital", levelForPoints(0).name)
        assertEquals("Aprendiz Digital", levelForPoints(49).name)
        assertEquals("Explorador da Internet", levelForPoints(50).name)
        assertEquals("Explorador da Internet", levelForPoints(149).name)
        assertEquals("Detetive Digital", levelForPoints(150).name)
        assertEquals("Detetive Digital", levelForPoints(299).name)
        assertEquals("Protetor Digital", levelForPoints(300).name)
        assertEquals("Protetor Digital", levelForPoints(499).name)
        val maxLevel = levelForPoints(500)
        assertEquals("Guardião da Segurança", maxLevel.name)
        assertNull(maxLevel.nextLevelPoints)
    }

    @Test
    fun medals_unlockAccordingToProgressRules() {
        val emptyMedals = EducationalContent.buildMedals(UserProgress())
        assertEquals(6, emptyMedals.size)
        assertTrue(emptyMedals.none { it.unlocked })

        val step1Medals = EducationalContent.buildMedals(
            UserProgress(completedLessons = setOf("mod_1"))
        )
        assertTrue(step1Medals.first { it.title == "Primeiro Passo" }.unlocked)
        assertFalse(step1Medals.first { it.title == "Olho Vivo" }.unlocked)

        val olhoVivoMedals = EducationalContent.buildMedals(
            UserProgress(completedChallenges = setOf("chal_a"))
        )
        assertTrue(olhoVivoMedals.first { it.title == "Olho Vivo" }.unlocked)

        val partialModulesOnly = EducationalContent.buildMedals(
            UserProgress(
                completedLessons = EducationalContent.modules.take(8).map { it.id }.toSet(),
                completedModules = EducationalContent.modules.take(8).map { it.id }.toSet()
            )
        )
        assertFalse(partialModulesOnly.first { it.title == "Guardião Digital" }.unlocked)

        val allUnlocked = EducationalContent.buildMedals(
            UserProgress(
                completedLessons = EducationalContent.modules.map { it.id }.toSet(),
                completedModules = EducationalContent.modules.map { it.id }.toSet(),
                completedChallenges = EducationalContent.challenges.map { it.id }.toSet()
            )
        )
        assertTrue(allUnlocked.all { it.unlocked })
    }

    @Test
    fun trustedShareMessage_includesSelectedContext() {
        val msg = EducationalContent.buildTrustedShareMessage(
            topic = "Boleto ou cobrança indevida",
            askedUrgentMoneyOrCode = true,
            unknownSender = true,
            clickedLink = false
        )
        assertTrue(msg.contains("Boleto ou cobrança indevida"))
        assertTrue(msg.contains("Conecta Seguro"))
        assertTrue(msg.contains("dinheiro, Pix ou código"))
    }
}
