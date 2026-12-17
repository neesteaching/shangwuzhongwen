package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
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
import com.example.data.db.LineNoteEntity
import com.example.data.model.*
import com.example.ui.theme.*

@Composable
fun LessonScreen(
    lesson: Lesson,
    activeSubTab: String,
    onSubTabChanged: (String) -> Unit,
    pinyinVisible: Boolean,
    onTogglePinyin: () -> Unit,
    englishVisible: Boolean,
    onToggleEnglish: () -> Unit,
    fontScale: Float,
    onAdjustFontScale: (Float) -> Unit,
    notes: List<LineNoteEntity>,
    onSaveNote: (di: Int, li: Int, text: String) -> Unit,
    onDeleteNote: (key: String) -> Unit,
    onSpeak: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier.fillMaxSize()) {
        // Sub navigation tabs (Dialogue 1, Dialogue 2, Dialogue 3, Practice)
        ScrollableTabRow(
            selectedTabIndex = when {
                activeSubTab == "practice" -> lesson.dialogues.size
                activeSubTab.startsWith("dia") -> activeSubTab.replace("dia", "").toIntOrNull() ?: 0
                else -> 0
            },
            edgePadding = 12.dp,
            containerColor = NaturalSurface,
            contentColor = NaturalPrimary,
            divider = { HorizontalDivider(color = NaturalBorder) }
        ) {
            lesson.dialogues.forEachIndexed { di, _ ->
                val isSelected = activeSubTab == "dia$di"
                Tab(
                    selected = isSelected,
                    onClick = { onSubTabChanged("dia$di") },
                    text = {
                        Text(
                            text = "对话 ${di + 1} · Dialogue ${di + 1}",
                            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                            fontSize = 13.sp,
                            color = if (isSelected) NaturalPrimary else NaturalTextSecondary
                        )
                    }
                )
            }

            val isPracticeSelected = activeSubTab == "practice"
            Tab(
                selected = isPracticeSelected,
                onClick = { onSubTabChanged("practice") },
                text = {
                    Text(
                        text = "练习 · Practice",
                        fontWeight = if (isPracticeSelected) FontWeight.Bold else FontWeight.Medium,
                        fontSize = 13.sp,
                        color = if (isPracticeSelected) NaturalPrimary else NaturalTextSecondary
                    )
                }
            )
        }

        if (activeSubTab.startsWith("dia")) {
            val di = activeSubTab.replace("dia", "").toIntOrNull() ?: 0
            val dialogue = lesson.dialogues.getOrNull(di)

            if (dialogue != null) {
                DialogueView(
                    lesson = lesson,
                    di = di,
                    dialogue = dialogue,
                    pinyinVisible = pinyinVisible,
                    onTogglePinyin = onTogglePinyin,
                    englishVisible = englishVisible,
                    onToggleEnglish = onToggleEnglish,
                    fontScale = fontScale,
                    onAdjustFontScale = onAdjustFontScale,
                    notes = notes,
                    onSaveNote = onSaveNote,
                    onDeleteNote = onDeleteNote,
                    onSpeak = onSpeak
                )
            }
        }
    }
}

@Composable
fun DialogueView(
    lesson: Lesson,
    di: Int,
    dialogue: DialogueScene,
    pinyinVisible: Boolean,
    onTogglePinyin: () -> Unit,
    englishVisible: Boolean,
    onToggleEnglish: () -> Unit,
    fontScale: Float,
    onAdjustFontScale: (Float) -> Unit,
    notes: List<LineNoteEntity>,
    onSaveNote: (di: Int, li: Int, text: String) -> Unit,
    onDeleteNote: (key: String) -> Unit,
    onSpeak: (String) -> Unit
) {
    var expandedNoteIndex by remember { mutableStateOf<Int?>(null) }
    var noteInputText by remember { mutableStateOf("") }

    val vocabForScene = remember(lesson, di) {
        LessonRepositoryProvider.getVocabForDialogue(lesson, di)
    }

    val grammarForScene = remember(lesson, di) {
        LessonRepositoryProvider.getGrammarForDialogue(lesson, di)
    }

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val isWideTablet = maxWidth >= 820.dp

        if (isWideTablet) {
            // Tablet Split View: Dialogue on Left, Vocab & Grammar Supporting Pane on Right
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 16.dp, vertical = 10.dp),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // Left Pane: Controls + Dialogue Lines + Think It Through
                LazyColumn(
                    modifier = Modifier
                        .weight(1.1f)
                        .fillMaxHeight(),
                    contentPadding = PaddingValues(bottom = 40.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    item {
                        DialogueControlsBar(
                            dialogue = dialogue,
                            pinyinVisible = pinyinVisible,
                            onTogglePinyin = onTogglePinyin,
                            englishVisible = englishVisible,
                            onToggleEnglish = onToggleEnglish,
                            onAdjustFontScale = onAdjustFontScale,
                            onSpeak = onSpeak
                        )
                    }

                    item {
                        Text(
                            text = dialogue.scene,
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold,
                            color = NaturalWarmGold,
                            letterSpacing = 0.5.sp,
                            modifier = Modifier.padding(vertical = 2.dp)
                        )
                    }

                    items(dialogue.lines.size) { li ->
                        val line = dialogue.lines[li]
                        val lineKey = "${lesson.id}-$di-$li"
                        val savedNote = notes.find { it.lineKey == lineKey }
                        DialogueLineCard(
                            line = line,
                            lineKey = lineKey,
                            li = li,
                            savedNote = savedNote,
                            pinyinVisible = pinyinVisible,
                            englishVisible = englishVisible,
                            fontScale = fontScale,
                            isNoteExpanded = expandedNoteIndex == li,
                            noteInputText = noteInputText,
                            onNoteInputChanged = { noteInputText = it },
                            onToggleNoteExpand = {
                                if (expandedNoteIndex == li) {
                                    expandedNoteIndex = null
                                } else {
                                    expandedNoteIndex = li
                                    noteInputText = savedNote?.note ?: ""
                                }
                            },
                            onSaveNote = { text ->
                                onSaveNote(di, li, text)
                                expandedNoteIndex = null
                            },
                            onCancelNote = { expandedNoteIndex = null },
                            onDeleteNote = onDeleteNote,
                            onSpeak = onSpeak
                        )
                    }

                    if (dialogue.questions.isNotEmpty()) {
                        item {
                            ThinkItThroughCard(questions = dialogue.questions, onSpeak = onSpeak)
                        }
                    }
                }

                // Right Supporting Pane: Vocabulary Flashcards + Grammar + Incoterms
                LazyColumn(
                    modifier = Modifier
                        .weight(0.9f)
                        .fillMaxHeight(),
                    contentPadding = PaddingValues(bottom = 40.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    if (vocabForScene.isNotEmpty()) {
                        item {
                            Column {
                                Text(
                                    text = "📘 本对话生词 · Vocabulary",
                                    fontFamily = FontFamily.Serif,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 15.sp,
                                    color = NaturalPrimaryDark
                                )
                                Text(
                                    text = "点击卡片翻转查看释义 (Tap to flip)",
                                    fontSize = 11.sp,
                                    color = NaturalTextSecondary
                                )
                            }
                        }

                        item {
                            VocabGridBlock(vocabForScene = vocabForScene, onSpeak = onSpeak)
                        }
                    }

                    if (grammarForScene.isNotEmpty()) {
                        item {
                            Text(
                                text = "📖 本对话语法点 · Grammar",
                                fontFamily = FontFamily.Serif,
                                fontWeight = FontWeight.Bold,
                                fontSize = 15.sp,
                                color = NaturalPrimary,
                                modifier = Modifier.padding(top = 6.dp)
                            )
                        }

                        items(grammarForScene.size) { gi ->
                            GrammarCard(g = grammarForScene[gi], pinyinVisible = pinyinVisible, onSpeak = onSpeak)
                        }
                    }

                    if (lesson.incoterms != null && di == lesson.dialogues.size - 1) {
                        item {
                            IncotermsCard(incoterms = lesson.incoterms)
                        }
                    }
                }
            }
        } else {
            // Compact / Phone Single Column
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 14.dp),
                contentPadding = PaddingValues(top = 10.dp, bottom = 40.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                item {
                    DialogueControlsBar(
                        dialogue = dialogue,
                        pinyinVisible = pinyinVisible,
                        onTogglePinyin = onTogglePinyin,
                        englishVisible = englishVisible,
                        onToggleEnglish = onToggleEnglish,
                        onAdjustFontScale = onAdjustFontScale,
                        onSpeak = onSpeak
                    )
                }

                item {
                    Text(
                        text = dialogue.scene,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold,
                        color = NaturalWarmGold,
                        letterSpacing = 0.5.sp,
                        modifier = Modifier.padding(vertical = 2.dp)
                    )
                }

                items(dialogue.lines.size) { li ->
                    val line = dialogue.lines[li]
                    val lineKey = "${lesson.id}-$di-$li"
                    val savedNote = notes.find { it.lineKey == lineKey }
                    DialogueLineCard(
                        line = line,
                        lineKey = lineKey,
                        li = li,
                        savedNote = savedNote,
                        pinyinVisible = pinyinVisible,
                        englishVisible = englishVisible,
                        fontScale = fontScale,
                        isNoteExpanded = expandedNoteIndex == li,
                        noteInputText = noteInputText,
                        onNoteInputChanged = { noteInputText = it },
                        onToggleNoteExpand = {
                            if (expandedNoteIndex == li) {
                                expandedNoteIndex = null
                            } else {
                                expandedNoteIndex = li
                                noteInputText = savedNote?.note ?: ""
                            }
                        },
                        onSaveNote = { text ->
                            onSaveNote(di, li, text)
                            expandedNoteIndex = null
                        },
                        onCancelNote = { expandedNoteIndex = null },
                        onDeleteNote = onDeleteNote,
                        onSpeak = onSpeak
                    )
                }

                if (dialogue.questions.isNotEmpty()) {
                    item {
                        ThinkItThroughCard(questions = dialogue.questions, onSpeak = onSpeak)
                    }
                }

                if (vocabForScene.isNotEmpty()) {
                    item {
                        Column(modifier = Modifier.padding(top = 10.dp)) {
                            Text(
                                text = "📘 本对话生词 · Vocabulary",
                                fontFamily = FontFamily.Serif,
                                fontWeight = FontWeight.Bold,
                                fontSize = 15.sp,
                                color = NaturalPrimaryDark
                            )
                            Text(
                                text = "点击卡片翻转查看释义 (Tap to flip)",
                                fontSize = 11.sp,
                                color = NaturalTextSecondary
                            )
                        }
                    }

                    item {
                        VocabGridBlock(vocabForScene = vocabForScene, onSpeak = onSpeak)
                    }
                }

                if (grammarForScene.isNotEmpty()) {
                    item {
                        Text(
                            text = "📖 本对话语法点 · Grammar",
                            fontFamily = FontFamily.Serif,
                            fontWeight = FontWeight.Bold,
                            fontSize = 15.sp,
                            color = NaturalPrimary,
                            modifier = Modifier.padding(top = 12.dp)
                        )
                    }

                    items(grammarForScene.size) { gi ->
                        GrammarCard(g = grammarForScene[gi], pinyinVisible = pinyinVisible, onSpeak = onSpeak)
                    }
                }

                if (lesson.incoterms != null && di == lesson.dialogues.size - 1) {
                    item {
                        IncotermsCard(incoterms = lesson.incoterms)
                    }
                }
            }
        }
    }
}

@Composable
private fun DialogueControlsBar(
    dialogue: DialogueScene,
    pinyinVisible: Boolean,
    onTogglePinyin: () -> Unit,
    englishVisible: Boolean,
    onToggleEnglish: () -> Unit,
    onAdjustFontScale: (Float) -> Unit,
    onSpeak: (String) -> Unit
) {
    Surface(
        color = NaturalSurfaceVariant,
        shape = RoundedCornerShape(14.dp),
        border = BorderStroke(1.dp, NaturalBorder),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 10.dp, vertical = 6.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            FilledTonalButton(
                onClick = {
                    val fullText = dialogue.lines.joinToString("，") { "${it.sp}：${it.zh}" }
                    onSpeak(fullText)
                },
                colors = ButtonDefaults.filledTonalButtonColors(
                    containerColor = NaturalSurface,
                    contentColor = NaturalTextPrimary
                ),
                contentPadding = PaddingValues(horizontal = 10.dp, vertical = 4.dp),
                modifier = Modifier.height(36.dp)
            ) {
                Icon(Icons.Default.VolumeUp, contentDescription = null, modifier = Modifier.size(15.dp))
                Spacer(modifier = Modifier.width(4.dp))
                Text("朗读全文", fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
            }

            Row(
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                FilterChip(
                    selected = pinyinVisible,
                    onClick = onTogglePinyin,
                    label = { Text("拼音", fontSize = 11.sp, fontWeight = FontWeight.Bold) },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = NaturalPrimary,
                        selectedLabelColor = Color.White
                    ),
                    modifier = Modifier.height(32.dp)
                )

                FilterChip(
                    selected = englishVisible,
                    onClick = onToggleEnglish,
                    label = { Text("英文", fontSize = 11.sp, fontWeight = FontWeight.Bold) },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = NaturalPrimary,
                        selectedLabelColor = Color.White
                    ),
                    modifier = Modifier.height(32.dp)
                )

                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = NaturalSurface,
                    border = BorderStroke(1.dp, NaturalBorder)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.padding(horizontal = 4.dp)
                    ) {
                        TextButton(
                            onClick = { onAdjustFontScale(-0.1f) },
                            modifier = Modifier.defaultMinSize(minWidth = 32.dp, minHeight = 32.dp),
                            contentPadding = PaddingValues(horizontal = 6.dp, vertical = 0.dp)
                        ) {
                            Text("A-", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = NaturalTextPrimary)
                        }
                        TextButton(
                            onClick = { onAdjustFontScale(0.1f) },
                            modifier = Modifier.defaultMinSize(minWidth = 32.dp, minHeight = 32.dp),
                            contentPadding = PaddingValues(horizontal = 6.dp, vertical = 0.dp)
                        ) {
                            Text("A+", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = NaturalTextPrimary)
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun DialogueLineCard(
    line: DialogueLine,
    lineKey: String,
    li: Int,
    savedNote: LineNoteEntity?,
    pinyinVisible: Boolean,
    englishVisible: Boolean,
    fontScale: Float,
    isNoteExpanded: Boolean,
    noteInputText: String,
    onNoteInputChanged: (String) -> Unit,
    onToggleNoteExpand: () -> Unit,
    onSaveNote: (String) -> Unit,
    onCancelNote: () -> Unit,
    onDeleteNote: (String) -> Unit,
    onSpeak: (String) -> Unit
) {
    Surface(
        color = NaturalSurface,
        shape = RoundedCornerShape(14.dp),
        border = BorderStroke(1.dp, NaturalBorder),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.Top
            ) {
                Surface(
                    color = NaturalContainer,
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier.padding(top = 2.dp)
                ) {
                    Text(
                        text = line.sp,
                        fontWeight = FontWeight.Bold,
                        fontSize = (12 * fontScale).sp,
                        color = NaturalPrimaryDark,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                    )
                }

                Spacer(modifier = Modifier.width(10.dp))

                Column(modifier = Modifier.weight(1f)) {
                    if (pinyinVisible) {
                        val resolvedPinyin = remember(line.zh, line.pinyin) {
                            if (line.pinyin.isNotBlank() && !line.pinyin.contains("...")) {
                                line.pinyin
                            } else {
                                PinyinHelper.getPinyin(line.zh)
                            }
                        }
                        Text(
                            text = resolvedPinyin,
                            fontSize = (12 * fontScale).sp,
                            color = NaturalPrimarySoft,
                            fontFamily = FontFamily.Serif,
                            lineHeight = (17 * fontScale).sp
                        )
                    }

                    Text(
                        text = line.zh,
                        fontSize = (16 * fontScale).sp,
                        fontWeight = FontWeight.Medium,
                        color = NaturalTextPrimary,
                        lineHeight = (24 * fontScale).sp
                    )

                    if (englishVisible) {
                        Spacer(modifier = Modifier.height(3.dp))
                        Text(
                            text = line.en,
                            fontSize = (13 * fontScale).sp,
                            color = NaturalTextSecondary,
                            lineHeight = (18 * fontScale).sp
                        )
                    }

                    if (savedNote != null && savedNote.note.isNotBlank()) {
                        Spacer(modifier = Modifier.height(6.dp))
                        Surface(
                            color = NaturalContainer.copy(alpha = 0.7f),
                            shape = RoundedCornerShape(8.dp),
                            border = BorderStroke(1.dp, NaturalPrimarySoft.copy(alpha = 0.4f))
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "✎ ${savedNote.note}",
                                    fontSize = 12.sp,
                                    color = NaturalPrimaryDark,
                                    modifier = Modifier.weight(1f)
                                )
                                IconButton(onClick = { onDeleteNote(lineKey) }) {
                                    Icon(
                                        Icons.Default.Close,
                                        contentDescription = "Delete Note",
                                        tint = NaturalTextSecondary,
                                        modifier = Modifier.size(16.dp)
                                    )
                                }
                            }
                        }
                    }
                }

                Column(
                    verticalArrangement = Arrangement.spacedBy(2.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    IconButton(onClick = { onSpeak(line.zh) }) {
                        Box(
                            modifier = Modifier
                                .size(34.dp)
                                .clip(CircleShape)
                                .background(NaturalSurfaceVariant),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                Icons.Default.VolumeUp,
                                contentDescription = "Listen",
                                tint = NaturalPrimary,
                                modifier = Modifier.size(17.dp)
                            )
                        }
                    }

                    IconButton(onClick = onToggleNoteExpand) {
                        Box(
                            modifier = Modifier
                                .size(34.dp)
                                .clip(CircleShape)
                                .background(if (savedNote != null) NaturalPillActive else NaturalSurfaceVariant),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                Icons.Default.Edit,
                                contentDescription = "Add Note",
                                tint = if (savedNote != null) NaturalPrimaryDark else NaturalTextSecondary,
                                modifier = Modifier.size(16.dp)
                            )
                        }
                    }
                }
            }

            AnimatedVisibility(visible = isNoteExpanded) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 8.dp)
                        .background(NaturalContainer.copy(alpha = 0.45f), RoundedCornerShape(10.dp))
                        .border(1.dp, NaturalPrimarySoft.copy(alpha = 0.5f), RoundedCornerShape(10.dp))
                        .padding(10.dp)
                ) {
                    OutlinedTextField(
                        value = noteInputText,
                        onValueChange = onNoteInputChanged,
                        placeholder = { Text("在此输入本句重点笔记或助记提示…", fontSize = 12.sp) },
                        textStyle = LocalTextStyle.current.copy(fontSize = 13.sp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(min = 60.dp),
                        maxLines = 3
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.End,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        TextButton(onClick = onCancelNote) {
                            Text("取消", fontSize = 12.sp, color = NaturalTextSecondary)
                        }
                        Spacer(modifier = Modifier.width(6.dp))
                        Button(
                            onClick = { onSaveNote(noteInputText) },
                            colors = ButtonDefaults.buttonColors(containerColor = NaturalPrimary),
                            contentPadding = PaddingValues(horizontal = 14.dp)
                        ) {
                            Text("保存", fontSize = 12.sp)
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun ThinkItThroughCard(questions: List<String>, onSpeak: (String) -> Unit) {
    Surface(
        color = NaturalSurfaceVariant,
        shape = RoundedCornerShape(14.dp),
        border = BorderStroke(1.dp, NaturalBorder),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Text(
                text = "答一答 · Think it through",
                fontWeight = FontWeight.Bold,
                fontSize = 13.sp,
                color = NaturalWarmGold
            )
            Spacer(modifier = Modifier.height(8.dp))
            questions.forEachIndexed { qIndex, question ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 3.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "${qIndex + 1}. ",
                        fontWeight = FontWeight.Bold,
                        fontSize = 13.sp,
                        color = NaturalPrimary
                    )
                    Text(
                        text = question,
                        fontSize = 13.sp,
                        color = NaturalTextPrimary,
                        modifier = Modifier.weight(1f)
                    )
                    IconButton(onClick = { onSpeak(question) }) {
                        Icon(
                            Icons.Default.VolumeUp,
                            contentDescription = "Read question",
                            tint = NaturalTextSecondary,
                            modifier = Modifier.size(16.dp)
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun VocabGridBlock(vocabForScene: List<VocabWord>, onSpeak: (String) -> Unit) {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        vocabForScene.chunked(2).forEach { pair ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                pair.forEach { word ->
                    VocabFlipCard(
                        word = word,
                        onSpeak = onSpeak,
                        modifier = Modifier.weight(1f)
                    )
                }
                if (pair.size == 1) {
                    Spacer(modifier = Modifier.weight(1f))
                }
            }
        }
    }
}

@Composable
fun VocabFlipCard(
    word: VocabWord,
    onSpeak: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    var isFlipped by remember { mutableStateOf(false) }
    val resolvedPinyin = remember(word.zh, word.pinyin) {
        word.pinyin.ifEmpty { PinyinHelper.getPinyin(word.zh) }
    }

    Surface(
        color = if (isFlipped) NaturalPillActive.copy(alpha = 0.65f) else NaturalSurface,
        shape = RoundedCornerShape(14.dp),
        border = BorderStroke(1.dp, if (isFlipped) NaturalPrimary else NaturalBorder),
        modifier = modifier
            .heightIn(min = 90.dp)
            .clickable { isFlipped = !isFlipped }
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(10.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            if (!isFlipped) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = word.zh,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = NaturalTextPrimary,
                        modifier = Modifier.weight(1f)
                    )
                    IconButton(onClick = { onSpeak(word.zh) }) {
                        Icon(
                            Icons.Default.VolumeUp,
                            contentDescription = "Speak",
                            tint = NaturalPrimary,
                            modifier = Modifier.size(16.dp)
                        )
                    }
                }
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = resolvedPinyin,
                        fontSize = 11.sp,
                        color = NaturalPrimarySoft,
                        fontFamily = FontFamily.Serif
                    )
                    Text(
                        text = word.pos,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        color = NaturalWarmGold
                    )
                }
            } else {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp),
                    verticalArrangement = Arrangement.Center
                ) {
                    Text(
                        text = word.en,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = NaturalPrimaryDark,
                        lineHeight = 17.sp
                    )
                    Spacer(modifier = Modifier.height(3.dp))
                    Text(
                        text = "[${word.pos}] ${word.zh} · $resolvedPinyin",
                        fontSize = 11.sp,
                        color = NaturalTextSecondary
                    )
                }
            }
        }
    }
}

@Composable
fun GrammarCard(
    g: GrammarPoint,
    pinyinVisible: Boolean = true,
    onSpeak: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    var quickCheckAnswers by remember { mutableStateOf<Map<Int, Int>>(emptyMap()) }
    var isChecked by remember { mutableStateOf(false) }

    Surface(
        color = NaturalSurface,
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(1.dp, NaturalBorder),
        modifier = modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = g.title,
                fontWeight = FontWeight.Bold,
                fontSize = 15.sp,
                color = NaturalPrimary
            )

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = g.body,
                fontSize = 13.sp,
                color = NaturalTextPrimary,
                lineHeight = 20.sp
            )

            Spacer(modifier = Modifier.height(10.dp))

            // Examples with Pinyin!
            g.examples.forEach { ex ->
                val exPinyin = remember(ex.zh, ex.pinyin) {
                    ex.pinyin.ifEmpty { PinyinHelper.getPinyin(ex.zh) }
                }
                Surface(
                    color = NaturalBg,
                    shape = RoundedCornerShape(10.dp),
                    border = BorderStroke(1.dp, NaturalBorder),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(10.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            if (pinyinVisible) {
                                Text(
                                    text = exPinyin,
                                    fontSize = 11.sp,
                                    fontFamily = FontFamily.Serif,
                                    color = NaturalPrimarySoft
                                )
                            }
                            Text(
                                text = ex.zh,
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Medium,
                                color = NaturalTextPrimary
                            )
                            Text(
                                text = ex.en,
                                fontSize = 12.sp,
                                color = NaturalTextSecondary
                            )
                        }
                        IconButton(onClick = { onSpeak(ex.zh) }) {
                            Icon(
                                Icons.Default.VolumeUp,
                                contentDescription = "Speak Example",
                                tint = NaturalPrimary,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                    }
                }
            }

            if (g.practice.isNotEmpty()) {
                Spacer(modifier = Modifier.height(10.dp))
                HorizontalDivider(color = NaturalBorder, modifier = Modifier.padding(vertical = 6.dp))
                Text(
                    text = "快速小练 · Quick Check",
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    color = NaturalWarmGold,
                    letterSpacing = 0.5.sp
                )

                g.practice.forEachIndexed { pi, q ->
                    val userChoice = quickCheckAnswers[pi]
                    val isUserCorrect = userChoice == q.a
                    val correctOpt = q.opts.getOrNull(q.a) ?: ""

                    Column(modifier = Modifier.padding(top = 8.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "${pi + 1}. ${q.q}",
                                fontSize = 13.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = NaturalTextPrimary,
                                modifier = Modifier.weight(1f)
                            )
                            IconButton(onClick = { onSpeak(q.q.replace("___", correctOpt)) }) {
                                Icon(Icons.Default.VolumeUp, contentDescription = "Listen", tint = NaturalPrimary, modifier = Modifier.size(16.dp))
                            }
                        }

                        q.opts.forEachIndexed { oi, opt ->
                            val isSelected = userChoice == oi
                            val isCorrect = q.a == oi

                            val optBg = when {
                                !isChecked -> if (isSelected) NaturalPillActive else NaturalBg
                                isCorrect -> NaturalCorrectBg
                                isSelected -> NaturalWrongBg
                                else -> NaturalBg
                            }

                            val optBorder = when {
                                !isChecked -> if (isSelected) NaturalPrimary else NaturalBorder
                                isCorrect -> NaturalPrimary
                                isSelected -> NaturalAccentWarm
                                else -> NaturalBorder
                            }

                            Surface(
                                shape = RoundedCornerShape(10.dp),
                                color = optBg,
                                border = BorderStroke(1.dp, optBorder),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 2.dp)
                                    .clickable {
                                        if (!isChecked) {
                                            quickCheckAnswers = quickCheckAnswers + (pi to oi)
                                        }
                                    }
                            ) {
                                Text(
                                    text = opt,
                                    fontSize = 13.sp,
                                    color = NaturalTextPrimary,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp)
                                )
                            }
                        }

                        // Reveal Pinyin & Completed Sentence after Check!
                        AnimatedVisibility(visible = isChecked) {
                            val cleanPrompt = q.q
                                .replace(Regex("（[^）]*）"), "")
                                .replace(Regex("\\([^)]*\\)"), "")
                                .trim()
                            val completed = if (cleanPrompt.contains("___")) {
                                cleanPrompt.replace("___", correctOpt)
                            } else {
                                "$correctOpt — $cleanPrompt"
                            }
                            Surface(
                                color = if (isUserCorrect) NaturalCorrectBg else NaturalContainer,
                                shape = RoundedCornerShape(8.dp),
                                border = BorderStroke(1.dp, NaturalBorder),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(top = 4.dp)
                            ) {
                                Column(modifier = Modifier.padding(8.dp)) {
                                    Text(
                                        text = completed,
                                        fontSize = 13.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = NaturalPrimaryDark
                                    )
                                    Text(
                                        text = PinyinHelper.getPinyin(completed),
                                        fontSize = 11.sp,
                                        fontFamily = FontFamily.Serif,
                                        color = NaturalPrimary
                                    )
                                }
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))
                Button(
                    onClick = { isChecked = true },
                    colors = ButtonDefaults.buttonColors(containerColor = NaturalPrimary),
                    modifier = Modifier.height(36.dp),
                    contentPadding = PaddingValues(horizontal = 14.dp)
                ) {
                    Text("核对答案 Check", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}

@Composable
fun IncotermsCard(incoterms: List<Incoterm>, modifier: Modifier = Modifier) {
    Surface(
        color = NaturalSurfaceVariant,
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(1.dp, NaturalWarmGold.copy(alpha = 0.5f)),
        modifier = modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = "🌐 国际贸易术语 · International Trade Terms",
                fontWeight = FontWeight.Bold,
                fontSize = 14.sp,
                color = NaturalWarmGold
            )
            Spacer(modifier = Modifier.height(8.dp))

            incoterms.forEach { term ->
                Surface(
                    color = NaturalSurface,
                    shape = RoundedCornerShape(10.dp),
                    border = BorderStroke(1.dp, NaturalBorder),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 3.dp)
                ) {
                    Column(modifier = Modifier.padding(10.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(text = term.term, fontWeight = FontWeight.Bold, fontSize = 14.sp, color = NaturalPrimary)
                            Text(
                                text = "${term.zh} (${PinyinHelper.getPinyin(term.zh)})",
                                fontWeight = FontWeight.SemiBold,
                                fontSize = 12.sp,
                                color = NaturalTextPrimary
                            )
                        }
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(text = "交货点: ${term.deliver}", fontSize = 11.sp, color = NaturalTextSecondary)
                        Text(text = "风险划分: ${term.risk}", fontSize = 11.sp, color = NaturalTextSecondary)
                    }
                }
            }
        }
    }
}
