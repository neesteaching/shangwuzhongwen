package com.example.ui

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.data.LessonRepositoryProvider
import com.example.ui.components.AppTopBar
import com.example.ui.components.DailyQuickQuizDialog
import com.example.ui.components.DailyReminderSettingsDialog
import com.example.ui.components.LessonNavCard
import com.example.ui.screens.*
import com.example.ui.theme.*
import com.example.ui.viewmodel.AppScreen
import com.example.ui.viewmodel.BizChineseViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainApp(
    viewModel: BizChineseViewModel,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val currentScreen by viewModel.currentScreen.collectAsStateWithLifecycle()
    val progressList by viewModel.progressList.collectAsStateWithLifecycle()
    val notesList by viewModel.notesList.collectAsStateWithLifecycle()
    val settings by viewModel.appSettings.collectAsStateWithLifecycle()
    val isSpeaking by viewModel.ttsManager.isSpeaking.collectAsStateWithLifecycle()

    val pinyinMap by viewModel.pinyinVisibility.collectAsStateWithLifecycle()
    val englishMap by viewModel.englishVisibility.collectAsStateWithLifecycle()

    // Exercise states
    val fillInputs by viewModel.fillInputs.collectAsStateWithLifecycle()
    val fillChecked by viewModel.fillChecked.collectAsStateWithLifecycle()
    val mcSelections by viewModel.mcSelections.collectAsStateWithLifecycle()
    val mcChecked by viewModel.mcChecked.collectAsStateWithLifecycle()
    val builderSelections by viewModel.builderSelections.collectAsStateWithLifecycle()
    val builderChecked by viewModel.builderChecked.collectAsStateWithLifecycle()
    val matchStates by viewModel.matchStates.collectAsStateWithLifecycle()
    val dpStates by viewModel.dpStates.collectAsStateWithLifecycle()

    val revisionState by viewModel.revisionState.collectAsStateWithLifecycle()
    val vocabSearchQuery by viewModel.vocabSearchQuery.collectAsStateWithLifecycle()
    val vocabLessonFilter by viewModel.vocabLessonFilter.collectAsStateWithLifecycle()

    // Daily Quick Quiz & Reminder Dialogs
    val showDailyQuizDialog by viewModel.showDailyQuizDialog.collectAsStateWithLifecycle()
    val dailyQuizQuestions by viewModel.dailyQuizQuestions.collectAsStateWithLifecycle()
    val dailyQuizAnswers by viewModel.dailyQuizAnswers.collectAsStateWithLifecycle()
    val showReminderDialog by viewModel.showReminderDialog.collectAsStateWithLifecycle()

    var showLessonDrawer by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        viewModel.toastMessage.collect { msg ->
            Toast.makeText(context, msg, Toast.LENGTH_SHORT).show()
        }
    }

    BoxWithConstraints(modifier = modifier.fillMaxSize()) {
        val isExpandedScreen = maxWidth >= 700.dp

        Scaffold(
            topBar = {
                AppTopBar(
                    progressList = progressList,
                    isSpeaking = isSpeaking,
                    onStopSpeaking = { viewModel.stopSpeaking() },
                    dailyStreak = settings.dailyStreak,
                    reminderEnabled = settings.dailyReminderEnabled,
                    onOpenDailyQuiz = { viewModel.openDailyQuiz() },
                    onOpenReminderSettings = { viewModel.openReminderSettings() }
                )
            },
            bottomBar = {
                if (!isExpandedScreen) {
                    NavigationBar(
                        containerColor = NaturalSurfaceVariant,
                        contentColor = NaturalTextPrimary,
                        tonalElevation = 2.dp
                    ) {
                        NavigationBarItem(
                            selected = currentScreen is AppScreen.Overview,
                            onClick = { viewModel.navigateTo(AppScreen.Overview) },
                            icon = { Icon(Icons.Default.Home, contentDescription = "Overview") },
                            label = { Text("概览", fontSize = 11.sp, fontWeight = FontWeight.Bold) },
                            colors = NavigationBarItemDefaults.colors(
                                selectedIconColor = NaturalPrimary,
                                selectedTextColor = NaturalPrimary,
                                unselectedIconColor = NaturalTextSecondary,
                                unselectedTextColor = NaturalTextSecondary,
                                indicatorColor = NaturalPillActive
                            )
                        )

                        NavigationBarItem(
                            selected = currentScreen is AppScreen.LessonDetail,
                            onClick = {
                                if (currentScreen is AppScreen.LessonDetail) {
                                    showLessonDrawer = true
                                } else {
                                    viewModel.navigateTo(AppScreen.LessonDetail("l1", "dia0"))
                                }
                            },
                            icon = { Icon(Icons.Default.MenuBook, contentDescription = "Lessons") },
                            label = {
                                Text(
                                    text = if (currentScreen is AppScreen.LessonDetail) {
                                        "第${(currentScreen as AppScreen.LessonDetail).lessonId.replace("l", "")}课 ▾"
                                    } else {
                                        "课程"
                                    },
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            },
                            colors = NavigationBarItemDefaults.colors(
                                selectedIconColor = NaturalPrimary,
                                selectedTextColor = NaturalPrimary,
                                unselectedIconColor = NaturalTextSecondary,
                                unselectedTextColor = NaturalTextSecondary,
                                indicatorColor = NaturalPillActive
                            )
                        )

                        NavigationBarItem(
                            selected = currentScreen is AppScreen.VocabBank,
                            onClick = { viewModel.navigateTo(AppScreen.VocabBank) },
                            icon = { Icon(Icons.Default.Translate, contentDescription = "Vocab") },
                            label = { Text("词库", fontSize = 11.sp, fontWeight = FontWeight.Bold) },
                            colors = NavigationBarItemDefaults.colors(
                                selectedIconColor = NaturalPrimary,
                                selectedTextColor = NaturalPrimary,
                                unselectedIconColor = NaturalTextSecondary,
                                unselectedTextColor = NaturalTextSecondary,
                                indicatorColor = NaturalPillActive
                            )
                        )

                        NavigationBarItem(
                            selected = currentScreen is AppScreen.GrammarBank,
                            onClick = { viewModel.navigateTo(AppScreen.GrammarBank) },
                            icon = { Icon(Icons.Default.FormatListBulleted, contentDescription = "Grammar") },
                            label = { Text("语法", fontSize = 11.sp, fontWeight = FontWeight.Bold) },
                            colors = NavigationBarItemDefaults.colors(
                                selectedIconColor = NaturalPrimary,
                                selectedTextColor = NaturalPrimary,
                                unselectedIconColor = NaturalTextSecondary,
                                unselectedTextColor = NaturalTextSecondary,
                                indicatorColor = NaturalPillActive
                            )
                        )

                        NavigationBarItem(
                            selected = currentScreen is AppScreen.Notes,
                            onClick = { viewModel.navigateTo(AppScreen.Notes) },
                            icon = { Icon(Icons.Default.EditNote, contentDescription = "Notes") },
                            label = { Text("笔记", fontSize = 11.sp, fontWeight = FontWeight.Bold) },
                            colors = NavigationBarItemDefaults.colors(
                                selectedIconColor = NaturalPrimary,
                                selectedTextColor = NaturalPrimary,
                                unselectedIconColor = NaturalTextSecondary,
                                unselectedTextColor = NaturalTextSecondary,
                                indicatorColor = NaturalPillActive
                            )
                        )

                        NavigationBarItem(
                            selected = currentScreen is AppScreen.Revision,
                            onClick = { viewModel.navigateTo(AppScreen.Revision("revFinal")) },
                            icon = { Icon(Icons.Default.Quiz, contentDescription = "Review") },
                            label = { Text("测试", fontSize = 11.sp, fontWeight = FontWeight.Bold) },
                            colors = NavigationBarItemDefaults.colors(
                                selectedIconColor = NaturalPrimary,
                                selectedTextColor = NaturalPrimary,
                                unselectedIconColor = NaturalTextSecondary,
                                unselectedTextColor = NaturalTextSecondary,
                                indicatorColor = NaturalPillActive
                            )
                        )
                    }
                }
            },
            containerColor = MaterialTheme.colorScheme.background
        ) { paddingValues ->
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
            ) {
                // Wide-screen Navigation Rail (optimized for 2304 x 1440 tablet)
                if (isExpandedScreen) {
                    val railColors = NavigationRailItemDefaults.colors(
                        selectedIconColor = NaturalPrimary,
                        selectedTextColor = NaturalPrimary,
                        unselectedIconColor = NaturalTextSecondary,
                        unselectedTextColor = NaturalTextSecondary,
                        indicatorColor = NaturalPillActive
                    )

                    NavigationRail(
                        containerColor = NaturalSurfaceVariant,
                        contentColor = NaturalTextPrimary,
                        modifier = Modifier.fillMaxHeight()
                    ) {
                        Spacer(modifier = Modifier.height(8.dp))
                        NavigationRailItem(
                            selected = currentScreen is AppScreen.Overview,
                            onClick = { viewModel.navigateTo(AppScreen.Overview) },
                            icon = { Icon(Icons.Default.Home, contentDescription = "Overview") },
                            label = { Text("概览", fontSize = 11.sp, fontWeight = FontWeight.Bold) },
                            colors = railColors
                        )

                        NavigationRailItem(
                            selected = currentScreen is AppScreen.LessonDetail,
                            onClick = { viewModel.navigateTo(AppScreen.LessonDetail("l1", "dia0")) },
                            icon = { Icon(Icons.Default.MenuBook, contentDescription = "Lessons") },
                            label = { Text("课程", fontSize = 11.sp, fontWeight = FontWeight.Bold) },
                            colors = railColors
                        )

                        NavigationRailItem(
                            selected = currentScreen is AppScreen.VocabBank,
                            onClick = { viewModel.navigateTo(AppScreen.VocabBank) },
                            icon = { Icon(Icons.Default.Translate, contentDescription = "Vocab") },
                            label = { Text("词库", fontSize = 11.sp, fontWeight = FontWeight.Bold) },
                            colors = railColors
                        )

                        NavigationRailItem(
                            selected = currentScreen is AppScreen.GrammarBank,
                            onClick = { viewModel.navigateTo(AppScreen.GrammarBank) },
                            icon = { Icon(Icons.Default.FormatListBulleted, contentDescription = "Grammar") },
                            label = { Text("语法", fontSize = 11.sp, fontWeight = FontWeight.Bold) },
                            colors = railColors
                        )

                        NavigationRailItem(
                            selected = currentScreen is AppScreen.Notes,
                            onClick = { viewModel.navigateTo(AppScreen.Notes) },
                            icon = { Icon(Icons.Default.EditNote, contentDescription = "Notes") },
                            label = { Text("笔记", fontSize = 11.sp, fontWeight = FontWeight.Bold) },
                            colors = railColors
                        )

                        NavigationRailItem(
                            selected = currentScreen is AppScreen.Revision,
                            onClick = { viewModel.navigateTo(AppScreen.Revision("revFinal")) },
                            icon = { Icon(Icons.Default.Quiz, contentDescription = "Review") },
                            label = { Text("测试", fontSize = 11.sp, fontWeight = FontWeight.Bold) },
                            colors = railColors
                        )

                        Spacer(modifier = Modifier.weight(1f))

                        NavigationRailItem(
                            selected = showDailyQuizDialog,
                            onClick = { viewModel.openDailyQuiz() },
                            icon = { Icon(Icons.Default.Bolt, contentDescription = "Daily Quick Quiz") },
                            label = { Text("速测", fontSize = 11.sp, fontWeight = FontWeight.Bold) },
                            colors = railColors
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                    }

                    // Side list of lessons when on wide tablet screen
                    if (currentScreen is AppScreen.LessonDetail) {
                        val activeLessonId = (currentScreen as AppScreen.LessonDetail).lessonId
                        LazyColumn(
                            modifier = Modifier
                                .width(250.dp)
                                .fillMaxHeight()
                                .background(NaturalBg)
                                .padding(10.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            items(LessonRepositoryProvider.allLessons.size) { idx ->
                                val l = LessonRepositoryProvider.allLessons[idx]
                                val isSealed = progressList.find { it.lessonId == l.id }?.isSealed == true
                                LessonNavCard(
                                    lesson = l,
                                    isSelected = l.id == activeLessonId,
                                    isSealed = isSealed,
                                    onClick = {
                                        viewModel.navigateTo(AppScreen.LessonDetail(l.id, "dia0"))
                                    }
                                )
                            }
                        }
                    }
                }

                // Main Content
                Box(modifier = Modifier.weight(1f).fillMaxHeight()) {
                    when (val screen = currentScreen) {
                        is AppScreen.Overview -> {
                            OverviewScreen(
                                progressList = progressList,
                                onSelectLesson = { lid ->
                                    viewModel.navigateTo(AppScreen.LessonDetail(lid, "dia0"))
                                },
                                onStartFinalReview = {
                                    viewModel.navigateTo(AppScreen.Revision("revFinal"))
                                },
                                dailyStreak = settings.dailyStreak,
                                reminderEnabled = settings.dailyReminderEnabled,
                                onStartDailyQuiz = { viewModel.openDailyQuiz() },
                                onOpenReminderSettings = { viewModel.openReminderSettings() },
                                onStartRevisionTest = { tid ->
                                    viewModel.navigateTo(AppScreen.Revision(tid))
                                }
                            )
                        }

                        is AppScreen.LessonDetail -> {
                            val lesson = LessonRepositoryProvider.getLesson(screen.lessonId)
                            if (lesson != null) {
                                val sceneKey = "${lesson.id}-${screen.subTab}"
                                val pinyinVisible = pinyinMap[sceneKey] ?: true
                                val englishVisible = englishMap[sceneKey] ?: true

                                if (screen.subTab == "practice") {
                                    PracticeScreen(
                                        lesson = lesson,
                                        progress = progressList.find { it.lessonId == lesson.id },
                                        fillInputs = fillInputs[lesson.id] ?: emptyMap(),
                                        fillChecked = fillChecked[lesson.id] ?: false,
                                        onFillInput = { index, text -> viewModel.onFillInput(lesson.id, index, text) },
                                        onCheckFill = { viewModel.checkFill(lesson) },
                                        mcSelections = mcSelections[lesson.id] ?: emptyMap(),
                                        mcChecked = mcChecked[lesson.id] ?: false,
                                        onSelectMC = { qi, oi -> viewModel.selectMCOption(lesson.id, qi, oi) },
                                        onCheckMC = { viewModel.checkMC(lesson) },
                                        builderSelections = builderSelections[lesson.id] ?: emptyMap(),
                                        builderChecked = builderChecked[lesson.id] ?: false,
                                        onSelectBuilder = { qi, oi -> viewModel.selectBuilderOption(lesson.id, qi, oi) },
                                        onCheckBuilder = { viewModel.checkBuilder(lesson) },
                                        matchState = matchStates[lesson.id],
                                        onInitMatch = { force -> viewModel.initMatchGame(lesson, force) },
                                        onSelectMatchZh = { zh -> viewModel.selectMatchZh(lesson.id, zh) },
                                        onSelectMatchEn = { zh -> viewModel.selectMatchEn(lesson.id, zh) },
                                        dpState = dpStates[lesson.id],
                                        onInitDp = { force -> viewModel.initDialoguePractice(lesson, force) },
                                        onAddDpLine = { idx -> viewModel.addDpLine(lesson.id, idx) },
                                        onRemoveDpLine = { pos -> viewModel.removeDpLine(lesson.id, pos) },
                                        onCheckDp = { viewModel.checkDialoguePractice(lesson) },
                                        onSpeak = { viewModel.speak(it) }
                                    )
                                } else {
                                    LessonScreen(
                                        lesson = lesson,
                                        activeSubTab = screen.subTab,
                                        onSubTabChanged = { newTab ->
                                            viewModel.navigateTo(AppScreen.LessonDetail(lesson.id, newTab))
                                        },
                                        pinyinVisible = pinyinVisible,
                                        onTogglePinyin = { viewModel.togglePinyin(sceneKey) },
                                        englishVisible = englishVisible,
                                        onToggleEnglish = { viewModel.toggleEnglish(sceneKey) },
                                        fontScale = settings.fontScale,
                                        onAdjustFontScale = { viewModel.adjustFontScale(it) },
                                        notes = notesList.filter { it.lessonId == lesson.id },
                                        onSaveNote = { di, li, text -> viewModel.saveNote(lesson.id, di, li, text) },
                                        onDeleteNote = { key -> viewModel.deleteNote(key) },
                                        onSpeak = { viewModel.speak(it) }
                                    )
                                }
                            }
                        }

                        is AppScreen.VocabBank -> {
                            VocabBankScreen(
                                items = viewModel.allVocabItems,
                                searchQuery = vocabSearchQuery,
                                onSearchQueryChange = { viewModel.setVocabSearchQuery(it) },
                                lessonFilter = vocabLessonFilter,
                                onLessonFilterChange = { viewModel.setVocabLessonFilter(it) },
                                onJumpToDialogue = { lid, di ->
                                    viewModel.navigateTo(AppScreen.LessonDetail(lid, "dia$di"))
                                },
                                onSpeak = { viewModel.speak(it) }
                            )
                        }

                        is AppScreen.GrammarBank -> {
                            GrammarBankScreen(onSpeak = { viewModel.speak(it) })
                        }

                        is AppScreen.Notes -> {
                            NotesScreen(
                                notes = notesList,
                                onJumpToLine = { lid, di ->
                                    viewModel.navigateTo(AppScreen.LessonDetail(lid, "dia$di"))
                                },
                                onDeleteNote = { viewModel.deleteNote(it) }
                            )
                        }

                        is AppScreen.Revision -> {
                            RevisionTestScreen(
                                state = revisionState,
                                onAnswer = { qi, oi -> viewModel.answerRevisionQuestion(qi, oi) },
                                onSelectTest = { testId -> viewModel.startRevisionTest(testId) },
                                onRestart = { viewModel.startRevisionTest(revisionState.testId.ifEmpty { screen.testId }) },
                                onSpeak = { viewModel.speak(it) }
                            )
                        }
                    }
                }
            }
        }

        // Bottom Sheet / Modal to select lesson
        if (showLessonDrawer) {
            ModalBottomSheet(
                onDismissRequest = { showLessonDrawer = false },
                containerColor = NaturalBg,
                contentColor = NaturalTextPrimary
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 8.dp)
                ) {
                    Text(
                        text = "选择课程 · Switch Lesson",
                        fontFamily = FontFamily.Serif,
                        fontWeight = FontWeight.Bold,
                        fontSize = 17.sp,
                        color = NaturalTextPrimary
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    LazyColumn(
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(max = 400.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        items(LessonRepositoryProvider.allLessons.size) { idx ->
                            val l = LessonRepositoryProvider.allLessons[idx]
                            val isCurrent = (currentScreen as? AppScreen.LessonDetail)?.lessonId == l.id
                            val isSealed = progressList.find { it.lessonId == l.id }?.isSealed == true

                            LessonNavCard(
                                lesson = l,
                                isSelected = isCurrent,
                                isSealed = isSealed,
                                onClick = {
                                    showLessonDrawer = false
                                    viewModel.navigateTo(AppScreen.LessonDetail(l.id, "dia0"))
                                }
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(16.dp))
                }
            }
        }

        // Daily Quick Quiz Pop-up Dialog
        if (showDailyQuizDialog) {
            DailyQuickQuizDialog(
                questions = dailyQuizQuestions,
                answers = dailyQuizAnswers,
                dailyStreak = settings.dailyStreak,
                onSelectAnswer = { qi, oi -> viewModel.answerDailyQuiz(qi, oi) },
                onRefreshQuiz = { viewModel.refreshDailyQuiz() },
                onSpeak = { viewModel.speak(it) },
                onDismiss = { viewModel.dismissDailyQuiz() }
            )
        }

        // Daily Notification Reminder Settings Dialog
        if (showReminderDialog) {
            DailyReminderSettingsDialog(
                enabled = settings.dailyReminderEnabled,
                hour = settings.reminderHour,
                minute = settings.reminderMinute,
                dailyStreak = settings.dailyStreak,
                onSave = { enabled, hour, minute ->
                    viewModel.saveDailyReminder(enabled, hour, minute)
                },
                onSendTestNotification = { viewModel.sendTestNotificationNow() },
                onDismiss = { viewModel.dismissReminderSettings() }
            )
        }
    }
}
