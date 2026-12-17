package com.example.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.LessonRepositoryProvider
import com.example.data.db.AppDatabase
import com.example.data.db.AppSettingsEntity
import com.example.data.db.LessonProgressEntity
import com.example.data.db.LineNoteEntity
import com.example.data.model.Lesson
import com.example.data.model.RevisionQuestion
import com.example.data.model.VocabBankItem
import com.example.service.DailyQuizNotificationHelper
import com.example.service.DailyQuizScheduler
import com.example.service.TtsManager
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale

sealed class AppScreen {
    data object Overview : AppScreen()
    data class LessonDetail(val lessonId: String, val subTab: String = "dia0") : AppScreen()
    data object VocabBank : AppScreen()
    data object GrammarBank : AppScreen()
    data object Notes : AppScreen()
    data class Revision(val testId: String) : AppScreen()
}

data class MatchGameState(
    val zhWords: List<String> = emptyList(),
    val enWords: List<Pair<String, String>> = emptyList(), // zh to en
    val selectedZh: String? = null,
    val matched: Set<String> = emptySet(),
    val isCompleted: Boolean = false
)

data class DialoguePracticeState(
    val shuffledIndices: List<Int> = emptyList(),
    val userIndices: List<Int> = emptyList(),
    val isCompleted: Boolean = false,
    val isError: Boolean = false
)

data class RevisionTestState(
    val testId: String = "",
    val questions: List<RevisionQuestion> = emptyList(),
    val chosenAnswers: Map<Int, Int> = emptyMap()
)

class BizChineseViewModel(application: Application) : AndroidViewModel(application) {

    private val db = AppDatabase.getDatabase(application)
    private val dao = db.appDao()
    val ttsManager = TtsManager(application)

    // Navigation State
    private val _currentScreen = MutableStateFlow<AppScreen>(AppScreen.Overview)
    val currentScreen: StateFlow<AppScreen> = _currentScreen.asStateFlow()

    // Database Flows
    val progressList: StateFlow<List<LessonProgressEntity>> = dao.getAllProgress()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val notesList: StateFlow<List<LineNoteEntity>> = dao.getAllNotes()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val appSettings: StateFlow<AppSettingsEntity> = dao.getSettings()
        .map { it ?: AppSettingsEntity() }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), AppSettingsEntity())

    // Lesson view states (Pinyin, English, Font scale per scene)
    private val _pinyinVisibility = MutableStateFlow<Map<String, Boolean>>(emptyMap())
    val pinyinVisibility: StateFlow<Map<String, Boolean>> = _pinyinVisibility.asStateFlow()

    private val _englishVisibility = MutableStateFlow<Map<String, Boolean>>(emptyMap())
    val englishVisibility: StateFlow<Map<String, Boolean>> = _englishVisibility.asStateFlow()

    // Exercise states per lesson
    private val _fillInputs = MutableStateFlow<Map<String, Map<Int, String>>>(emptyMap())
    val fillInputs: StateFlow<Map<String, Map<Int, String>>> = _fillInputs.asStateFlow()

    private val _fillChecked = MutableStateFlow<Map<String, Boolean>>(emptyMap())
    val fillChecked: StateFlow<Map<String, Boolean>> = _fillChecked.asStateFlow()

    private val _mcSelections = MutableStateFlow<Map<String, Map<Int, Int>>>(emptyMap())
    val mcSelections: StateFlow<Map<String, Map<Int, Int>>> = _mcSelections.asStateFlow()

    private val _mcChecked = MutableStateFlow<Map<String, Boolean>>(emptyMap())
    val mcChecked: StateFlow<Map<String, Boolean>> = _mcChecked.asStateFlow()

    private val _builderSelections = MutableStateFlow<Map<String, Map<Int, Int>>>(emptyMap())
    val builderSelections: StateFlow<Map<String, Map<Int, Int>>> = _builderSelections.asStateFlow()

    private val _builderChecked = MutableStateFlow<Map<String, Boolean>>(emptyMap())
    val builderChecked: StateFlow<Map<String, Boolean>> = _builderChecked.asStateFlow()

    private val _matchStates = MutableStateFlow<Map<String, MatchGameState>>(emptyMap())
    val matchStates: StateFlow<Map<String, MatchGameState>> = _matchStates.asStateFlow()

    private val _dpStates = MutableStateFlow<Map<String, DialoguePracticeState>>(emptyMap())
    val dpStates: StateFlow<Map<String, DialoguePracticeState>> = _dpStates.asStateFlow()

    // Revision Test Session
    private val _revisionState = MutableStateFlow(RevisionTestState())
    val revisionState: StateFlow<RevisionTestState> = _revisionState.asStateFlow()

    // Vocab Bank Search & Filter
    private val _vocabSearchQuery = MutableStateFlow("")
    val vocabSearchQuery: StateFlow<String> = _vocabSearchQuery.asStateFlow()

    private val _vocabLessonFilter = MutableStateFlow("all")
    val vocabLessonFilter: StateFlow<String> = _vocabLessonFilter.asStateFlow()

    val allVocabItems: List<VocabBankItem> = LessonRepositoryProvider.buildVocabBankItems()

    // Toast event
    private val _toastMessage = MutableSharedFlow<String>()
    val toastMessage: SharedFlow<String> = _toastMessage.asSharedFlow()

    // Daily Quick Quiz Dialog & Notification Reminder State
    private val _showDailyQuizDialog = MutableStateFlow(false)
    val showDailyQuizDialog: StateFlow<Boolean> = _showDailyQuizDialog.asStateFlow()

    private val _dailyQuizQuestions = MutableStateFlow<List<RevisionQuestion>>(emptyList())
    val dailyQuizQuestions: StateFlow<List<RevisionQuestion>> = _dailyQuizQuestions.asStateFlow()

    private val _dailyQuizAnswers = MutableStateFlow<Map<Int, Int>>(emptyMap())
    val dailyQuizAnswers: StateFlow<Map<Int, Int>> = _dailyQuizAnswers.asStateFlow()

    private val _showReminderDialog = MutableStateFlow(false)
    val showReminderDialog: StateFlow<Boolean> = _showReminderDialog.asStateFlow()

    private var hasAutoPromptedThisSession = false

    init {
        viewModelScope.launch {
            val saved = dao.getSettings().firstOrNull() ?: AppSettingsEntity()
            if (saved.dailyReminderEnabled) {
                DailyQuizScheduler.scheduleDailyReminder(
                    getApplication(),
                    saved.reminderHour,
                    saved.reminderMinute
                )
            }
        }
    }

    fun navigateTo(screen: AppScreen) {
        _currentScreen.value = screen
        if (screen is AppScreen.Revision) {
            startRevisionTest(screen.testId)
        }
    }

    fun showToast(msg: String) {
        viewModelScope.launch {
            _toastMessage.emit(msg)
        }
    }

    // TTS helpers
    fun speak(text: String) {
        ttsManager.speak(text)
    }

    fun stopSpeaking() {
        ttsManager.stop()
    }

    // Toggles for Dialogue
    fun togglePinyin(sceneKey: String) {
        val current = _pinyinVisibility.value[sceneKey] ?: true
        _pinyinVisibility.value = _pinyinVisibility.value + (sceneKey to !current)
    }

    fun toggleEnglish(sceneKey: String) {
        val current = _englishVisibility.value[sceneKey] ?: true
        _englishVisibility.value = _englishVisibility.value + (sceneKey to !current)
    }

    fun adjustFontScale(delta: Float) {
        viewModelScope.launch {
            val current = appSettings.value.fontScale
            val newScale = (current + delta).coerceIn(0.8f, 1.6f)
            dao.saveSettings(appSettings.value.copy(fontScale = newScale))
        }
    }

    // Notes
    fun saveNote(lessonId: String, di: Int, li: Int, text: String) {
        viewModelScope.launch {
            val key = "$lessonId-$di-$li"
            if (text.isBlank()) {
                dao.deleteNote(key)
                showToast("笔记已删除 Note removed")
            } else {
                dao.saveNote(
                    LineNoteEntity(
                        lineKey = key,
                        lessonId = lessonId,
                        di = di,
                        li = li,
                        note = text.trim()
                    )
                )
                showToast("笔记已保存 Note saved")
            }
        }
    }

    fun deleteNote(key: String) {
        viewModelScope.launch {
            dao.deleteNote(key)
            showToast("笔记已删除 Note removed")
        }
    }

    // Fill in the Blanks
    fun onFillInput(lessonId: String, index: Int, text: String) {
        val map = _fillInputs.value[lessonId]?.toMutableMap() ?: mutableMapOf()
        map[index] = text
        _fillInputs.value = _fillInputs.value + (lessonId to map)
    }

    fun checkFill(lesson: Lesson) {
        val userMap = _fillInputs.value[lesson.id] ?: emptyMap()
        val correctBlanks = lesson.fillParagraph.blanks
        var correctCount = 0
        correctBlanks.forEachIndexed { index, blank ->
            if (userMap[index]?.trim() == blank) {
                correctCount++
            }
        }
        val isAllCorrect = correctCount == correctBlanks.size
        _fillChecked.value = _fillChecked.value + (lesson.id to true)
        updateLessonProgress(lesson.id) { it.copy(fillDone = isAllCorrect) }
        showToast(if (isAllCorrect) "太棒了！填空完全正确！" else "答对 $correctCount / ${correctBlanks.size} 个，请检查标红处")
    }

    // MC
    fun selectMCOption(lessonId: String, questionIndex: Int, optionIndex: Int) {
        val map = _mcSelections.value[lessonId]?.toMutableMap() ?: mutableMapOf()
        map[questionIndex] = optionIndex
        _mcSelections.value = _mcSelections.value + (lessonId to map)
    }

    fun checkMC(lesson: Lesson) {
        val userMap = _mcSelections.value[lesson.id] ?: emptyMap()
        var correctCount = 0
        lesson.mc.forEachIndexed { index, q ->
            if (userMap[index] == q.a) {
                correctCount++
            }
        }
        val isAllCorrect = correctCount == lesson.mc.size
        _mcChecked.value = _mcChecked.value + (lesson.id to true)
        updateLessonProgress(lesson.id) { it.copy(mcDone = isAllCorrect) }
        showToast(if (isAllCorrect) "阅读理解全对！Perfect!" else "答对 $correctCount / ${lesson.mc.size} 题")
    }

    // Sentence Builder
    fun selectBuilderOption(lessonId: String, questionIndex: Int, optionIndex: Int) {
        val map = _builderSelections.value[lessonId]?.toMutableMap() ?: mutableMapOf()
        map[questionIndex] = optionIndex
        _builderSelections.value = _builderSelections.value + (lessonId to map)
    }

    fun checkBuilder(lesson: Lesson) {
        val userMap = _builderSelections.value[lesson.id] ?: emptyMap()
        var correctCount = 0
        lesson.builder.forEachIndexed { index, q ->
            if (userMap[index] == q.a) {
                correctCount++
            }
        }
        val isAllCorrect = correctCount == lesson.builder.size
        _builderChecked.value = _builderChecked.value + (lesson.id to true)
        updateLessonProgress(lesson.id) { it.copy(builderDone = isAllCorrect) }
        showToast(if (isAllCorrect) "句型练习全部正确！" else "答对 $correctCount / ${lesson.builder.size} 题")
    }

    // Match Game
    fun initMatchGame(lesson: Lesson, forceNew: Boolean = false) {
        val current = _matchStates.value[lesson.id]
        if (current != null && !forceNew) return

        val vocabList = LessonRepositoryProvider.getAllVocab(lesson).shuffled().take(6)
        val zhList = vocabList.map { it.zh }.shuffled()
        val enPairs = vocabList.map { it.zh to it.en }.shuffled()

        _matchStates.value = _matchStates.value + (
            lesson.id to MatchGameState(
                zhWords = zhList,
                enWords = enPairs,
                selectedZh = null,
                matched = emptySet(),
                isCompleted = false
            )
        )
    }

    fun selectMatchZh(lessonId: String, zh: String) {
        val state = _matchStates.value[lessonId] ?: return
        if (state.matched.contains(zh)) return
        _matchStates.value = _matchStates.value + (lessonId to state.copy(selectedZh = zh))
        speak(zh)
    }

    fun selectMatchEn(lessonId: String, zh: String) {
        val state = _matchStates.value[lessonId] ?: return
        val selected = state.selectedZh ?: return
        if (selected == zh) {
            val newMatched = state.matched + zh
            val isDone = newMatched.size == state.zhWords.size
            _matchStates.value = _matchStates.value + (
                lessonId to state.copy(
                    matched = newMatched,
                    selectedZh = null,
                    isCompleted = isDone
                )
            )
            if (isDone) {
                updateLessonProgress(lessonId) { it.copy(matchDone = true) }
                showToast("配对成功！太棒了！")
            }
        } else {
            _matchStates.value = _matchStates.value + (lessonId to state.copy(selectedZh = null))
            showToast("配对不一致，请重试")
        }
    }

    // Dialogue Practice (Reordering)
    fun initDialoguePractice(lesson: Lesson, forceNew: Boolean = false) {
        val current = _dpStates.value[lesson.id]
        if (current != null && !forceNew) return

        val scene = lesson.dialogues.firstOrNull() ?: return
        val count = minOf(scene.lines.size, 8)
        val shuffled = (0 until count).shuffled()

        _dpStates.value = _dpStates.value + (
            lesson.id to DialoguePracticeState(
                shuffledIndices = shuffled,
                userIndices = emptyList(),
                isCompleted = false,
                isError = false
            )
        )
    }

    fun addDpLine(lessonId: String, lineIndex: Int) {
        val state = _dpStates.value[lessonId] ?: return
        if (state.isCompleted || state.userIndices.contains(lineIndex)) return
        _dpStates.value = _dpStates.value + (
            lessonId to state.copy(
                userIndices = state.userIndices + lineIndex,
                isError = false
            )
        )
    }

    fun removeDpLine(lessonId: String, position: Int) {
        val state = _dpStates.value[lessonId] ?: return
        if (state.isCompleted) return
        val list = state.userIndices.toMutableList()
        if (position in list.indices) {
            list.removeAt(position)
            _dpStates.value = _dpStates.value + (
                lessonId to state.copy(userIndices = list, isError = false)
            )
        }
    }

    fun checkDialoguePractice(lesson: Lesson) {
        val state = _dpStates.value[lesson.id] ?: return
        val scene = lesson.dialogues.firstOrNull() ?: return
        val count = minOf(scene.lines.size, 8)
        val expected = (0 until count).toList()

        if (state.userIndices == expected) {
            _dpStates.value = _dpStates.value + (
                lesson.id to state.copy(isCompleted = true, isError = false)
            )
            updateLessonProgress(lesson.id) { it.copy(dpDone = true) }
            showToast("对话排序完全正确！太棒了！")
        } else {
            _dpStates.value = _dpStates.value + (lesson.id to state.copy(isError = true))
            showToast("顺序不对，请点击调整")
        }
    }

    // Progress updater
    private fun updateLessonProgress(
        lessonId: String,
        update: (LessonProgressEntity) -> LessonProgressEntity
    ) {
        viewModelScope.launch {
            val existing = dao.getProgressForLesson(lessonId) ?: LessonProgressEntity(lessonId)
            val updated = update(existing)
            val isSealed = updated.matchDone && updated.mcDone && updated.builderDone && updated.dpDone
            val finalEntity = updated.copy(isSealed = isSealed)
            dao.saveProgress(finalEntity)
            if (isSealed && !existing.isSealed) {
                showToast("恭喜获得第 ${lessonId.replace("l", "")} 课通关红印！印")
            }
        }
    }

    // Revision Test Session
    fun startRevisionTest(testId: String) {
        val questions = LessonRepositoryProvider.generateRevisionQuestions(testId)
        _revisionState.value = RevisionTestState(
            testId = testId,
            questions = questions,
            chosenAnswers = emptyMap()
        )
    }

    fun answerRevisionQuestion(questionIndex: Int, optionIndex: Int) {
        val current = _revisionState.value
        if (current.chosenAnswers.containsKey(questionIndex)) return
        _revisionState.value = current.copy(
            chosenAnswers = current.chosenAnswers + (questionIndex to optionIndex)
        )
    }

    // Vocab Bank Filters
    fun setVocabSearchQuery(q: String) {
        _vocabSearchQuery.value = q
    }

    fun setVocabLessonFilter(lessonId: String) {
        _vocabLessonFilter.value = lessonId
    }

    // Daily Quick Quiz Pop-up & Reminder Notification
    private fun todayDateStr(): String {
        return SimpleDateFormat("yyyy-MM-dd", Locale.US).format(Date())
    }

    private fun yesterdayDateStr(): String {
        val cal = Calendar.getInstance().apply { add(Calendar.DAY_OF_YEAR, -1) }
        return SimpleDateFormat("yyyy-MM-dd", Locale.US).format(cal.time)
    }

    fun checkAutoDailyQuizPopup() {
        if (hasAutoPromptedThisSession) return
        hasAutoPromptedThisSession = true
        viewModelScope.launch {
            val current = dao.getSettings().firstOrNull() ?: AppSettingsEntity()
            val today = todayDateStr()
            if (current.lastDailyQuizDate != today) {
                openDailyQuiz()
            }
        }
    }

    fun openDailyQuiz(forceRefresh: Boolean = false) {
        if (_dailyQuizQuestions.value.isEmpty() || forceRefresh) {
            _dailyQuizQuestions.value = LessonRepositoryProvider.generateDailyQuickQuiz(5)
            _dailyQuizAnswers.value = emptyMap()
        }
        _showDailyQuizDialog.value = true
    }

    fun refreshDailyQuiz() {
        _dailyQuizQuestions.value = LessonRepositoryProvider.generateDailyQuickQuiz(5)
        _dailyQuizAnswers.value = emptyMap()
    }

    fun dismissDailyQuiz() {
        _showDailyQuizDialog.value = false
    }

    fun answerDailyQuiz(questionIndex: Int, optionIndex: Int) {
        if (_dailyQuizAnswers.value.containsKey(questionIndex)) return
        val updatedAnswers = _dailyQuizAnswers.value + (questionIndex to optionIndex)
        _dailyQuizAnswers.value = updatedAnswers

        val questions = _dailyQuizQuestions.value
        if (questions.isNotEmpty() && updatedAnswers.size == questions.size) {
            viewModelScope.launch {
                val current = dao.getSettings().firstOrNull() ?: AppSettingsEntity()
                val today = todayDateStr()
                if (current.lastDailyQuizDate != today) {
                    val newStreak = if (current.lastDailyQuizDate == yesterdayDateStr()) {
                        current.dailyStreak + 1
                    } else {
                        1
                    }
                    dao.saveSettings(
                        current.copy(
                            lastDailyQuizDate = today,
                            dailyStreak = newStreak
                        )
                    )
                }
            }
        }
    }

    fun openReminderSettings() {
        _showReminderDialog.value = true
    }

    fun dismissReminderSettings() {
        _showReminderDialog.value = false
    }

    fun saveDailyReminder(enabled: Boolean, hour: Int, minute: Int) {
        viewModelScope.launch {
            val current = dao.getSettings().firstOrNull() ?: AppSettingsEntity()
            dao.saveSettings(
                current.copy(
                    dailyReminderEnabled = enabled,
                    reminderHour = hour,
                    reminderMinute = minute
                )
            )
            if (enabled) {
                DailyQuizScheduler.scheduleDailyReminder(getApplication(), hour, minute)
                showToast(String.format(Locale.US, "已开启每日 %02d:%02d 速测通知", hour, minute))
            } else {
                DailyQuizScheduler.cancelReminder(getApplication())
                showToast("已关闭每日通知提醒")
            }
            _showReminderDialog.value = false
        }
    }

    fun sendTestNotificationNow() {
        val posted = DailyQuizNotificationHelper.showDailyQuizNotification(getApplication())
        if (posted) {
            showToast("测试通知已发送，下拉通知栏查看")
        } else {
            showToast("请先授予通知权限后重试")
        }
    }

    override fun onCleared() {
        super.onCleared()
        ttsManager.shutdown()
    }
}
