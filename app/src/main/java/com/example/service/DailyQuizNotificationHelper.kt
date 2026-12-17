package com.example.service

import android.Manifest
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import androidx.core.content.ContextCompat
import com.example.MainActivity
import com.example.R
import com.example.data.LessonRepositoryProvider

object DailyQuizNotificationHelper {

    const val CHANNEL_ID = "daily_quiz_channel"
    const val NOTIFICATION_ID = 1001
    const val EXTRA_OPEN_DAILY_QUIZ = "extra_open_daily_quiz"

    fun ensureChannel(context: Context) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                CHANNEL_ID,
                "每日商务汉语速测提醒",
                NotificationManager.IMPORTANCE_DEFAULT
            ).apply {
                description = "Daily quick quiz reminders with Business Chinese vocabulary, pinyin, and idioms."
            }
            val manager = context.getSystemService(Context.NOTIFICATION_SERVICE) as? NotificationManager
            manager?.createNotificationChannel(channel)
        }
    }

    fun hasNotificationPermission(context: Context): Boolean {
        return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            ContextCompat.checkSelfPermission(
                context,
                Manifest.permission.POST_NOTIFICATIONS
            ) == PackageManager.PERMISSION_GRANTED
        } else {
            true
        }
    }

    fun showDailyQuizNotification(context: Context): Boolean {
        if (!hasNotificationPermission(context)) {
            return false
        }

        ensureChannel(context)

        val teaser = LessonRepositoryProvider.generateDailyQuickQuiz(1).firstOrNull()
        val bodyText = if (teaser != null) {
            val preview = teaser.prompt.replace("\n", " ").take(68)
            "$preview — 点击立即作答并查看拼音与释义"
        } else {
            "今日 5 道独立商务汉语速测已备好，含完整拼音与词义解析，快来打卡吧！"
        }

        val intent = Intent(context, MainActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
            putExtra(EXTRA_OPEN_DAILY_QUIZ, true)
        }

        val pendingFlags = PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        val pendingIntent = PendingIntent.getActivity(context, NOTIFICATION_ID, intent, pendingFlags)

        val notification = NotificationCompat.Builder(context, CHANNEL_ID)
            .setSmallIcon(R.drawable.ic_quiz_notification)
            .setContentTitle("🌿 每日商务汉语速测 · Daily Quick Quiz")
            .setContentText(bodyText)
            .setStyle(NotificationCompat.BigTextStyle().bigText(bodyText))
            .setPriority(NotificationCompat.PRIORITY_DEFAULT)
            .setAutoCancel(true)
            .setContentIntent(pendingIntent)
            .build()

        return try {
            NotificationManagerCompat.from(context).notify(NOTIFICATION_ID, notification)
            true
        } catch (_: SecurityException) {
            false
        }
    }
}
