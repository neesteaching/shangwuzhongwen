package com.example.service

import android.content.Context
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters

class DailyQuizWorker(
    appContext: Context,
    params: WorkerParameters
) : CoroutineWorker(appContext, params) {

    override suspend fun doWork(): Result {
        DailyQuizNotificationHelper.showDailyQuizNotification(applicationContext)
        return Result.success()
    }
}
