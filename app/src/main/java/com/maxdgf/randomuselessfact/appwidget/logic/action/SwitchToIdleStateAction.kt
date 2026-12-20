package com.maxdgf.randomuselessfact.appwidget.logic.action


import android.content.Context

import androidx.glance.GlanceId
import androidx.glance.action.ActionParameters
import androidx.glance.appwidget.action.ActionCallback
import androidx.glance.appwidget.state.updateAppWidgetState

import com.maxdgf.randomuselessfact.appwidget.state.FactRequestResult.requestState
import com.maxdgf.randomuselessfact.appwidget.state.FactRequestResult.setRequestState
import com.maxdgf.randomuselessfact.appwidget.state.event.FactRequestState
import com.maxdgf.randomuselessfact.appwidget.ui.RandomFactWidget


/** Glance appwidget action callback which updates
 * state of requesting random fact to `IDLE`.
 * @see com.maxdgf.randomuselessfact.appwidget.state.event.FactRequestState */
class SwitchToIdleStateAction : ActionCallback {
    override suspend fun onAction(context: Context, glanceId: GlanceId, parameters: ActionParameters) {
        var isUpdated = true

        // update Glance appwidget state
        updateAppWidgetState(context, glanceId) { preferences ->
            if (preferences.requestState != FactRequestState.IDLE)
                preferences.setRequestState(FactRequestState.IDLE) // set IDLE state to preference
            else isUpdated = false
        }

        if (isUpdated)
            RandomFactWidget().update(context, glanceId) // update Glance appwidget
    }
}