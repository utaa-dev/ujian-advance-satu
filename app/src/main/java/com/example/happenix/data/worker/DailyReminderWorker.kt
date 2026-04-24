package com.example.happenix.data.worker

import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.os.Build
import android.os.Bundle
import android.util.Log
import androidx.core.app.NotificationCompat
import androidx.navigation.NavDeepLinkBuilder
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.example.happenix.R
import com.example.happenix.data.remote.retrofit.ApiConfig
import com.example.happenix.ui.MainActivity
import com.example.happenix.ui.SettingPreferences
import com.example.happenix.ui.dataStore
import kotlinx.coroutines.flow.first
import java.net.URL

class DailyReminderWorker(context: Context, workerParams: WorkerParameters) :
    CoroutineWorker(context, workerParams) {

    companion object {
        private const val NOTIFICATION_ID = 1
        private const val CHANNEL_ID = "channel_01"
        private const val CHANNEL_NAME = "happenix channel"
        private const val TAG = "DailyReminderWorker"
    }

    override suspend fun doWork(): Result {
        val pref = SettingPreferences.getInstance(applicationContext.dataStore)
        val isReminderActive = pref.getReminderSetting().first()

        return if (isReminderActive) {
            getReminderEvent()
        } else {
            Log.d(TAG, "Reminder is inactive, skipping task.")
            Result.success()
        }
    }

    private suspend fun getReminderEvent(): Result {
        return try {
            val response = ApiConfig.getApiService().getReminderEvent(active = -1, limit = 1)
            val listEvents = response.listEvents
            if (!listEvents.isNullOrEmpty()) {
                val event = listEvents[0]
                showNotification(event.name, event.beginTime, event.imageLogo, event.id)
                Log.d(TAG, "Notification shown for event: ${event.name}")
            } else {
                Log.d(TAG, "No active events found.")
            }
            Result.success()
        } catch (e: Exception) {
            Log.e(TAG, "Error fetching event: ${e.message}")
            Result.success()
        }
    }

    private fun showNotification(title: String, message: String, imageUrl: String, eventId: Int) {
        val bundle = Bundle().apply {
            putInt("eventId", eventId)
        }

        val pendingIntent = NavDeepLinkBuilder(applicationContext)
            .setGraph(R.navigation.nav_controller)
            .setDestination(R.id.detailEventFragment)
            .setArguments(bundle)
            .setComponentName(MainActivity::class.java)
            .createPendingIntent()

        val bitmap = try {
            val url = URL(imageUrl)
            BitmapFactory.decodeStream(url.openConnection().getInputStream())
        } catch (e: Exception) {
            null
        }

        val notificationManager =
            applicationContext.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
        
        val notificationBuilder = NotificationCompat.Builder(applicationContext, CHANNEL_ID)
            .setSmallIcon(R.drawable.ic_upcoming)
            .setContentTitle(title)
            .setContentText(message)
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setContentIntent(pendingIntent)
            .setAutoCancel(true)
            .setDefaults(NotificationCompat.DEFAULT_ALL)

        if (bitmap != null) {
            notificationBuilder
                .setLargeIcon(bitmap)
                .setStyle(NotificationCompat.BigPictureStyle()
                    .bigPicture(bitmap)
                    .bigLargeIcon(null as Bitmap?))
        }

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel =
                NotificationChannel(CHANNEL_ID, CHANNEL_NAME, NotificationManager.IMPORTANCE_HIGH)
            notificationBuilder.setChannelId(CHANNEL_ID)
            notificationManager.createNotificationChannel(channel)
        }

        notificationManager.notify(NOTIFICATION_ID, notificationBuilder.build())
    }
}
