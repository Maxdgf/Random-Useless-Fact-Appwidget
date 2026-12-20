package com.maxdgf.randomuselessfact.appwidget.ui


import android.content.Context

import androidx.compose.ui.unit.dp
import androidx.datastore.preferences.core.Preferences
import androidx.glance.GlanceId
import androidx.glance.GlanceModifier
import androidx.glance.GlanceTheme
import androidx.glance.appwidget.GlanceAppWidget
import androidx.glance.appwidget.GlanceAppWidgetManager
import androidx.glance.appwidget.action.actionRunCallback
import androidx.glance.appwidget.provideContent
import androidx.glance.appwidget.state.getAppWidgetState
import androidx.glance.background
import androidx.glance.currentState
import androidx.glance.layout.Alignment
import androidx.glance.layout.Box
import androidx.glance.layout.fillMaxSize
import androidx.glance.layout.padding
import androidx.work.Data
import androidx.work.ExistingWorkPolicy
import androidx.work.OneTimeWorkRequest
import androidx.work.WorkManager

import com.maxdgf.randomuselessfact.appwidget.ui.theme.RandomFactWidgetTheme
import com.maxdgf.randomuselessfact.appwidget.logic.action.SwitchToIdleStateAction
import com.maxdgf.randomuselessfact.appwidget.logic.work.RandomFactWorker
import com.maxdgf.randomuselessfact.appwidget.state.FactData.source
import com.maxdgf.randomuselessfact.appwidget.state.FactData.text
import com.maxdgf.randomuselessfact.appwidget.state.FactRequestResult.errorMessage
import com.maxdgf.randomuselessfact.appwidget.state.FactRequestResult.requestState
import com.maxdgf.randomuselessfact.appwidget.state.event.FactRequestState
import com.maxdgf.randomuselessfact.appwidget.ui.screen.FactLoadingErrorScreen
import com.maxdgf.randomuselessfact.appwidget.ui.screen.FactLoadingScreen
import com.maxdgf.randomuselessfact.appwidget.ui.screen.RandomUselessFactWidgetScreen


class RandomFactWidget : GlanceAppWidget() {
    /** Enqueues work of requesting random fact by API.
     * @param context glance appwidget context
     * @param id glance appwidget id */
    private fun enqueueFactDownloadWork(context: Context, id: GlanceId) {
        // get glance widget id int
        val widgetIdInt = GlanceAppWidgetManager(context).getAppWidgetId(id)

        // build work request
        val workerRequest = OneTimeWorkRequest.Builder(RandomFactWorker::class)
            .setInputData(
                Data.Builder()
                    .putInt("glance_appwidget_id", widgetIdInt) // put glance appwidget id int
                    .build()
            )
            .build()

        // enqueue work with unique name
        WorkManager.getInstance(context)
            .enqueueUniqueWork("glance_appwidget_work_$widgetIdInt", ExistingWorkPolicy.KEEP, workerRequest)
    }

    override suspend fun provideGlance(context: Context, id: GlanceId) {
        val preferences = getAppWidgetState<Preferences>(context, id) // get appwidget preferences

        val currentFact = preferences.text // get current fact's text
        val factSourceName = preferences.source // get current fact's source name

        // check current fact's data
        // if current fact's data is not exists, request fact
        if (currentFact == null && factSourceName == null)
            enqueueFactDownloadWork(context, id)

        provideContent {
            GlanceTheme(colors = RandomFactWidgetTheme.colors) {
                Box(
                    modifier = GlanceModifier
                        .fillMaxSize()
                        .padding(all = 7.dp)
                        .background(colorProvider = GlanceTheme.colors.surface),
                    contentAlignment = Alignment.Center
                ) {
                    val preferences = currentState<Preferences>()

                    val factRequestState = preferences.requestState // get fact request state

                    val currentFact = preferences.text // current fact's text
                    val sourceName = preferences.source // current fact's source name

                    // match screens with fact request state
                    when (factRequestState) {
                        FactRequestState.RUNNING -> FactLoadingScreen()

                        FactRequestState.SUCCESS, FactRequestState.IDLE -> {
                            RandomUselessFactWidgetScreen(
                                factText = currentFact ?: "???",
                                factSource = sourceName ?: "Fact not loaded, try refresh now.",
                                onRefreshFact = { enqueueFactDownloadWork(context, id) }
                            )
                        }

                        FactRequestState.FAILURE -> {
                            FactLoadingErrorScreen(
                                message = preferences.errorMessage,
                                showLoadLastLoadedFactButton = currentFact != null && sourceName != null,
                                onShowLastLoadedFact = actionRunCallback<SwitchToIdleStateAction>(),
                                onRetry = { enqueueFactDownloadWork(context, id) }
                            )
                        }
                    }
                }
            }
        }
    }

    override suspend fun onDelete(context: Context, glanceId: GlanceId) {
        val widgetIdInt = GlanceAppWidgetManager(context).getAppWidgetId(glanceId) // get Glance widget's id int
        WorkManager.getInstance(context).cancelUniqueWork("glance_appwidget_work_$widgetIdInt") // cancel work by unique name
    }
}