package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.NotificationsActive
import androidx.compose.material.icons.filled.NotificationsNone
import androidx.compose.material.icons.filled.Stop
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.LessonRepositoryProvider
import com.example.data.db.LessonProgressEntity
import com.example.ui.theme.*

@Composable
fun AppTopBar(
    progressList: List<LessonProgressEntity>,
    isSpeaking: Boolean,
    onStopSpeaking: () -> Unit,
    dailyStreak: Int = 0,
    reminderEnabled: Boolean = true,
    onOpenDailyQuiz: () -> Unit = {},
    onOpenReminderSettings: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    val totalLessons = LessonRepositoryProvider.allLessons.size
    val sealedCount = progressList.count { it.isSealed }

    BoxWithConstraints(modifier = modifier.fillMaxWidth()) {
        val isWideTablet = maxWidth >= 760.dp

        Surface(
            color = NaturalPrimary,
            contentColor = Color.White,
            shape = RoundedCornerShape(20.dp),
            shadowElevation = 3.dp,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = if (isWideTablet) 20.dp else 14.dp, vertical = 8.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = if (isWideTablet) 10.dp else 12.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f, fill = false)) {
                        Text(
                            text = "新丝路 · 商务汉语",
                            fontFamily = FontFamily.Serif,
                            fontWeight = FontWeight.Bold,
                            fontSize = if (isWideTablet) 20.sp else 18.sp,
                            color = Color.White
                        )
                        Text(
                            text = "NEW SILK ROAD BUSINESS CHINESE",
                            fontSize = 9.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = NaturalPillActive,
                            letterSpacing = 0.8.sp
                        )
                    }

                    // On wide tablets, show the 10 lesson seals inline in the center!
                    if (isWideTablet) {
                        Row(
                            modifier = Modifier
                                .weight(1f)
                                .padding(horizontal = 24.dp),
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            LessonRepositoryProvider.allLessons.forEach { lesson ->
                                val isDone = progressList.find { it.lessonId == lesson.id }?.isSealed == true
                                Box(
                                    modifier = Modifier
                                        .weight(1f)
                                        .height(24.dp)
                                        .clip(RoundedCornerShape(8.dp))
                                        .background(if (isDone) NaturalPillActive else Color(0x22FFFFFF))
                                        .border(
                                            width = 1.dp,
                                            color = if (isDone) NaturalPrimarySoft else Color(0x33FFFFFF),
                                            shape = RoundedCornerShape(8.dp)
                                        ),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        text = if (isDone) "印" else lesson.id.replace("l", ""),
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = if (isDone) NaturalPrimaryDark else Color(0xDDFFFFFF)
                                    )
                                }
                            }
                        }
                    }

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        if (isSpeaking) {
                            IconButton(
                                onClick = onStopSpeaking,
                                modifier = Modifier.testTag("stop_speech_button")
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(34.dp)
                                        .clip(CircleShape)
                                        .background(NaturalAccentWarm),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Stop,
                                        contentDescription = "Stop Speech",
                                        tint = Color.White,
                                        modifier = Modifier.size(18.dp)
                                    )
                                }
                            }
                        }

                        // Daily Quick Quiz Pill Button (48.dp touch target via minimumInteractiveComponentSize / Surface)
                        Surface(
                            onClick = onOpenDailyQuiz,
                            color = NaturalPillActive,
                            shape = RoundedCornerShape(20.dp),
                            modifier = Modifier
                                .defaultMinSize(minHeight = 40.dp)
                                .testTag("topbar_daily_quiz_button")
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(4.dp),
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Bolt,
                                    contentDescription = "Daily Quick Quiz",
                                    tint = NaturalPrimaryDark,
                                    modifier = Modifier.size(15.dp)
                                )
                                Text(
                                    text = if (dailyStreak > 0) "每日速测 · ${dailyStreak}天" else "每日速测",
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = NaturalPrimaryDark
                                )
                            }
                        }

                        // Daily Notification Settings IconButton (full 48.dp target)
                        IconButton(
                            onClick = onOpenReminderSettings,
                            modifier = Modifier.testTag("topbar_reminder_settings_button")
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(34.dp)
                                    .clip(CircleShape)
                                    .background(NaturalPrimaryDark.copy(alpha = 0.45f)),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = if (reminderEnabled) Icons.Default.NotificationsActive else Icons.Default.NotificationsNone,
                                    contentDescription = "Daily Quiz Reminder Settings",
                                    tint = if (reminderEnabled) NaturalPillActive else Color.White.copy(alpha = 0.7f),
                                    modifier = Modifier.size(17.dp)
                                )
                            }
                        }

                        // Progress Tag with Natural Tones Pill
                        Surface(
                            color = NaturalPrimaryDark.copy(alpha = 0.45f),
                            shape = RoundedCornerShape(20.dp),
                            border = BorderStroke(1.dp, Color.White.copy(alpha = 0.2f))
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                                horizontalArrangement = Arrangement.spacedBy(5.dp)
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(18.dp)
                                        .clip(CircleShape)
                                        .background(if (sealedCount > 0) NaturalPillActive else Color(0x33FFFFFF)),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        text = "印",
                                        fontSize = 10.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = if (sealedCount > 0) NaturalPrimaryDark else Color.White
                                    )
                                }
                                Text(
                                    text = "$sealedCount/$totalLessons",
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color.White
                                )
                            }
                        }
                    }
                }

                if (!isWideTablet) {
                    Spacer(modifier = Modifier.height(8.dp))

                    // Mini seals row on phones/compact view
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        LessonRepositoryProvider.allLessons.forEach { lesson ->
                            val isDone = progressList.find { it.lessonId == lesson.id }?.isSealed == true
                            Box(
                                modifier = Modifier
                                    .weight(1f)
                                    .height(20.dp)
                                    .clip(RoundedCornerShape(6.dp))
                                    .background(if (isDone) NaturalPillActive else Color(0x22FFFFFF))
                                    .border(
                                        width = 1.dp,
                                        color = if (isDone) NaturalPrimarySoft else Color(0x33FFFFFF),
                                        shape = RoundedCornerShape(6.dp)
                                    ),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = if (isDone) "印" else lesson.id.replace("l", ""),
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = if (isDone) NaturalPrimaryDark else Color(0xCCFFFFFF)
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
