package com.example.data

import com.example.data.model.*

object LessonRepositoryProvider {
    val allLessons: List<Lesson> = listOf(
        Lesson1,
        Lesson2,
        Lesson3,
        Lesson4,
        Lesson5,
        Lesson6,
        Lesson7,
        Lesson8,
        Lesson9,
        Lesson10
    )

    val revisionTests: Map<String, RevisionTest> = RevisionTestsMap

    val revisionAfterLesson: Map<String, String> = mapOf(
        "l3" to "rev1",
        "l6" to "rev2",
        "l9" to "rev3",
        "l10" to "revFinal"
    )

    fun getLesson(id: String): Lesson? = allLessons.find { it.id == id }

    fun getAllVocab(lesson: Lesson): List<VocabWord> {
        val list = mutableListOf<VocabWord>()
        lesson.vocabGroups.forEach { group ->
            list.addAll(group.words)
        }
        return list
    }

    fun getAllVocabGlobal(): List<VocabWord> {
        val list = mutableListOf<VocabWord>()
        allLessons.forEach { lesson ->
            list.addAll(getAllVocab(lesson))
        }
        return list
    }

    fun getVocabForDialogue(lesson: Lesson, di: Int): List<VocabWord> {
        val words = getAllVocab(lesson)
        val scene = lesson.dialogues.getOrNull(di) ?: return emptyList()
        val matched = words.filter { w -> scene.lines.any { it.zh.contains(w.zh) } }
        if (di == lesson.dialogues.size - 1) {
            val leftovers = words.filter { w ->
                !matched.contains(w) && !lesson.dialogues.any { d2 -> d2.lines.any { it.zh.contains(w.zh) } }
            }
            return matched + leftovers
        }
        return matched
    }

    fun getGrammarForDialogue(lesson: Lesson, di: Int): List<GrammarPoint> {
        val g = lesson.grammar
        val n = lesson.dialogues.size
        if (g.isEmpty() || n == 0) return emptyList()
        val perChunk = (g.size + n - 1) / n
        val start = di * perChunk
        if (start >= g.size) return emptyList()
        val end = minOf(start + perChunk, g.size)
        return g.subList(start, end)
    }

    fun buildVocabBankItems(): List<VocabBankItem> {
        val items = mutableListOf<VocabBankItem>()
        allLessons.forEach { lesson ->
            getAllVocab(lesson).forEach { word ->
                val occurrences = mutableListOf<VocabOccurrence>()
                lesson.dialogues.forEachIndexed { di, scene ->
                    scene.lines.forEachIndexed { li, line ->
                        if (line.zh.contains(word.zh)) {
                            occurrences.add(
                                VocabOccurrence(
                                    lessonId = lesson.id,
                                    lessonNum = lesson.num,
                                    di = di,
                                    li = li,
                                    zh = line.zh,
                                    scene = scene.scene
                                )
                            )
                        }
                    }
                }
                items.add(
                    VocabBankItem(
                        lessonId = lesson.id,
                        lessonNum = lesson.num,
                        zh = word.zh,
                        pinyin = word.pinyin.ifEmpty { PinyinHelper.getPinyinForWord(word.zh) },
                        pos = word.pos,
                        en = word.en,
                        occurrences = occurrences
                    )
                )
            }
        }
        return items
    }

    fun generateRevisionQuestions(testId: String): List<RevisionQuestion> {
        if (testId == "daily") return generateDailyQuickQuiz(5)
        val cfg = revisionTests[testId] ?: return emptyList()
        val lessonIdSet = cfg.lessonIds.toSet()

        // 1. Curated standalone questions across diverse categories (situation, cloze, idiom, trade, grammar)
        val curatedPool = RevisionQuestionBank.curatedItems
            .filter { it.lessonId in lessonIdSet }
            .shuffled()

        val curatedQuota = minOf(curatedPool.size, (cfg.count * 0.65).toInt().coerceAtLeast(1))
        val result = mutableListOf<RevisionQuestion>()
        curatedPool.take(curatedQuota).forEach { item ->
            result.add(RevisionQuestionBank.toRevisionQuestion(item))
        }

        // 2. Smart vocabulary questions (excluding confusable synonyms!) with full Pinyin & Meaning
        val vocabWithLesson = mutableListOf<Pair<Lesson, VocabWord>>()
        cfg.lessonIds.forEach { lid ->
            val lesson = getLesson(lid) ?: return@forEach
            getAllVocab(lesson).forEach { w ->
                vocabWithLesson.add(lesson to w)
            }
        }
        val globalVocab = getAllVocabGlobal()
        val vocabNeeded = (cfg.count - result.size).coerceAtLeast(0)
        val selectedVocab = vocabWithLesson.shuffled().take(vocabNeeded)

        selectedVocab.forEachIndexed { idx, (lesson, v) ->
            val lessonTag = "第${lesson.id.replace("l", "")}课 · ${lesson.id.uppercase()}"
            val py = v.pinyin.ifEmpty { PinyinHelper.getPinyin(v.zh) }
            val isZh2En = idx % 2 == 0
            if (isZh2En) {
                val correctVal = v.en
                val distractors = globalVocab
                    .filter { other ->
                        other.en != correctVal &&
                            !RevisionQuestionBank.areConfusable(v.zh, other.zh) &&
                            !other.en.equals(correctVal, ignoreCase = true)
                    }
                    .map { it.en }
                    .distinct()
                    .shuffled()
                    .take(3)
                val allOpts = (distractors + correctVal).shuffled()
                result.add(
                    RevisionQuestion(
                        kind = "zh2en",
                        lessonTag = lessonTag,
                        prompt = "词汇释义：\"${v.zh}\"（[${v.pos}]）在商务语境中是什么意思？",
                        zhAudio = v.zh,
                        opts = allOpts,
                        answerIdx = allOpts.indexOf(correctVal),
                        answerZh = v.zh,
                        answerPinyin = py,
                        meaning = "[${v.pos}] ${v.en} — From ${lesson.num} (${lesson.zh})"
                    )
                )
            } else {
                val correctVal = v.zh
                val distractors = globalVocab
                    .filter { other ->
                        other.zh != correctVal &&
                            other.en != v.en &&
                            !RevisionQuestionBank.areConfusable(v.zh, other.zh)
                    }
                    .map { it.zh }
                    .distinct()
                    .shuffled()
                    .take(3)
                val allOpts = (distractors + correctVal).shuffled()
                val optPinyins = allOpts.map { PinyinHelper.getPinyin(it) }
                result.add(
                    RevisionQuestion(
                        kind = "en2zh",
                        lessonTag = lessonTag,
                        prompt = "Which Chinese business term ([${v.pos}]) means: \"${v.en}\"?",
                        zhAudio = null,
                        opts = allOpts,
                        answerIdx = allOpts.indexOf(correctVal),
                        answerZh = v.zh,
                        answerPinyin = py,
                        meaning = "${v.zh} ($py) [${v.pos}] = ${v.en} — From ${lesson.num}",
                        optionPinyins = optPinyins
                    )
                )
            }
        }

        return result.shuffled().take(cfg.count)
    }

    /**
     * Generates a 5-question Daily Quick Quiz sampling diverse question kinds across all 10 lessons.
     */
    fun generateDailyQuickQuiz(count: Int = 5): List<RevisionQuestion> {
        val byKind = RevisionQuestionBank.curatedItems.groupBy { it.kind }
        val pickedCurated = mutableListOf<RevisionQuestionBank.CuratedItem>()

        // Pick one from each distinct kind first for maximum diversity
        listOf("situation", "idiom", "trade", "cloze", "grammar").forEach { kind ->
            byKind[kind]?.shuffled()?.firstOrNull()?.let { pickedCurated.add(it) }
        }

        val questions = pickedCurated.take(minOf(4, count)).map {
            RevisionQuestionBank.toRevisionQuestion(it)
        }.toMutableList()

        // Add 1 vocabulary question to round out the 5-question daily mix
        if (questions.size < count) {
            val allPairs = allLessons.flatMap { l -> getAllVocab(l).map { l to it } }
            val globalVocab = getAllVocabGlobal()
            val (lesson, v) = allPairs.random()
            val py = v.pinyin.ifEmpty { PinyinHelper.getPinyin(v.zh) }
            val distractors = globalVocab
                .filter { !RevisionQuestionBank.areConfusable(v.zh, it.zh) && it.en != v.en }
                .map { it.en }.distinct().shuffled().take(3)
            val allOpts = (distractors + v.en).shuffled()
            questions.add(
                RevisionQuestion(
                    kind = "zh2en",
                    lessonTag = "第${lesson.id.replace("l", "")}课 · ${lesson.id.uppercase()}",
                    prompt = "每日一词：\"${v.zh}\"（[${v.pos}]）的含义是什么？",
                    zhAudio = v.zh,
                    opts = allOpts,
                    answerIdx = allOpts.indexOf(v.en),
                    answerZh = v.zh,
                    answerPinyin = py,
                    meaning = "[${v.pos}] ${v.en} — From ${lesson.num} (${lesson.zh})"
                )
            )
        }

        return questions.shuffled().take(count)
    }
}
