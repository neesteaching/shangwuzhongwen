package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.LessonRepositoryProvider
import com.example.data.PinyinHelper
import com.example.data.model.RevisionQuestion
import com.example.ui.theme.*
import com.example.ui.viewmodel.RevisionTestState

@Composable
fun RevisionTestScreen(
    state: RevisionTestState,
    onAnswer: (questionIndex: Int, optionIndex: Int) -> Unit,
    onSelectTest: (testId: String) -> Unit,
    onRestart: () -> Unit,
    onSpeak: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val cfg = LessonRepositoryProvider.revisionTests[state.testId]
    val total = state.questions.size
    val answeredCount = state.chosenAnswers.size
    val correctCount = state.questions.indices.count { idx ->
        state.chosenAnswers[idx] == state.questions[idx].answerIdx
    }

    val testTitle = if (state.testId == "daily") "每日商务速测" else cfg?.title ?: "阶段复习测试"
    val testSubtitle = if (state.testId == "daily") "Daily Quick Quiz · 5 Standalone Questions" else cfg?.subtitle ?: "Revision Quiz"

    val testOptions = listOf(
        "revFinal" to "全十课总复习",
        "rev1" to "第1-3课",
        "rev2" to "第4-6课",
        "rev3" to "第7-9课",
        "daily" to "每日速测"
    )

    BoxWithConstraints(modifier = modifier.fillMaxSize()) {
        val isWideTablet = maxWidth >= 840.dp

        if (isWideTablet) {
            // Optimized Two-Pane Tablet Layout (2304 x 1440 etc.)
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 20.dp, vertical = 14.dp),
                horizontalArrangement = Arrangement.spacedBy(20.dp)
            ) {
                // Left Sidebar: Score, Progress, & Test Switcher
                Column(
                    modifier = Modifier
                        .width(330.dp)
                        .fillMaxHeight(),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    RevisionHeaderCard(
                        title = testTitle,
                        subtitle = testSubtitle,
                        answeredCount = answeredCount,
                        total = total,
                        correctCount = correctCount,
                        onRestart = onRestart
                    )

                    Surface(
                        color = NaturalSurface,
                        shape = RoundedCornerShape(18.dp),
                        border = BorderStroke(1.dp, NaturalBorder),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(14.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Text(
                                text = "切换测试范围 · Quiz Mode",
                                fontWeight = FontWeight.Bold,
                                fontSize = 13.sp,
                                color = NaturalPrimary
                            )
                            testOptions.forEach { (id, label) ->
                                val selected = state.testId == id
                                Surface(
                                    color = if (selected) NaturalPillActive else NaturalBg,
                                    shape = RoundedCornerShape(12.dp),
                                    border = BorderStroke(
                                        1.dp,
                                        if (selected) NaturalPrimary else NaturalBorder
                                    ),
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clickable { onSelectTest(id) }
                                ) {
                                    Row(
                                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Text(
                                            text = label,
                                            fontSize = 13.sp,
                                            fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
                                            color = if (selected) NaturalPrimaryDark else NaturalTextPrimary
                                        )
                                        if (selected) {
                                            Icon(
                                                imageVector = Icons.Default.CheckCircle,
                                                contentDescription = null,
                                                tint = NaturalPrimary,
                                                modifier = Modifier.size(16.dp)
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }

                // Right Pane: Standalone Questions
                LazyColumn(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight(),
                    contentPadding = PaddingValues(bottom = 48.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    items(state.questions.size) { qi ->
                        RevisionQuestionCard(
                            index = qi,
                            question = state.questions[qi],
                            userChoice = state.chosenAnswers[qi],
                            onAnswer = { oi -> onAnswer(qi, oi) },
                            onSpeak = onSpeak
                        )
                    }
                }
            }
        } else {
            // Phone & Compact Layout
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 14.dp),
                contentPadding = PaddingValues(top = 10.dp, bottom = 48.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                item {
                    LazyRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        contentPadding = PaddingValues(vertical = 2.dp)
                    ) {
                        items(testOptions.size) { idx ->
                            val (id, label) = testOptions[idx]
                            val selected = state.testId == id
                            FilterChip(
                                selected = selected,
                                onClick = { onSelectTest(id) },
                                label = {
                                    Text(
                                        text = label,
                                        fontSize = 12.sp,
                                        fontWeight = FontWeight.Bold
                                    )
                                },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = NaturalPrimary,
                                    selectedLabelColor = Color.White
                                )
                            )
                        }
                    }
                }

                item {
                    RevisionHeaderCard(
                        title = testTitle,
                        subtitle = testSubtitle,
                        answeredCount = answeredCount,
                        total = total,
                        correctCount = correctCount,
                        onRestart = onRestart
                    )
                }

                items(state.questions.size) { qi ->
                    RevisionQuestionCard(
                        index = qi,
                        question = state.questions[qi],
                        userChoice = state.chosenAnswers[qi],
                        onAnswer = { oi -> onAnswer(qi, oi) },
                        onSpeak = onSpeak
                    )
                }
            }
        }
    }
}

@Composable
private fun RevisionHeaderCard(
    title: String,
    subtitle: String,
    answeredCount: Int,
    total: Int,
    correctCount: Int,
    onRestart: () -> Unit
) {
    Surface(
        color = NaturalContainer,
        shape = RoundedCornerShape(18.dp),
        border = BorderStroke(1.dp, NaturalBorder),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = title,
                fontFamily = FontFamily.Serif,
                fontWeight = FontWeight.Bold,
                fontSize = 19.sp,
                color = NaturalPrimaryDark
            )
            Text(
                text = subtitle,
                fontSize = 12.sp,
                color = NaturalTextSecondary
            )

            Spacer(modifier = Modifier.height(12.dp))

            LinearProgressIndicator(
                progress = { if (total > 0) answeredCount.toFloat() / total else 0f },
                color = NaturalPrimary,
                trackColor = NaturalSurface,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(6.dp)
            )

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(text = "进度 Progress", fontSize = 11.sp, color = NaturalTextSecondary)
                    Text(
                        text = "$answeredCount / $total",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = NaturalTextPrimary
                    )
                }

                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(text = "正确率 Accuracy", fontSize = 11.sp, color = NaturalTextSecondary)
                    Text(
                        text = if (answeredCount > 0) "${(correctCount.toFloat() / answeredCount * 100).toInt()}%" else "--",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = if (answeredCount > 0 && correctCount == answeredCount) NaturalPrimary else NaturalAccentWarm
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))
            Button(
                onClick = onRestart,
                colors = ButtonDefaults.buttonColors(containerColor = NaturalPrimary),
                modifier = Modifier
                    .height(40.dp)
                    .testTag("revision_retry_button")
            ) {
                Icon(Icons.Default.Refresh, contentDescription = null, modifier = Modifier.size(16.dp))
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = if (answeredCount == total && total > 0) "重新出题 · New Set" else "换一组题 · Shuffle",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

@Composable
fun RevisionQuestionCard(
    index: Int,
    question: RevisionQuestion,
    userChoice: Int?,
    onAnswer: (Int) -> Unit,
    onSpeak: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val isAnswered = userChoice != null
    val isUserCorrect = userChoice == question.answerIdx

    val kindLabel = when (question.kind) {
        "situation" -> "情境应对 · Situation"
        "cloze" -> "商务填空 · Context Cloze"
        "idiom" -> "成语俗语 · Idiom"
        "trade" -> "贸易实务 · Trade Term"
        "grammar" -> "语法辨析 · Grammar"
        "zh2en" -> "词义理解 · Vocab (ZH→EN)"
        "en2zh" -> "词汇表达 · Vocab (EN→ZH)"
        else -> "综合练习 · Practice"
    }

    Surface(
        color = NaturalSurface,
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(
            width = 1.dp,
            color = when {
                !isAnswered -> NaturalBorder
                isUserCorrect -> NaturalPrimary
                else -> NaturalAccentWarm
            }
        ),
        modifier = modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            // Top badge row
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(
                        color = NaturalContainer,
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Text(
                            text = kindLabel,
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold,
                            color = NaturalPrimaryDark,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                        )
                    }
                    if (question.lessonTag.isNotEmpty()) {
                        Surface(
                            color = NaturalSurfaceVariant,
                            shape = RoundedCornerShape(8.dp)
                        ) {
                            Text(
                                text = question.lessonTag,
                                fontSize = 10.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = NaturalTextSecondary,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                            )
                        }
                    }
                }

                val speakText = question.zhAudio ?: question.answerZh.takeIf { isAnswered && it.isNotBlank() }
                if (speakText != null) {
                    IconButton(onClick = { onSpeak(speakText) }) {
                        Icon(
                            imageVector = Icons.Default.VolumeUp,
                            contentDescription = "Listen",
                            tint = NaturalPrimary,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(6.dp))

            // Prompt
            Row(modifier = Modifier.fillMaxWidth()) {
                Text(
                    text = "${index + 1}. ",
                    fontWeight = FontWeight.Bold,
                    fontSize = 15.sp,
                    color = NaturalPrimary
                )
                Text(
                    text = question.prompt,
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 15.sp,
                    color = NaturalTextPrimary,
                    lineHeight = 22.sp,
                    modifier = Modifier.weight(1f)
                )
            }

            Spacer(modifier = Modifier.height(10.dp))

            // Options
            question.opts.forEachIndexed { oi, opt ->
                val isSelected = userChoice == oi
                val isCorrect = question.answerIdx == oi

                val bg = when {
                    !isAnswered -> NaturalBg
                    isCorrect -> NaturalCorrectBg
                    isSelected -> NaturalWrongBg
                    else -> NaturalBg
                }

                val border = when {
                    !isAnswered -> NaturalBorder
                    isCorrect -> NaturalPrimary
                    isSelected -> NaturalAccentWarm
                    else -> NaturalBorder
                }

                val optPy = question.optionPinyins.getOrNull(oi).orEmpty()

                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = bg,
                    border = BorderStroke(if (isAnswered && (isCorrect || isSelected)) 1.5.dp else 1.dp, border),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 3.dp)
                        .clickable(enabled = !isAnswered) { onAnswer(oi) }
                ) {
                    Column(modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = opt,
                                fontSize = 14.sp,
                                fontWeight = if (isAnswered && isCorrect) FontWeight.Bold else FontWeight.Medium,
                                color = NaturalTextPrimary,
                                modifier = Modifier.weight(1f)
                            )
                            if (isAnswered && isCorrect) {
                                Text(
                                    text = "✓",
                                    fontSize = 14.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = NaturalPrimary
                                )
                            } else if (isAnswered && isSelected) {
                                Text(
                                    text = "✕",
                                    fontSize = 14.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = NaturalAccentWarm
                                )
                            }
                        }

                        // Show option pinyin once answered if option is Chinese
                        if (isAnswered && optPy.isNotBlank()) {
                            Spacer(modifier = Modifier.height(2.dp))
                            Text(
                                text = optPy,
                                fontSize = 11.sp,
                                fontFamily = FontFamily.Serif,
                                color = NaturalPrimarySoft
                            )
                        }
                    }
                }
            }

            // Post-Answer Pinyin & Meaning Insight Banner
            AnimatedVisibility(visible = isAnswered) {
                val resolvedZh = question.answerZh.ifBlank {
                    question.opts.getOrNull(question.answerIdx) ?: ""
                }
                val resolvedPinyin = question.answerPinyin.ifBlank {
                    if (resolvedZh.any { it in '\u4E00'..'\u9FFF' }) PinyinHelper.getPinyin(resolvedZh) else ""
                }
                val resolvedMeaning = question.meaning

                Surface(
                    color = if (isUserCorrect) NaturalCorrectBg else NaturalContainer,
                    shape = RoundedCornerShape(12.dp),
                    border = BorderStroke(
                        1.dp,
                        if (isUserCorrect) NaturalPrimary.copy(alpha = 0.5f) else NaturalBorder
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 10.dp)
                ) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Icon(
                                    imageVector = if (isUserCorrect) Icons.Default.CheckCircle else Icons.Default.Info,
                                    contentDescription = null,
                                    tint = if (isUserCorrect) NaturalPrimary else NaturalAccentWarm,
                                    modifier = Modifier.size(16.dp)
                                )
                                Text(
                                    text = if (isUserCorrect) "回答正确 · Pinyin & Meaning" else "参考答案 · Pinyin & Meaning",
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = if (isUserCorrect) NaturalPrimaryDark else NaturalAccentWarm
                                )
                            }

                            if (resolvedZh.any { it in '\u4E00'..'\u9FFF' }) {
                                IconButton(onClick = { onSpeak(resolvedZh) }) {
                                    Icon(
                                        imageVector = Icons.Default.VolumeUp,
                                        contentDescription = "Speak Answer",
                                        tint = NaturalPrimary,
                                        modifier = Modifier.size(18.dp)
                                    )
                                }
                            }
                        }

                        if (resolvedZh.isNotBlank()) {
                            Text(
                                text = resolvedZh,
                                fontSize = 15.sp,
                                fontWeight = FontWeight.Bold,
                                color = NaturalTextPrimary
                            )
                        }
                        if (resolvedPinyin.isNotBlank()) {
                            Spacer(modifier = Modifier.height(2.dp))
                            Text(
                                text = resolvedPinyin,
                                fontSize = 13.sp,
                                fontFamily = FontFamily.Serif,
                                fontWeight = FontWeight.Medium,
                                color = NaturalPrimary
                            )
                        }
                        if (resolvedMeaning.isNotBlank()) {
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = resolvedMeaning,
                                fontSize = 12.sp,
                                color = NaturalTextSecondary,
                                lineHeight = 18.sp
                            )
                        }
                    }
                }
            }
        }
    }
}
