package com.example.data.db

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "lesson_progress")
data class LessonProgressEntity(
    @PrimaryKey val lessonId: String,
    val matchDone: Boolean = false,
    val mcDone: Boolean = false,
    val builderDone: Boolean = false,
    val dpDone: Boolean = false,
    val fillDone: Boolean = false,
    val isSealed: Boolean = false
)

@Entity(tableName = "line_notes")
data class LineNoteEntity(
    @PrimaryKey val lineKey: String, // e.g. "l1-0-2"
    val lessonId: String,
    val di: Int,
    val li: Int,
    val note: String,
    val timestamp: Long = System.currentTimeMillis()
)

@Entity(tableName = "app_settings")
data class AppSettingsEntity(
    @PrimaryKey val id: Int = 1,
    val fontScale: Float = 1.0f,
    val pinyinEnabled: Boolean = true,
    val englishEnabled: Boolean = true,
    val dailyReminderEnabled: Boolean = true,
    val reminderHour: Int = 9,
    val reminderMinute: Int = 0,
    val lastDailyQuizDate: String = "",
    val dailyStreak: Int = 0
)
