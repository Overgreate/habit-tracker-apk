package com.habittracker.diary

import android.app.PendingIntent
import android.appwidget.AppWidgetManager
import android.appwidget.AppWidgetProvider
import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.widget.RemoteViews

class HabitWidgetProvider : AppWidgetProvider() {

    override fun onUpdate(
        context: Context,
        appWidgetManager: AppWidgetManager,
        appWidgetIds: IntArray
    ) {
        for (appWidgetId in appWidgetIds) {
            updateAppWidget(context, appWidgetManager, appWidgetId)
        }
    }

    override fun onReceive(context: Context, intent: Intent) {
        super.onReceive(context, intent)
        if (intent.action == ACTION_REFRESH_WIDGET) {
            updateAllWidgets(context)
        }
    }

    companion object {
        const val PREFS_NAME = "HabitTrackerPrefs"
        const val ACTION_REFRESH_WIDGET = "com.habittracker.diary.ACTION_REFRESH_WIDGET"

        fun updateAllWidgets(context: Context) {
            val manager = AppWidgetManager.getInstance(context)
            val ids = manager.getAppWidgetIds(ComponentName(context, HabitWidgetProvider::class.java))
            for (id in ids) {
                updateAppWidget(context, manager, id)
            }
        }

        fun updateAppWidget(
            context: Context,
            appWidgetManager: AppWidgetManager,
            appWidgetId: Int
        ) {
            val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
            val done = prefs.getInt("done", 0)
            val total = prefs.getInt("total", 5)
            val percent = prefs.getInt("percent", 0)
            val streak = prefs.getInt("streak", 0)
            val nextTitle = prefs.getString("nextTitle", "Boire 8 verres d'eau") ?: "Boire 8 verres d'eau"
            val nextEmoji = prefs.getString("nextEmoji", "💧") ?: "💧"

            val views = RemoteViews(context.packageName, R.layout.widget_habit_tracker)
            views.setTextViewText(R.id.widgetSubtitle, "$done / $total habitudes aujourd'hui ($percent%)")
            views.setTextViewText(R.id.widgetStreak, "🔥 ${streak}j")
            views.setProgressBar(R.id.widgetProgressBar, 100, percent, false)
            views.setTextViewText(R.id.widgetNextHabit, "$nextEmoji $nextTitle")

            val launchIntent = Intent(context, MainActivity::class.java).apply {
                flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP
            }
            val pendingIntent = PendingIntent.getActivity(
                context,
                0,
                launchIntent,
                PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
            )

            views.setOnClickPendingIntent(R.id.widgetRoot, pendingIntent)
            views.setOnClickPendingIntent(R.id.widgetOpenBtn, pendingIntent)

            appWidgetManager.updateAppWidget(appWidgetId, views)
        }
    }
}
