package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.NotificationsActive
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.LessonRepositoryProvider
import com.example.data.db.LessonProgressEntity
import com.example.data.model.Lesson
import com.example.ui.theme.*

@Composable
fun OverviewScreen(
    progressList: List<LessonProgressEntity>,
    onSelectLesson: (String) -> Unit,
    onStartFinalReview: () -> Unit,
    dailyStreak: Int = 0,
    reminderEnabled: Boolean = true,
    onStartDailyQuiz: () -> Unit = {},
    onOpenReminderSettings: () -> Unit = {},
    onStartRevisionTest: (String) -> Unit = { onStartFinalReview() },
    modifier: Modifier = Modifier
) {
    val totalLessons = LessonRepositoryProvider.allLessons.size
    val sealedCount = progressList.count { it.isSealed }

    BoxWithConstraints(modifier = modifier.fillMaxSize()) {
        val isWideTablet = maxWidth >= 820.dp
        val isMedium = maxWidth >= 600.dp

        if (isWideTablet) {
            // Optimized 2-pane landscape layout for 2304 x 1440 tablet display
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 24.dp, vertical = 10.dp),
                horizontalArrangement = Arrangement.spacedBy(20.dp)
            ) {
                // Left Pane: Hero, Daily Quick Quiz + Reminder, Study Tips
                LazyColumn(
                    modifier = Modifier
                        .weight(0.39f)
                        .fillMaxHeight(),
                    verticalArrangement = Arrangement.spacedBy(14.dp),
                    contentPadding = PaddingValues(bottom = 32.dp)
                ) {
                    item {
                        HeroProgressCard(sealedCount = sealedCount, totalLessons = totalLessons)
                    }
                    item {
                        DailyQuizPromoCard(
                            dailyStreak = dailyStreak,
                            reminderEnabled = reminderEnabled,
                            onStartDailyQuiz = onStartDailyQuiz,
                            onOpenReminderSettings = onOpenReminderSettings
                        )
                    }
                    item {
                        StudyTipsCard()
                    }
                }

                // Right Pane: 2-Column Lesson Directory + Stage & Final Reviews
                LazyColumn(
                    modifier = Modifier
                        .weight(0.61f)
                        .fillMaxHeight(),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    contentPadding = PaddingValues(bottom = 32.dp)
                ) {
                    item {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "十课核心概览 · Lesson Directory",
                                fontFamily = FontFamily.Serif,
                                fontWeight = FontWeight.Bold,
                                fontSize = 18.sp,
                                color = NaturalTextPrimary
                            )
                            Button(
                                onClick = onStartFinalReview,
                                colors = ButtonDefaults.buttonColors(containerColor = NaturalPrimary),
                                shape = RoundedCornerShape(14.dp),
                                modifier = Modifier.testTag("overview_final_review_button")
                            ) {
                                Icon(Icons.Default.Quiz, contentDescription = null, modifier = Modifier.size(16.dp))
                                Spacer(modifier = Modifier.width(6.dp))
                                Text("十课总复习 Final Review", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                            }
                        }
                    }

                    val lessonPairs = LessonRepositoryProvider.allLessons.withIndex().chunked(2)
                    items(lessonPairs.size) { rowIdx ->
                        val pair = lessonPairs[rowIdx]
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            pair.forEach { (index, lesson) ->
                                val isSealed = progressList.find { it.lessonId == lesson.id }?.isSealed == true
                                LessonDirectoryCard(
                                    index = index,
                                    lesson = lesson,
                                    isSealed = isSealed,
                                    onClick = { onSelectLesson(lesson.id) },
                                    modifier = Modifier.weight(1f)
                                )
                            }
                            if (pair.size == 1) {
                                Spacer(modifier = Modifier.weight(1f))
                            }
                        }
                    }

                    item {
                        Spacer(modifier = Modifier.height(4.dp))
                        StageReviewsRow(onSelectReview = onStartRevisionTest)
                    }
                }
            }
        } else {
            // Compact / Medium Phone & Portrait Layout
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = if (isMedium) 24.dp else 14.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp),
                contentPadding = PaddingValues(bottom = 32.dp, top = 8.dp)
            ) {
                item {
                    HeroProgressCard(sealedCount = sealedCount, totalLessons = totalLessons)
                }

                item {
                    DailyQuizPromoCard(
                        dailyStreak = dailyStreak,
                        reminderEnabled = reminderEnabled,
                        onStartDailyQuiz = onStartDailyQuiz,
                        onOpenReminderSettings = onOpenReminderSettings
                    )
                }

                item {
                    StageReviewsRow(onSelectReview = onStartRevisionTest)
                }

                item {
                    StudyTipsCard()
                }

                item {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 4.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "十课核心概览 · Lesson Directory",
                            fontFamily = FontFamily.Serif,
                            fontWeight = FontWeight.Bold,
                            fontSize = 16.sp,
                            color = NaturalTextPrimary
                        )
                        TextButton(
                            onClick = onStartFinalReview,
                            modifier = Modifier.testTag("overview_final_review_button")
                        ) {
                            Text("总复习 >", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = NaturalPrimary)
                        }
                    }
                }

                if (isMedium) {
                    val pairs = LessonRepositoryProvider.allLessons.withIndex().chunked(2)
                    items(pairs.size) { rowIdx ->
                        val pair = pairs[rowIdx]
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            pair.forEach { (index, lesson) ->
                                val isSealed = progressList.find { it.lessonId == lesson.id }?.isSealed == true
                                LessonDirectoryCard(
                                    index = index,
                                    lesson = lesson,
                                    isSealed = isSealed,
                                    onClick = { onSelectLesson(lesson.id) },
                                    modifier = Modifier.weight(1f)
                                )
                            }
                            if (pair.size == 1) {
                                Spacer(modifier = Modifier.weight(1f))
                            }
                        }
                    }
                } else {
                    items(LessonRepositoryProvider.allLessons.size) { index ->
                        val lesson = LessonRepositoryProvider.allLessons[index]
                        val isSealed = progressList.find { it.lessonId == lesson.id }?.isSealed == true
                        LessonDirectoryCard(
                            index = index,
                            lesson = lesson,
                            isSealed = isSealed,
                            onClick = { onSelectLesson(lesson.id) }
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun HeroProgressCard(
    sealedCount: Int,
    totalLessons: Int
) {
    Surface(
        color = NaturalContainer,
        shape = RoundedCornerShape(24.dp),
        border = BorderStroke(1.dp, NaturalBorder),
        shadowElevation = 0.dp,
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.padding(20.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(64.dp)
                    .clip(CircleShape)
                    .background(NaturalPrimary),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "丝",
                    fontFamily = FontFamily.Serif,
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            Surface(
                color = NaturalPrimary,
                shape = RoundedCornerShape(12.dp)
            ) {
                Text(
                    text = "BUSINESS CHINESE II",
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White,
                    letterSpacing = 1.sp,
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "新丝路 · 中级速成商务汉语",
                fontFamily = FontFamily.Serif,
                fontWeight = FontWeight.Bold,
                fontSize = 20.sp,
                color = NaturalTextPrimary,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = "涵盖商务全流程十课精要：参观工厂、主持会议、新产品推荐、商务报价、商定交货与付款方式、包装要求、独家代理、签订合同及索赔谈判。",
                fontSize = 12.sp,
                color = NaturalTextSecondary,
                lineHeight = 19.sp,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(14.dp))

            Surface(
                color = NaturalSurface,
                shape = RoundedCornerShape(18.dp),
                border = BorderStroke(1.dp, NaturalBorder),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 14.dp, vertical = 10.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(10.dp)
                                .clip(CircleShape)
                                .background(NaturalPrimary)
                        )
                        Text(
                            text = "通关印章 (Mastery)",
                            fontSize = 13.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = NaturalTextPrimary
                        )
                    }

                    Surface(
                        color = NaturalPillActive,
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text(
                            text = "$sealedCount / $totalLessons 印",
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold,
                            color = NaturalPrimaryDark,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun DailyQuizPromoCard(
    dailyStreak: Int,
    reminderEnabled: Boolean,
    onStartDailyQuiz: () -> Unit,
    onOpenReminderSettings: () -> Unit
) {
    Surface(
        color = NaturalSurface,
        shape = RoundedCornerShape(20.dp),
        border = BorderStroke(1.dp, NaturalPrimarySoft.copy(alpha = 0.5f)),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(34.dp)
                            .clip(CircleShape)
                            .background(NaturalPillActive),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.Bolt,
                            contentDescription = null,
                            tint = NaturalPrimaryDark,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                    Column {
                        Text(
                            text = "每日商务速测 · Daily Quick Quiz",
                            fontWeight = FontWeight.Bold,
                            fontSize = 14.sp,
                            color = NaturalTextPrimary
                        )
                        Text(
                            text = if (dailyStreak > 0) "已连续打卡 $dailyStreak 天 · 含拼音与释义解析"
                            else "每天 5 题独立商务实战 · 含拼音与词义精讲",
                            fontSize = 11.sp,
                            color = NaturalTextSecondary
                        )
                    }
                }

                IconButton(
                    onClick = onOpenReminderSettings,
                    modifier = Modifier.testTag("overview_reminder_button")
                ) {
                    Icon(
                        imageVector = Icons.Default.NotificationsActive,
                        contentDescription = "Daily Notification Reminder",
                        tint = if (reminderEnabled) NaturalPrimary else NaturalTextMuted,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Button(
                    onClick = onStartDailyQuiz,
                    colors = ButtonDefaults.buttonColors(containerColor = NaturalPrimary),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier
                        .weight(1f)
                        .testTag("overview_start_daily_quiz_button")
                ) {
                    Text("立即开始每日速测", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                }
                OutlinedButton(
                    onClick = onOpenReminderSettings,
                    shape = RoundedCornerShape(12.dp),
                    border = BorderStroke(1.dp, NaturalBorder)
                ) {
                    Text(
                        text = if (reminderEnabled) "通知已开启" else "设置提醒",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = NaturalPrimary
                    )
                }
            }
        }
    }
}

@Composable
private fun StageReviewsRow(onSelectReview: (String) -> Unit) {
    val items = listOf(
        Triple("rev1", "阶段一 (1–3课)", "参观与产品"),
        Triple("rev2", "阶段二 (4–6课)", "报价与支付"),
        Triple("rev3", "阶段三 (7–10课)", "代理与索赔"),
        Triple("revFinal", "全书总复习", "1–10课独立测试")
    )

    Surface(
        color = NaturalSurface,
        shape = RoundedCornerShape(18.dp),
        border = BorderStroke(1.dp, NaturalBorder),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Text(
                text = "专项阶段与总复习 · Reviews",
                fontWeight = FontWeight.Bold,
                fontSize = 14.sp,
                color = NaturalPrimary
            )
            Spacer(modifier = Modifier.height(10.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items.forEach { (id, title, sub) ->
                    val isFinal = id == "revFinal"
                    Surface(
                        onClick = { onSelectReview(id) },
                        color = if (isFinal) NaturalPillActive else NaturalSurfaceVariant,
                        shape = RoundedCornerShape(12.dp),
                        border = BorderStroke(1.dp, if (isFinal) NaturalPrimary else NaturalBorder),
                        modifier = Modifier
                            .weight(1f)
                            .defaultMinSize(minHeight = 56.dp)
                    ) {
                        Column(
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 10.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                text = title,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                color = if (isFinal) NaturalPrimaryDark else NaturalTextPrimary,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            Text(
                                text = sub,
                                fontSize = 10.sp,
                                color = NaturalTextSecondary,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun StudyTipsCard() {
    Surface(
        color = NaturalSurface,
        shape = RoundedCornerShape(18.dp),
        border = BorderStroke(1.dp, NaturalBorder),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = "🌿 学习指南 · Study Tips",
                fontWeight = FontWeight.Bold,
                fontSize = 14.sp,
                color = NaturalPrimary
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "🔊 点击任意朗读按钮收听标准普通话发音。\n" +
                        "📌 全十课完整拼音注音与英文翻译随时切换，答题后自动展示拼音与词义精讲。\n" +
                        "⚡ 每日速测弹窗提醒与十课独立综合测试助您稳步进阶。\n" +
                        "✅ 完成各课五项综合练习即获通关绿印！",
                fontSize = 12.sp,
                color = NaturalTextSecondary,
                lineHeight = 20.sp
            )
        }
    }
}

@Composable
private fun LessonDirectoryCard(
    index: Int,
    lesson: Lesson,
    isSealed: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        shape = RoundedCornerShape(16.dp),
        color = NaturalSurface,
        border = BorderStroke(1.dp, NaturalBorder),
        modifier = modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
    ) {
        Row(
            modifier = Modifier.padding(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(CircleShape)
                    .background(NaturalContainer),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "${index + 1}",
                    fontWeight = FontWeight.Bold,
                    fontSize = 15.sp,
                    color = NaturalPrimary
                )
            }

            Spacer(modifier = Modifier.width(12.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = lesson.zh,
                    fontFamily = FontFamily.Serif,
                    fontWeight = FontWeight.Bold,
                    fontSize = 15.sp,
                    color = NaturalTextPrimary,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = lesson.en,
                    fontSize = 11.sp,
                    color = NaturalPrimarySoft,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = lesson.intro,
                    fontSize = 11.sp,
                    color = NaturalTextSecondary,
                    lineHeight = 16.sp,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
            }

            Spacer(modifier = Modifier.width(6.dp))

            if (isSealed) {
                Box(
                    modifier = Modifier
                        .size(26.dp)
                        .clip(CircleShape)
                        .background(NaturalPrimary),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "印",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                }
            } else {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                    contentDescription = "Open Lesson",
                    tint = NaturalTextMuted,
                    modifier = Modifier.size(16.dp)
                )
            }
        }
    }
}
