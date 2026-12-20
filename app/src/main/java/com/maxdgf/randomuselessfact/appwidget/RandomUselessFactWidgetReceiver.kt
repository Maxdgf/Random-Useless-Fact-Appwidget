package com.maxdgf.randomuselessfact.appwidget

import androidx.glance.appwidget.GlanceAppWidget
import androidx.glance.appwidget.GlanceAppWidgetReceiver
import com.maxdgf.randomuselessfact.appwidget.ui.RandomFactWidget

class RandomUselessFactWidgetReceiver : GlanceAppWidgetReceiver() {
    override val glanceAppWidget: GlanceAppWidget
        get() = RandomFactWidget() // provide glance appwidget
}