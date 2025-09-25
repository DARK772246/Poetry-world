package com.example.quotesmotivation

import android.app.Application
import androidx.work.ExistingPeriodicWorkPolicy
import androidx.work.PeriodicWorkRequestBuilder
import androidx.work.WorkManager
import com.example.quotesmotivation.data.QuoteDatabase
import com.example.quotesmotivation.notification.DailyQuoteWorker
import java.util.concurrent.TimeUnit

class QuotesApp : Application() {
    
    val database by lazy { QuoteDatabase.getDatabase(this) }
    
    override fun onCreate() {
        super.onCreate()
        setupDailyQuoteNotification()
    }
    
    private fun setupDailyQuoteNotification() {
        val dailyQuoteRequest = PeriodicWorkRequestBuilder<DailyQuoteWorker>(
            24, TimeUnit.HOURS
        ).build()
        
        WorkManager.getInstance(this).enqueueUniquePeriodicWork(
            "daily_quote_notification",
            ExistingPeriodicWorkPolicy.KEEP,
            dailyQuoteRequest
        )
    }
}