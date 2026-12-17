package com.example.data.db

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface AppDao {
    // Lesson Progress
    @Query("SELECT * FROM lesson_progress")
    fun getAllProgress(): Flow<List<LessonProgressEntity>>

    @Query("SELECT * FROM lesson_progress WHERE lessonId = :lessonId")
    suspend fun getProgressForLesson(lessonId: String): LessonProgressEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun saveProgress(progress: LessonProgressEntity)

    // Notes
    @Query("SELECT * FROM line_notes ORDER BY timestamp DESC")
    fun getAllNotes(): Flow<List<LineNoteEntity>>

    @Query("SELECT * FROM line_notes WHERE lessonId = :lessonId")
    fun getNotesForLesson(lessonId: String): Flow<List<LineNoteEntity>>

    @Query("SELECT * FROM line_notes WHERE lineKey = :lineKey")
    suspend fun getNote(lineKey: String): LineNoteEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun saveNote(note: LineNoteEntity)

    @Query("DELETE FROM line_notes WHERE lineKey = :lineKey")
    suspend fun deleteNote(lineKey: String)

    // App Settings
    @Query("SELECT * FROM app_settings WHERE id = 1")
    fun getSettings(): Flow<AppSettingsEntity?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun saveSettings(settings: AppSettingsEntity)
}
