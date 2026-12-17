package com.example

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performScrollTo
import com.example.data.LessonRepositoryProvider
import com.example.data.PinyinHelper
import com.example.data.RevisionQuestionBank
import com.example.ui.components.DailyQuickQuizDialog
import com.example.ui.screens.OverviewScreen
import com.example.ui.screens.RevisionTestScreen
import com.example.ui.theme.MyApplicationTheme
import com.example.ui.viewmodel.RevisionTestState
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class CurriculumValidationTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun all_lessons_and_bank_have_complete_pinyin() {
        val textsToCheck = mutableListOf<String>()

        LessonRepositoryProvider.allLessons.forEach { lesson ->
            textsToCheck += lesson.zh
            lesson.dialogues.forEach { scene ->
                scene.lines.forEach { line ->
                    textsToCheck += line.zh
                }
            }
            lesson.vocabGroups.forEach { group ->
                group.words.forEach { word ->
                    textsToCheck += word.zh
                }
            }
            lesson.grammar.forEach { g ->
                g.examples.forEach { ex ->
                    textsToCheck += ex.zh
                }
                g.practice.forEach { p ->
                    textsToCheck += p.q
                    textsToCheck.addAll(p.opts)
                }
            }
            lesson.mc.forEach { mc ->
                textsToCheck += mc.q
                textsToCheck.addAll(mc.opts)
            }
            lesson.builder.forEach { b ->
                textsToCheck += b.prompt
                textsToCheck.addAll(b.opts)
            }
            lesson.incoterms?.forEach { inc ->
                textsToCheck += inc.zh
            }
            textsToCheck += lesson.fillParagraph.text.replace(Regex("\\{\\d+\\}"), "")
            textsToCheck.addAll(lesson.fillParagraph.blanks)
        }

        RevisionQuestionBank.curatedItems.forEach { item ->
            textsToCheck += item.answerZh
            textsToCheck += item.prompt
            textsToCheck += item.correctOpt
            textsToCheck.addAll(item.distractors)
        }

        val missingChars = linkedSetOf<Char>()
        textsToCheck.forEach { raw ->
            val py = PinyinHelper.getPinyin(raw)
            py.forEach { ch ->
                if (ch in '\u4E00'..'\u9FFF') {
                    missingChars.add(ch)
                }
            }
        }

        assertTrue(
            "Found untranslated CJK characters in PinyinHelper (${missingChars.size}): ${missingChars.joinToString("")}",
            missingChars.isEmpty()
        )
    }

    @Test
    fun revision_questions_are_unique_standalone_and_have_pinyin_and_meaning() {
        listOf("rev1", "rev2", "rev3", "revFinal").forEach { testId ->
            val questions = LessonRepositoryProvider.generateRevisionQuestions(testId)
            assertTrue("Expected questions for $testId", questions.isNotEmpty())
            val kinds = questions.map { it.kind }.toSet()
            assertTrue("Expected diverse question kinds in $testId, got $kinds", kinds.size >= 3)

            questions.forEach { q ->
                assertEquals("Expected 4 options for '${q.prompt}'", 4, q.opts.size)
                assertEquals(
                    "Duplicate options in '${q.prompt}': ${q.opts}",
                    4,
                    q.opts.distinct().size
                )
                assertTrue("Invalid answerIdx in '${q.prompt}'", q.answerIdx in 0..3)
                assertTrue("Missing answerPinyin in '${q.prompt}'", q.answerPinyin.isNotBlank())
                assertTrue("Missing meaning in '${q.prompt}'", q.meaning.isNotBlank())
            }
        }

        val daily = LessonRepositoryProvider.generateDailyQuickQuiz(5)
        assertEquals(5, daily.size)
        daily.forEach { q ->
            assertEquals(4, q.opts.distinct().size)
            assertTrue(q.answerIdx in 0..3)
            assertTrue(q.answerPinyin.isNotBlank())
            assertTrue(q.meaning.isNotBlank())
        }
    }

    @Test
    @Config(qualifiers = "w1152dp-h720dp", sdk = [36])
    fun tablet_overview_renders() {
        composeTestRule.setContent {
            MyApplicationTheme {
                OverviewScreen(
                    progressList = emptyList(),
                    onSelectLesson = {},
                    onStartFinalReview = {},
                    dailyStreak = 3,
                    reminderEnabled = true
                )
            }
        }
        composeTestRule.onNodeWithText("十课核心概览 · Lesson Directory").assertIsDisplayed()
    }

    @Test
    @Config(qualifiers = "w1152dp-h720dp", sdk = [36])
    fun tablet_revision_screen_renders() {
        val dailyQuestions = LessonRepositoryProvider.generateDailyQuickQuiz(5)
        composeTestRule.setContent {
            MyApplicationTheme {
                RevisionTestScreen(
                    state = RevisionTestState(
                        testId = "revFinal",
                        questions = dailyQuestions,
                        chosenAnswers = mapOf(0 to dailyQuestions[0].answerIdx)
                    ),
                    onAnswer = { _, _ -> },
                    onSelectTest = {},
                    onRestart = {},
                    onSpeak = {}
                )
            }
        }
        composeTestRule.onNodeWithText("期末总复习").assertIsDisplayed()
        composeTestRule.onNodeWithText("回答正确 · Pinyin & Meaning").performScrollTo().assertIsDisplayed()
        composeTestRule.onNodeWithText(dailyQuestions[0].answerPinyin).performScrollTo().assertIsDisplayed()
    }

    @Test
    @Config(qualifiers = "w1152dp-h720dp", sdk = [36])
    fun daily_quiz_dialog_shows_pinyin_and_meaning_after_answer() {
        val dailyQuestions = LessonRepositoryProvider.generateDailyQuickQuiz(5)
        val firstQ = dailyQuestions.first()
        composeTestRule.setContent {
            MyApplicationTheme {
                DailyQuickQuizDialog(
                    questions = dailyQuestions,
                    answers = mapOf(0 to firstQ.answerIdx),
                    dailyStreak = 1,
                    onSelectAnswer = { _, _ -> },
                    onRefreshQuiz = {},
                    onSpeak = {},
                    onDismiss = {}
                )
            }
        }
        composeTestRule.onNodeWithText("回答正确 · 拼音与词义").performScrollTo().assertIsDisplayed()
        composeTestRule.onNodeWithText("拼音: ${firstQ.answerPinyin}").performScrollTo().assertIsDisplayed()
    }
}
