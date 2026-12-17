package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.LessonRepositoryProvider
import com.example.data.PinyinHelper
import com.example.data.db.LessonProgressEntity
import com.example.data.model.Lesson
import com.example.ui.theme.*
import com.example.ui.viewmodel.DialoguePracticeState
import com.example.ui.viewmodel.MatchGameState

@Composable
fun PracticeScreen(
    lesson: Lesson,
    progress: LessonProgressEntity?,
    // Fill
    fillInputs: Map<Int, String>,
    fillChecked: Boolean,
    onFillInput: (Int, String) -> Unit,
    onCheckFill: () -> Unit,
    // MC
    mcSelections: Map<Int, Int>,
    mcChecked: Boolean,
    onSelectMC: (Int, Int) -> Unit,
    onCheckMC: () -> Unit,
    // Builder
    builderSelections: Map<Int, Int>,
    builderChecked: Boolean,
    onSelectBuilder: (Int, Int) -> Unit,
    onCheckBuilder: () -> Unit,
    // Match
    matchState: MatchGameState?,
    onInitMatch: (Boolean) -> Unit,
    onSelectMatchZh: (String) -> Unit,
    onSelectMatchEn: (String) -> Unit,
    // Dialogue Practice
    dpState: DialoguePracticeState?,
    onInitDp: (Boolean) -> Unit,
    onAddDpLine: (Int) -> Unit,
    onRemoveDpLine: (Int) -> Unit,
    onCheckDp: () -> Unit,
    // Speak
    onSpeak: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    LaunchedEffect(lesson.id) {
        onInitMatch(false)
        onInitDp(false)
    }

    val isSealed = progress?.isSealed == true

    BoxWithConstraints(modifier = modifier.fillMaxSize()) {
        val isWideTablet = maxWidth >= 840.dp

        if (isWideTablet) {
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 18.dp, vertical = 12.dp),
                horizontalArrangement = Arrangement.spacedBy(18.dp)
            ) {
                // Left Column: Fill + MC + Builder
                LazyColumn(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight(),
                    contentPadding = PaddingValues(bottom = 48.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    item {
                        SealBannerCard(isSealed = isSealed)
                    }
                    if (lesson.fillParagraph.blanks.isNotEmpty()) {
                        item {
                            PracticeFillSection(
                                lesson = lesson,
                                fillInputs = fillInputs,
                                fillChecked = fillChecked,
                                onFillInput = onFillInput,
                                onCheckFill = onCheckFill,
                                onSpeak = onSpeak
                            )
                        }
                    }
                    if (lesson.mc.isNotEmpty()) {
                        item {
                            PracticeMCSection(
                                lesson = lesson,
                                selections = mcSelections,
                                isChecked = mcChecked,
                                onSelect = onSelectMC,
                                onCheck = onCheckMC,
                                onSpeak = onSpeak
                            )
                        }
                    }
                    if (lesson.builder.isNotEmpty()) {
                        item {
                            PracticeBuilderSection(
                                lesson = lesson,
                                selections = builderSelections,
                                isChecked = builderChecked,
                                onSelect = onSelectBuilder,
                                onCheck = onCheckBuilder,
                                onSpeak = onSpeak
                            )
                        }
                    }
                }

                // Right Column: Vocab Match + Dialogue Reconstruction
                LazyColumn(
                    modifier = Modifier
                        .weight(0.95f)
                        .fillMaxHeight(),
                    contentPadding = PaddingValues(bottom = 48.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    if (matchState != null) {
                        item {
                            PracticeMatchSection(
                                lesson = lesson,
                                matchState = matchState,
                                onSelectZh = onSelectMatchZh,
                                onSelectEn = onSelectMatchEn,
                                onReset = { onInitMatch(true) }
                            )
                        }
                    }
                    if (dpState != null) {
                        item {
                            PracticeDpSection(
                                lesson = lesson,
                                dpState = dpState,
                                onAdd = onAddDpLine,
                                onRemove = onRemoveDpLine,
                                onCheck = onCheckDp,
                                onReset = { onInitDp(true) },
                                onSpeak = onSpeak
                            )
                        }
                    }
                }
            }
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 14.dp),
                contentPadding = PaddingValues(top = 10.dp, bottom = 48.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                item { SealBannerCard(isSealed = isSealed) }

                if (lesson.fillParagraph.blanks.isNotEmpty()) {
                    item {
                        PracticeFillSection(
                            lesson = lesson,
                            fillInputs = fillInputs,
                            fillChecked = fillChecked,
                            onFillInput = onFillInput,
                            onCheckFill = onCheckFill,
                            onSpeak = onSpeak
                        )
                    }
                }

                if (lesson.mc.isNotEmpty()) {
                    item {
                        PracticeMCSection(
                            lesson = lesson,
                            selections = mcSelections,
                            isChecked = mcChecked,
                            onSelect = onSelectMC,
                            onCheck = onCheckMC,
                            onSpeak = onSpeak
                        )
                    }
                }

                if (lesson.builder.isNotEmpty()) {
                    item {
                        PracticeBuilderSection(
                            lesson = lesson,
                            selections = builderSelections,
                            isChecked = builderChecked,
                            onSelect = onSelectBuilder,
                            onCheck = onCheckBuilder,
                            onSpeak = onSpeak
                        )
                    }
                }

                if (matchState != null) {
                    item {
                        PracticeMatchSection(
                            lesson = lesson,
                            matchState = matchState,
                            onSelectZh = onSelectMatchZh,
                            onSelectEn = onSelectMatchEn,
                            onReset = { onInitMatch(true) }
                        )
                    }
                }

                if (dpState != null) {
                    item {
                        PracticeDpSection(
                            lesson = lesson,
                            dpState = dpState,
                            onAdd = onAddDpLine,
                            onRemove = onRemoveDpLine,
                            onCheck = onCheckDp,
                            onReset = { onInitDp(true) },
                            onSpeak = onSpeak
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun SealBannerCard(isSealed: Boolean) {
    Surface(
        color = if (isSealed) NaturalContainer else NaturalSurfaceVariant,
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(1.dp, if (isSealed) NaturalPrimary else NaturalBorder),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.padding(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(46.dp)
                    .clip(CircleShape)
                    .background(if (isSealed) NaturalPrimary else NaturalPrimarySoft.copy(alpha = 0.35f)),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "印",
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
            }

            Spacer(modifier = Modifier.width(12.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = if (isSealed) "本课已通关 · Mastered!" else "通关练习 · Practice Suite",
                    fontFamily = FontFamily.Serif,
                    fontWeight = FontWeight.Bold,
                    fontSize = 15.sp,
                    color = if (isSealed) NaturalPrimaryDark else NaturalTextPrimary
                )
                Text(
                    text = "完成生词连线、阅读理解、句型强化与对话排序，即可斩获本课通关绿印！",
                    fontSize = 12.sp,
                    color = NaturalTextSecondary,
                    lineHeight = 17.sp
                )
            }
        }
    }
}

// 1. Fill in Blanks
@Composable
fun PracticeFillSection(
    lesson: Lesson,
    fillInputs: Map<Int, String>,
    fillChecked: Boolean,
    onFillInput: (Int, String) -> Unit,
    onCheckFill: () -> Unit,
    onSpeak: (String) -> Unit
) {
    Surface(
        color = NaturalSurface,
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(1.dp, NaturalBorder),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "一、段落填空 · Fill in the Blanks",
                    fontFamily = FontFamily.Serif,
                    fontWeight = FontWeight.Bold,
                    fontSize = 15.sp,
                    color = NaturalPrimary
                )
                IconButton(onClick = { onSpeak(lesson.fillParagraph.text.replace("___", "空白")) }) {
                    Icon(Icons.Default.VolumeUp, contentDescription = "Read Paragraph", tint = NaturalTextSecondary, modifier = Modifier.size(18.dp))
                }
            }

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = lesson.fillParagraph.text,
                fontSize = 14.sp,
                color = NaturalTextPrimary,
                lineHeight = 23.sp
            )

            Spacer(modifier = Modifier.height(10.dp))
            HorizontalDivider(color = NaturalBorder)
            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "请按顺序填入各处空白词汇：",
                fontSize = 12.sp,
                fontWeight = FontWeight.SemiBold,
                color = NaturalWarmGold
            )

            Spacer(modifier = Modifier.height(6.dp))

            lesson.fillParagraph.blanks.forEachIndexed { bi, correctWord ->
                val userText = fillInputs[bi] ?: ""
                val isCorrect = userText.trim() == correctWord

                val fieldBorder = when {
                    !fillChecked -> NaturalBorder
                    isCorrect -> NaturalPrimary
                    else -> NaturalAccentWarm
                }

                Column(modifier = Modifier.padding(vertical = 3.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "(${bi + 1})",
                            fontWeight = FontWeight.Bold,
                            fontSize = 12.sp,
                            color = NaturalTextSecondary,
                            modifier = Modifier.width(30.dp)
                        )

                        OutlinedTextField(
                            value = userText,
                            onValueChange = { onFillInput(bi, it) },
                            placeholder = { Text("词汇 ${bi + 1}", fontSize = 12.sp) },
                            textStyle = LocalTextStyle.current.copy(fontSize = 13.sp, fontWeight = FontWeight.Medium),
                            singleLine = true,
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = NaturalPrimary,
                                unfocusedBorderColor = fieldBorder
                            ),
                            modifier = Modifier
                                .weight(1f)
                                .height(48.dp)
                        )

                        if (fillChecked) {
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = if (isCorrect) "✓ ${PinyinHelper.getPinyin(correctWord)}" else "答案: $correctWord (${PinyinHelper.getPinyin(correctWord)})",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                color = if (isCorrect) NaturalPrimary else NaturalAccentWarm
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(10.dp))
            Button(
                onClick = onCheckFill,
                colors = ButtonDefaults.buttonColors(containerColor = NaturalPrimary),
                modifier = Modifier.height(40.dp)
            ) {
                Text("核对填空 Check", fontSize = 12.sp, fontWeight = FontWeight.Bold)
            }
        }
    }
}

// 2. MC Section
@Composable
fun PracticeMCSection(
    lesson: Lesson,
    selections: Map<Int, Int>,
    isChecked: Boolean,
    onSelect: (Int, Int) -> Unit,
    onCheck: () -> Unit,
    onSpeak: (String) -> Unit
) {
    Surface(
        color = NaturalSurface,
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(1.dp, NaturalBorder),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = "二、阅读理解 · Comprehension Questions",
                fontFamily = FontFamily.Serif,
                fontWeight = FontWeight.Bold,
                fontSize = 15.sp,
                color = NaturalPrimary
            )

            Spacer(modifier = Modifier.height(8.dp))

            lesson.mc.forEachIndexed { qi, q ->
                val userChoice = selections[qi]
                val isUserCorrect = userChoice == q.a
                val correctText = q.opts.getOrNull(q.a) ?: ""

                Column(modifier = Modifier.padding(vertical = 6.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "${qi + 1}. ${q.q}",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = NaturalTextPrimary,
                            modifier = Modifier.weight(1f)
                        )
                        IconButton(onClick = { onSpeak(q.q) }) {
                            Icon(Icons.Default.VolumeUp, contentDescription = "Read question", tint = NaturalPrimary, modifier = Modifier.size(18.dp))
                        }
                    }

                    q.opts.forEachIndexed { oi, opt ->
                        val isSelected = userChoice == oi
                        val isCorrect = q.a == oi

                        val bg = when {
                            !isChecked -> if (isSelected) NaturalPillActive else NaturalBg
                            isCorrect -> NaturalCorrectBg
                            isSelected -> NaturalWrongBg
                            else -> NaturalBg
                        }

                        val bColor = when {
                            !isChecked -> if (isSelected) NaturalPrimary else NaturalBorder
                            isCorrect -> NaturalPrimary
                            isSelected -> NaturalAccentWarm
                            else -> NaturalBorder
                        }

                        Surface(
                            shape = RoundedCornerShape(10.dp),
                            color = bg,
                            border = BorderStroke(1.dp, bColor),
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 2.dp)
                                .clickable {
                                    if (!isChecked) {
                                        onSelect(qi, oi)
                                    }
                                }
                        ) {
                            Text(
                                text = opt,
                                fontSize = 13.sp,
                                color = NaturalTextPrimary,
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 9.dp)
                            )
                        }
                    }

                    // Show Pinyin & Answer Insight after checking
                    AnimatedVisibility(visible = isChecked) {
                        val qPy = PinyinHelper.getPinyin(q.q)
                        val aPy = PinyinHelper.getPinyin(correctText)
                        Surface(
                            color = if (isUserCorrect) NaturalCorrectBg else NaturalContainer,
                            shape = RoundedCornerShape(10.dp),
                            border = BorderStroke(1.dp, NaturalBorder),
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(top = 6.dp)
                        ) {
                            Column(modifier = Modifier.padding(10.dp)) {
                                Text(
                                    text = if (isUserCorrect) "✓ 正确 · Pinyin & Answer" else "参考答案 · Pinyin & Answer",
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = if (isUserCorrect) NaturalPrimaryDark else NaturalAccentWarm
                                )
                                Spacer(modifier = Modifier.height(2.dp))
                                Text(
                                    text = "问题拼音：$qPy",
                                    fontSize = 11.sp,
                                    fontFamily = FontFamily.Serif,
                                    color = NaturalTextSecondary
                                )
                                Text(
                                    text = "答案：$correctText ($aPy)",
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    color = NaturalPrimaryDark
                                )
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(8.dp))
            Button(
                onClick = onCheck,
                colors = ButtonDefaults.buttonColors(containerColor = NaturalPrimary),
                modifier = Modifier.height(40.dp)
            ) {
                Text("核对选择题 Check", fontSize = 12.sp, fontWeight = FontWeight.Bold)
            }
        }
    }
}

// 3. Sentence Pattern Builder
@Composable
fun PracticeBuilderSection(
    lesson: Lesson,
    selections: Map<Int, Int>,
    isChecked: Boolean,
    onSelect: (Int, Int) -> Unit,
    onCheck: () -> Unit,
    onSpeak: (String) -> Unit
) {
    Surface(
        color = NaturalSurface,
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(1.dp, NaturalBorder),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = "三、句型强化 · Pattern Builder",
                fontFamily = FontFamily.Serif,
                fontWeight = FontWeight.Bold,
                fontSize = 15.sp,
                color = NaturalPrimary
            )

            Spacer(modifier = Modifier.height(8.dp))

            lesson.builder.forEachIndexed { qi, q ->
                val userChoice = selections[qi]
                val isUserCorrect = userChoice == q.a
                val correctWord = q.opts.getOrNull(q.a) ?: ""
                val fullSentence = q.prompt
                    .replace("___", correctWord)
                    .replace(Regex("（[^）]*）"), "")
                    .replace(Regex("\\([^)]*\\)"), "")
                    .trim()

                Column(modifier = Modifier.padding(vertical = 6.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "${qi + 1}. ${q.prompt}",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = NaturalTextPrimary,
                            modifier = Modifier.weight(1f)
                        )
                        IconButton(onClick = { onSpeak(fullSentence) }) {
                            Icon(Icons.Default.VolumeUp, contentDescription = "Speak sentence", tint = NaturalPrimary, modifier = Modifier.size(18.dp))
                        }
                    }

                    q.opts.forEachIndexed { oi, opt ->
                        val isSelected = userChoice == oi
                        val isCorrect = q.a == oi

                        val bg = when {
                            !isChecked -> if (isSelected) NaturalPillActive else NaturalBg
                            isCorrect -> NaturalCorrectBg
                            isSelected -> NaturalWrongBg
                            else -> NaturalBg
                        }

                        val bColor = when {
                            !isChecked -> if (isSelected) NaturalPrimary else NaturalBorder
                            isCorrect -> NaturalPrimary
                            isSelected -> NaturalAccentWarm
                            else -> NaturalBorder
                        }

                        Surface(
                            shape = RoundedCornerShape(10.dp),
                            color = bg,
                            border = BorderStroke(1.dp, bColor),
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 2.dp)
                                .clickable {
                                    if (!isChecked) {
                                        onSelect(qi, oi)
                                    }
                                }
                        ) {
                            Text(
                                text = opt,
                                fontSize = 13.sp,
                                color = NaturalTextPrimary,
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 9.dp)
                            )
                        }
                    }

                    // Show completed sentence + Pinyin + Meaning after checking
                    AnimatedVisibility(visible = isChecked) {
                        val vocabMatch = LessonRepositoryProvider.getAllVocab(lesson).find { it.zh == correctWord }
                        Surface(
                            color = if (isUserCorrect) NaturalCorrectBg else NaturalContainer,
                            shape = RoundedCornerShape(10.dp),
                            border = BorderStroke(1.dp, NaturalBorder),
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(top = 6.dp)
                        ) {
                            Column(modifier = Modifier.padding(10.dp)) {
                                Text(
                                    text = if (isUserCorrect) "✓ 正确 · Complete Sentence & Pinyin" else "参考答案 · Complete Sentence & Pinyin",
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = if (isUserCorrect) NaturalPrimaryDark else NaturalAccentWarm
                                )
                                Spacer(modifier = Modifier.height(2.dp))
                                Text(
                                    text = fullSentence,
                                    fontSize = 14.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = NaturalTextPrimary
                                )
                                Text(
                                    text = PinyinHelper.getPinyin(fullSentence),
                                    fontSize = 12.sp,
                                    fontFamily = FontFamily.Serif,
                                    color = NaturalPrimary
                                )
                                if (vocabMatch != null) {
                                    Spacer(modifier = Modifier.height(2.dp))
                                    Text(
                                        text = "${vocabMatch.zh} [${vocabMatch.pos}]: ${vocabMatch.en}",
                                        fontSize = 11.sp,
                                        color = NaturalTextSecondary
                                    )
                                }
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(8.dp))
            Button(
                onClick = onCheck,
                colors = ButtonDefaults.buttonColors(containerColor = NaturalPrimary),
                modifier = Modifier.height(40.dp)
            ) {
                Text("核对句型 Check", fontSize = 12.sp, fontWeight = FontWeight.Bold)
            }
        }
    }
}

// 4. Match Game
@Composable
fun PracticeMatchSection(
    lesson: Lesson,
    matchState: MatchGameState,
    onSelectZh: (String) -> Unit,
    onSelectEn: (String) -> Unit,
    onReset: () -> Unit
) {
    Surface(
        color = NaturalSurface,
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(1.dp, NaturalBorder),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "四、生词连线 · Vocabulary Match",
                    fontFamily = FontFamily.Serif,
                    fontWeight = FontWeight.Bold,
                    fontSize = 15.sp,
                    color = NaturalPrimaryDark
                )
                IconButton(onClick = onReset) {
                    Icon(Icons.Default.Refresh, contentDescription = "Reset Match", tint = NaturalTextSecondary, modifier = Modifier.size(18.dp))
                }
            }

            Text(
                text = "点击左侧中文词汇，再点击右侧对应的英文释义配对（配对成功自动显示拼音）：",
                fontSize = 12.sp,
                color = NaturalTextSecondary
            )

            Spacer(modifier = Modifier.height(10.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                // Left Column: Chinese
                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    matchState.zhWords.forEach { zh ->
                        val isMatched = matchState.matched.contains(zh)
                        val isSelected = matchState.selectedZh == zh

                        Surface(
                            shape = RoundedCornerShape(10.dp),
                            color = when {
                                isMatched -> NaturalCorrectBg
                                isSelected -> NaturalPillActive
                                else -> NaturalBg
                            },
                            border = BorderStroke(
                                1.dp,
                                when {
                                    isMatched -> NaturalPrimary
                                    isSelected -> NaturalPrimary
                                    else -> NaturalBorder
                                }
                            ),
                            modifier = Modifier
                                .fillMaxWidth()
                                .heightIn(min = 48.dp)
                                .clickable(enabled = !isMatched) { onSelectZh(zh) }
                        ) {
                            Column(
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.Center,
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 6.dp)
                            ) {
                                Text(
                                    text = zh,
                                    fontSize = 14.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = if (isMatched) NaturalPrimaryDark else NaturalTextPrimary
                                )
                                if (isMatched) {
                                    Text(
                                        text = PinyinHelper.getPinyin(zh),
                                        fontSize = 10.sp,
                                        fontFamily = FontFamily.Serif,
                                        color = NaturalPrimary
                                    )
                                }
                            }
                        }
                    }
                }

                // Right Column: English
                Column(
                    modifier = Modifier.weight(1.2f),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    matchState.enWords.forEach { (zh, en) ->
                        val isMatched = matchState.matched.contains(zh)

                        Surface(
                            shape = RoundedCornerShape(10.dp),
                            color = if (isMatched) NaturalCorrectBg else NaturalBg,
                            border = BorderStroke(
                                1.dp,
                                if (isMatched) NaturalPrimary else NaturalBorder
                            ),
                            modifier = Modifier
                                .fillMaxWidth()
                                .heightIn(min = 48.dp)
                                .clickable(enabled = !isMatched && matchState.selectedZh != null) { onSelectEn(zh) }
                        ) {
                            Box(
                                contentAlignment = Alignment.Center,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 6.dp)
                            ) {
                                Text(
                                    text = en,
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Medium,
                                    color = if (isMatched) NaturalPrimaryDark else NaturalTextPrimary,
                                    lineHeight = 15.sp
                                )
                            }
                        }
                    }
                }
            }

            if (matchState.isCompleted) {
                Spacer(modifier = Modifier.height(10.dp))
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Icon(Icons.Default.CheckCircle, contentDescription = null, tint = NaturalPrimary, modifier = Modifier.size(16.dp))
                    Text(
                        text = "生词连线全部配对完成！",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        color = NaturalPrimaryDark
                    )
                }
            }
        }
    }
}

// 5. Dialogue Reconstruction
@Composable
fun PracticeDpSection(
    lesson: Lesson,
    dpState: DialoguePracticeState,
    onAdd: (Int) -> Unit,
    onRemove: (Int) -> Unit,
    onCheck: () -> Unit,
    onReset: () -> Unit,
    onSpeak: (String) -> Unit
) {
    val scene = lesson.dialogues.firstOrNull() ?: return
    val count = minOf(scene.lines.size, 8)

    Surface(
        color = NaturalSurface,
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(1.dp, NaturalBorder),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "五、对话排序 · Dialogue Reconstruction",
                    fontFamily = FontFamily.Serif,
                    fontWeight = FontWeight.Bold,
                    fontSize = 15.sp,
                    color = NaturalPrimary
                )
                IconButton(onClick = onReset) {
                    Icon(Icons.Default.Refresh, contentDescription = "Reset", tint = NaturalTextSecondary, modifier = Modifier.size(18.dp))
                }
            }

            Text(
                text = "点击下方乱序语句，按正确对话次序排列（点击已选语句可撤回）：",
                fontSize = 12.sp,
                color = NaturalTextSecondary
            )

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = "我的排列顺序 (${dpState.userIndices.size} / $count)：",
                fontSize = 12.sp,
                fontWeight = FontWeight.SemiBold,
                color = NaturalWarmGold
            )

            Spacer(modifier = Modifier.height(6.dp))

            if (dpState.userIndices.isEmpty()) {
                Surface(
                    color = NaturalBg,
                    shape = RoundedCornerShape(10.dp),
                    border = BorderStroke(1.dp, NaturalBorder),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp)
                ) {
                    Text(
                        text = "暂无内容，请从下方乱序列表中点击选择",
                        fontSize = 12.sp,
                        color = NaturalTextSecondary,
                        modifier = Modifier.padding(12.dp)
                    )
                }
            } else {
                dpState.userIndices.forEachIndexed { pos, lineIdx ->
                    val line = scene.lines[lineIdx]
                    Surface(
                        color = if (dpState.isCompleted) NaturalCorrectBg else if (dpState.isError) NaturalWrongBg else NaturalBg,
                        shape = RoundedCornerShape(10.dp),
                        border = BorderStroke(
                            1.dp,
                            if (dpState.isCompleted) NaturalPrimary else if (dpState.isError) NaturalAccentWarm else NaturalBorder
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 2.dp)
                            .clickable { onRemove(pos) }
                    ) {
                        Column(modifier = Modifier.padding(10.dp)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text(
                                    text = "${pos + 1}.",
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 12.sp,
                                    color = NaturalPrimary,
                                    modifier = Modifier.width(24.dp)
                                )
                                Text(
                                    text = "${line.sp}: ${line.zh}",
                                    fontSize = 13.sp,
                                    color = NaturalTextPrimary,
                                    modifier = Modifier.weight(1f)
                                )
                            }
                            if (dpState.isCompleted) {
                                Spacer(modifier = Modifier.height(2.dp))
                                Text(
                                    text = PinyinHelper.getPinyin(line.zh),
                                    fontSize = 11.sp,
                                    fontFamily = FontFamily.Serif,
                                    color = NaturalPrimary,
                                    modifier = Modifier.padding(start = 24.dp)
                                )
                                Text(
                                    text = line.en,
                                    fontSize = 11.sp,
                                    color = NaturalTextSecondary,
                                    modifier = Modifier.padding(start = 24.dp)
                                )
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = "乱序备选语句：",
                fontSize = 12.sp,
                fontWeight = FontWeight.SemiBold,
                color = NaturalTextSecondary
            )

            Spacer(modifier = Modifier.height(6.dp))

            dpState.shuffledIndices.forEach { lineIdx ->
                val isUsed = dpState.userIndices.contains(lineIdx)
                val line = scene.lines[lineIdx]

                Surface(
                    color = if (isUsed) NaturalBg.copy(alpha = 0.5f) else NaturalSurfaceVariant,
                    shape = RoundedCornerShape(10.dp),
                    border = BorderStroke(1.dp, NaturalBorder),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 2.dp)
                        .clickable(enabled = !isUsed && !dpState.isCompleted) { onAdd(lineIdx) }
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "${line.sp}: ${line.zh}",
                            fontSize = 13.sp,
                            color = if (isUsed) NaturalTextMuted else NaturalTextPrimary,
                            modifier = Modifier.weight(1f)
                        )
                        IconButton(onClick = { onSpeak(line.zh) }) {
                            Icon(Icons.Default.VolumeUp, contentDescription = "Listen", tint = NaturalPrimary, modifier = Modifier.size(16.dp))
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(10.dp))
            Button(
                onClick = onCheck,
                enabled = dpState.userIndices.size == count && !dpState.isCompleted,
                colors = ButtonDefaults.buttonColors(containerColor = NaturalPrimary),
                modifier = Modifier.height(40.dp)
            ) {
                Text("核对对话排序 Check", fontSize = 12.sp, fontWeight = FontWeight.Bold)
            }
        }
    }
}
