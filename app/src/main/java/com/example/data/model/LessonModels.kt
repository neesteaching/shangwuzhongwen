package com.example.data.model

data class Lesson(
    val id: String,
    val colorHex: String,
    val num: String,
    val zh: String,
    val en: String,
    val intro: String,
    val dialogues: List<DialogueScene>,
    val vocabGroups: List<VocabGroup>,
    val grammar: List<GrammarPoint>,
    val fillParagraph: FillParagraph,
    val mc: List<MCQuestion>,
    val builder: List<BuilderQuestion>,
    val incoterms: List<Incoterm>? = null
)

data class DialogueScene(
    val scene: String,
    val lines: List<DialogueLine>,
    val questions: List<String> = emptyList()
)

data class DialogueLine(
    val sp: String,
    val zh: String,
    val en: String,
    val pinyin: String = ""
)

data class VocabGroup(
    val label: String,
    val words: List<VocabWord>
)

data class VocabWord(
    val zh: String,
    val pos: String,
    val en: String,
    val pinyin: String = ""
)

data class GrammarPoint(
    val title: String,
    val body: String,
    val examples: List<GrammarExample>,
    val practice: List<GrammarPractice> = emptyList()
)

data class GrammarExample(
    val zh: String,
    val en: String,
    val pinyin: String = ""
)

data class GrammarPractice(
    val type: String = "mc",
    val q: String,
    val opts: List<String>,
    val a: Int
)

data class FillParagraph(
    val text: String,
    val blanks: List<String>
)

data class MCQuestion(
    val q: String,
    val opts: List<String>,
    val a: Int
)

data class BuilderQuestion(
    val prompt: String,
    val opts: List<String>,
    val a: Int
)

data class Incoterm(
    val term: String,
    val zh: String,
    val deliver: String,
    val risk: String
)

data class RevisionTest(
    val id: String,
    val afterLesson: String,
    val title: String,
    val subtitle: String,
    val lessonIds: List<String>,
    val count: Int
)

data class VocabOccurrence(
    val lessonId: String,
    val lessonNum: String,
    val di: Int,
    val li: Int,
    val zh: String,
    val scene: String
)

data class VocabBankItem(
    val lessonId: String,
    val lessonNum: String,
    val zh: String,
    val pinyin: String,
    val pos: String,
    val en: String,
    val occurrences: List<VocabOccurrence>
)

data class RevisionQuestion(
    val kind: String, // "situation", "cloze", "idiom", "trade", "grammar", "zh2en", "en2zh"
    val lessonTag: String = "",
    val prompt: String,
    val zhAudio: String? = null,
    val opts: List<String>,
    val answerIdx: Int,
    val answerZh: String = "",
    val answerPinyin: String = "",
    val meaning: String = "",
    val optionPinyins: List<String> = emptyList()
)
