package com.example.ui.components

import android.Manifest
import android.os.Build
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.NotificationsActive
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.data.PinyinHelper
import com.example.data.model.RevisionQuestion
import com.example.service.DailyQuizNotificationHelper
import com.example.ui.theme.*

@Composable
fun DailyQuickQuizDialog(
    questions: List<RevisionQuestion>,
    answers: Map<Int, Int>,
    dailyStreak: Int,
    onSelectAnswer: (questionIndex: Int, optionIndex: Int) -> Unit,
    onRefreshQuiz: () -> Unit,
    onSpeak: (String) -> Unit,
    onDismiss: () -> Unit
) {
    var currentIndex by remember(questions) { mutableIntStateOf(0) }
    val safeIndex = currentIndex.coerceIn(0, (questions.size - 1).coerceAtLeast(0))
    val currentQ = questions.getOrNull(safeIndex)
    val chosenIdx = answers[safeIndex]
    val answeredCount = answers.size
    val correctCount = questions.indices.count { answers[it] == questions[it].answerIdx }
    val isFinished = questions.isNotEmpty() && answeredCount == questions.size

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Surface(
            color = NaturalBg,
            shape = RoundedCornerShape(24.dp),
            border = BorderStroke(1.dp, NaturalBorder),
            shadowElevation = 8.dp,
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth()
                .widthIn(max = 680.dp)
                .heightIn(max = 760.dp)
        ) {
            Column(
                modifier = Modifier
                    .padding(20.dp)
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // Header
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(38.dp)
                                .clip(CircleShape)
                                .background(NaturalPillActive),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.Bolt,
                                contentDescription = null,
                                tint = NaturalPrimaryDark,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                        Column {
                            Text(
                                text = "每日商务速测 · Daily Quick Quiz",
                                fontFamily = FontFamily.Serif,
                                fontWeight = FontWeight.Bold,
                                fontSize = 17.sp,
                                color = NaturalTextPrimary
                            )
                            Text(
                                text = if (dailyStreak > 0) "已连续打卡 $dailyStreak 天 · 答题即显拼音与词义"
                                else "每天 5 题独立商务实战 · 含拼音与词义解析",
                                fontSize = 11.sp,
                                color = NaturalTextSecondary
                            )
                        }
                    }

                    IconButton(
                        onClick = onDismiss,
                        modifier = Modifier.testTag("daily_quiz_close_button")
                    ) {
                        Icon(
                            imageVector = Icons.Default.Close,
                            contentDescription = "Close Daily Quiz",
                            tint = NaturalTextSecondary
                        )
                    }
                }

                // Step Dots
                if (questions.isNotEmpty()) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        questions.forEachIndexed { idx, q ->
                            val ans = answers[idx]
                            val dotColor = when {
                                ans == null && idx == safeIndex -> NaturalPrimary
                                ans == null -> NaturalBorder
                                ans == q.answerIdx -> NaturalPrimarySoft
                                else -> NaturalAccentWarm
                            }
                            Surface(
                                color = dotColor,
                                shape = RoundedCornerShape(8.dp),
                                modifier = Modifier
                                    .weight(1f)
                                    .height(if (idx == safeIndex) 10.dp else 7.dp)
                                    .clickable { currentIndex = idx }
                            ) {}
                        }
                        Text(
                            text = "${safeIndex + 1}/${questions.size}",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = NaturalPrimaryDark
                        )
                    }
                }

                if (currentQ != null) {
                    // Category & Lesson Badges
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        val badgeLabel = when (currentQ.kind) {
                            "situation" -> "💬 商务情景 · Situation"
                            "cloze" -> "✏️ 语境填空 · Cloze"
                            "idiom" -> "📜 商务习语 · Idiom"
                            "trade" -> "🌐 贸易术语 · Trade"
                            "grammar" -> "📐 语法辨析 · Grammar"
                            "en2zh" -> "译 汉英匹配"
                            else -> "📖 核心词汇 · Vocabulary"
                        }
                        Surface(
                            color = NaturalContainer,
                            shape = RoundedCornerShape(10.dp)
                        ) {
                            Text(
                                text = badgeLabel,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                color = NaturalPrimaryDark,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                            )
                        }

                        if (currentQ.lessonTag.isNotBlank()) {
                            Text(
                                text = currentQ.lessonTag,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = NaturalWarmGold
                            )
                        }
                    }

                    // Question Card
                    Surface(
                        color = NaturalSurface,
                        shape = RoundedCornerShape(18.dp),
                        border = BorderStroke(1.dp, NaturalBorder),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.Top
                            ) {
                                Text(
                                    text = currentQ.prompt,
                                    fontSize = 15.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    color = NaturalTextPrimary,
                                    lineHeight = 22.sp,
                                    modifier = Modifier.weight(1f)
                                )
                                if (currentQ.zhAudio != null) {
                                    IconButton(onClick = { onSpeak(currentQ.zhAudio) }) {
                                        Icon(
                                            Icons.Default.VolumeUp,
                                            contentDescription = "Listen",
                                            tint = NaturalPrimary
                                        )
                                    }
                                }
                            }

                            Spacer(modifier = Modifier.height(10.dp))

                            currentQ.opts.forEachIndexed { oi, opt ->
                                val isChosen = chosenIdx == oi
                                val isCorrectOpt = currentQ.answerIdx == oi
                                val isAnswered = chosenIdx != null

                                val bg = when {
                                    !isAnswered -> NaturalBg
                                    isCorrectOpt -> NaturalCorrectBg
                                    isChosen -> NaturalWrongBg
                                    else -> NaturalBg
                                }
                                val borderCol = when {
                                    !isAnswered -> NaturalBorder
                                    isCorrectOpt -> NaturalPrimary
                                    isChosen -> NaturalAccentWarm
                                    else -> NaturalBorder
                                }

                                Surface(
                                    color = bg,
                                    shape = RoundedCornerShape(12.dp),
                                    border = BorderStroke(if (isAnswered && (isCorrectOpt || isChosen)) 1.5.dp else 1.dp, borderCol),
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(vertical = 3.dp)
                                        .clickable(enabled = !isAnswered) {
                                            onSelectAnswer(safeIndex, oi)
                                        }
                                ) {
                                    Row(
                                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Text(
                                            text = "${'A' + oi}. ",
                                            fontWeight = FontWeight.Bold,
                                            fontSize = 13.sp,
                                            color = if (isAnswered && isCorrectOpt) NaturalPrimary else NaturalTextSecondary
                                        )
                                        Column(modifier = Modifier.weight(1f)) {
                                            Text(
                                                text = opt,
                                                fontSize = 14.sp,
                                                color = NaturalTextPrimary,
                                                fontWeight = if (isAnswered && isCorrectOpt) FontWeight.Bold else FontWeight.Normal
                                            )
                                            val optPy = currentQ.optionPinyins.getOrNull(oi)
                                            if (isAnswered && !optPy.isNullOrBlank()) {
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
                            }

                            // Post-answer Pinyin & Meaning Reveal
                            AnimatedVisibility(visible = chosenIdx != null) {
                                val resolvedAnswer = currentQ.answerZh.ifBlank {
                                    currentQ.opts.getOrNull(currentQ.answerIdx) ?: ""
                                }
                                val resolvedPinyin = currentQ.answerPinyin.ifBlank {
                                    PinyinHelper.getPinyin(resolvedAnswer)
                                }
                                val isRight = chosenIdx == currentQ.answerIdx

                                Surface(
                                    color = if (isRight) NaturalCorrectBg else NaturalContainer,
                                    shape = RoundedCornerShape(14.dp),
                                    border = BorderStroke(1.dp, if (isRight) NaturalPrimary.copy(alpha = 0.5f) else NaturalBorder),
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
                                                    imageVector = if (isRight) Icons.Default.CheckCircle else Icons.Default.Info,
                                                    contentDescription = null,
                                                    tint = if (isRight) NaturalPrimary else NaturalAccentWarm,
                                                    modifier = Modifier.size(16.dp)
                                                )
                                                Text(
                                                    text = if (isRight) "回答正确 · 拼音与词义" else "解析 · 拼音与词义",
                                                    fontSize = 12.sp,
                                                    fontWeight = FontWeight.Bold,
                                                    color = if (isRight) NaturalPrimaryDark else NaturalAccentWarm
                                                )
                                            }

                                            if (resolvedAnswer.isNotBlank()) {
                                                IconButton(onClick = { onSpeak(resolvedAnswer) }) {
                                                    Icon(
                                                        imageVector = Icons.Default.VolumeUp,
                                                        contentDescription = "Speak Answer",
                                                        tint = NaturalPrimary,
                                                        modifier = Modifier.size(18.dp)
                                                    )
                                                }
                                            }
                                        }

                                        if (resolvedAnswer.isNotBlank()) {
                                            Text(
                                                text = resolvedAnswer,
                                                fontSize = 15.sp,
                                                fontWeight = FontWeight.Bold,
                                                color = NaturalTextPrimary
                                            )
                                        }
                                        if (resolvedPinyin.isNotBlank()) {
                                            Text(
                                                text = "拼音: $resolvedPinyin",
                                                fontSize = 13.sp,
                                                fontFamily = FontFamily.Serif,
                                                color = NaturalPrimary,
                                                fontWeight = FontWeight.Medium
                                            )
                                        }
                                        if (currentQ.meaning.isNotBlank()) {
                                            Spacer(modifier = Modifier.height(4.dp))
                                            Text(
                                                text = "释义: ${currentQ.meaning}",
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

                // Completion Banner or Next/Prev Controls
                if (isFinished) {
                    Surface(
                        color = NaturalPillActive,
                        shape = RoundedCornerShape(16.dp),
                        border = BorderStroke(1.dp, NaturalPrimary),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(14.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                text = "🎉 今日速测完成！得分 $correctCount / ${questions.size}",
                                fontFamily = FontFamily.Serif,
                                fontWeight = FontWeight.Bold,
                                fontSize = 16.sp,
                                color = NaturalPrimaryDark
                            )
                            Text(
                                text = "连续学习打卡天数已更新为 ${dailyStreak.coerceAtLeast(1)} 天！",
                                fontSize = 12.sp,
                                color = NaturalPrimary
                            )
                        }
                    }
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    OutlinedButton(
                        onClick = onRefreshQuiz,
                        shape = RoundedCornerShape(12.dp),
                        border = BorderStroke(1.dp, NaturalBorder)
                    ) {
                        Icon(Icons.Default.Refresh, contentDescription = null, modifier = Modifier.size(16.dp), tint = NaturalPrimary)
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("换一组", fontSize = 12.sp, color = NaturalPrimary, fontWeight = FontWeight.Bold)
                    }

                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        if (safeIndex > 0) {
                            OutlinedButton(
                                onClick = { currentIndex = safeIndex - 1 },
                                shape = RoundedCornerShape(12.dp),
                                border = BorderStroke(1.dp, NaturalBorder)
                            ) {
                                Text("上一题", fontSize = 12.sp, color = NaturalTextPrimary)
                            }
                        }
                        if (safeIndex < questions.size - 1) {
                            Button(
                                onClick = { currentIndex = safeIndex + 1 },
                                colors = ButtonDefaults.buttonColors(containerColor = NaturalPrimary),
                                shape = RoundedCornerShape(12.dp)
                            ) {
                                Text("下一题", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                            }
                        } else {
                            Button(
                                onClick = onDismiss,
                                colors = ButtonDefaults.buttonColors(containerColor = NaturalPrimary),
                                shape = RoundedCornerShape(12.dp)
                            ) {
                                Text("完成 Done", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun DailyReminderSettingsDialog(
    enabled: Boolean,
    hour: Int,
    minute: Int,
    dailyStreak: Int,
    onSave: (enabled: Boolean, hour: Int, minute: Int) -> Unit,
    onSendTestNotification: () -> Unit,
    onDismiss: () -> Unit
) {
    val context = LocalContext.current
    var draftEnabled by remember(enabled) { mutableStateOf(enabled) }
    var draftHour by remember(hour) { mutableIntStateOf(hour) }
    var draftMinute by remember(minute) { mutableIntStateOf(minute) }
    var hasPermission by remember {
        mutableStateOf(DailyQuizNotificationHelper.hasNotificationPermission(context))
    }

    val permissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { granted ->
        hasPermission = granted
        if (granted && draftEnabled) {
            onSendTestNotification()
        }
    }

    val timePresets = listOf(
        8 to 0,
        9 to 0,
        12 to 30,
        20 to 0
    )

    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = NaturalBg,
        titleContentColor = NaturalTextPrimary,
        textContentColor = NaturalTextPrimary,
        icon = {
            Icon(
                imageVector = Icons.Default.NotificationsActive,
                contentDescription = null,
                tint = NaturalPrimary
            )
        },
        title = {
            Text(
                text = "每日速测通知设置 · Daily Reminder",
                fontFamily = FontFamily.Serif,
                fontWeight = FontWeight.Bold,
                fontSize = 18.sp
            )
        },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Text(
                    text = "每天定时推送一条商务汉语速测通知，点击通知即可弹窗作答并复习拼音与词义。（当前连续打卡：$dailyStreak 天）",
                    fontSize = 13.sp,
                    color = NaturalTextSecondary,
                    lineHeight = 19.sp
                )

                Surface(
                    color = NaturalSurface,
                    shape = RoundedCornerShape(14.dp),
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
                        Column {
                            Text("开启每日速测提醒", fontWeight = FontWeight.Bold, fontSize = 14.sp)
                            Text("Daily Quick Quiz Notification", fontSize = 11.sp, color = NaturalTextSecondary)
                        }
                        Switch(
                            checked = draftEnabled,
                            onCheckedChange = { checked ->
                                draftEnabled = checked
                                if (checked && Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU && !hasPermission) {
                                    permissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
                                }
                            },
                            colors = SwitchDefaults.colors(
                                checkedThumbColor = Color.White,
                                checkedTrackColor = NaturalPrimary
                            )
                        )
                    }
                }

                Text(
                    text = "选择提醒时间 · Reminder Time",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    color = NaturalPrimaryDark
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    timePresets.forEach { (h, m) ->
                        val selected = draftHour == h && draftMinute == m
                        val label = String.format("%02d:%02d", h, m)
                        Surface(
                            onClick = {
                                draftHour = h
                                draftMinute = m
                            },
                            color = if (selected) NaturalPillActive else NaturalSurface,
                            shape = RoundedCornerShape(12.dp),
                            border = BorderStroke(1.dp, if (selected) NaturalPrimary else NaturalBorder),
                            modifier = Modifier
                                .weight(1f)
                                .defaultMinSize(minHeight = 44.dp)
                        ) {
                            Box(contentAlignment = Alignment.Center, modifier = Modifier.padding(vertical = 8.dp)) {
                                Text(
                                    text = label,
                                    fontSize = 12.sp,
                                    fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
                                    color = if (selected) NaturalPrimaryDark else NaturalTextPrimary
                                )
                            }
                        }
                    }
                }

                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU && !hasPermission) {
                    Surface(
                        color = NaturalWrongBg,
                        shape = RoundedCornerShape(12.dp),
                        border = BorderStroke(1.dp, NaturalAccentWarm.copy(alpha = 0.4f)),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier.padding(10.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "尚未授予通知权限，无法弹出系统通知",
                                fontSize = 12.sp,
                                color = NaturalAccentWarm,
                                modifier = Modifier.weight(1f)
                            )
                            TextButton(
                                onClick = {
                                    permissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
                                }
                            ) {
                                Text("授权", fontWeight = FontWeight.Bold, color = NaturalAccentWarm)
                            }
                        }
                    }
                }

                OutlinedButton(
                    onClick = {
                        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU && !hasPermission) {
                            permissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
                        } else {
                            onSendTestNotification()
                        }
                    },
                    shape = RoundedCornerShape(12.dp),
                    border = BorderStroke(1.dp, NaturalPrimary),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("send_test_notification_button")
                ) {
                    Text(
                        text = "立即发送测试通知 · Test Notification Now",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        color = NaturalPrimary
                    )
                }
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    if (draftEnabled && Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU && !hasPermission) {
                        permissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
                    }
                    onSave(draftEnabled, draftHour, draftMinute)
                },
                colors = ButtonDefaults.buttonColors(containerColor = NaturalPrimary)
            ) {
                Text("保存 Save", fontWeight = FontWeight.Bold)
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("取消", color = NaturalTextSecondary)
            }
        }
    )
}
