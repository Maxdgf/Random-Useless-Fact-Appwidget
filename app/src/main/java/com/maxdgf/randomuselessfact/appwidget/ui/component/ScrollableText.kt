package com.maxdgf.randomuselessfact.appwidget.ui.component


import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

import androidx.glance.GlanceModifier
import androidx.glance.GlanceTheme
import androidx.glance.appwidget.cornerRadius
import androidx.glance.appwidget.lazy.LazyColumn
import androidx.glance.background
import androidx.glance.layout.Alignment
import androidx.glance.layout.Box
import androidx.glance.layout.padding
import androidx.glance.preview.ExperimentalGlancePreviewApi
import androidx.glance.preview.Preview
import androidx.glance.text.FontWeight
import androidx.glance.text.Text
import androidx.glance.text.TextStyle


/** Creates a vertically scrollable frame with text.
 *
 * @param containerModifier container's Glance modifier
 * @param textModifier text's Glance modifier
 * @param text text to be displayed
 * @param textStyle configuration for the text */
@Composable
fun ScrollableText(
    containerModifier: GlanceModifier,
    textModifier: GlanceModifier,
    text: String,
    textStyle: TextStyle
) {
    Box(
        modifier = containerModifier
            .padding(all = 5.dp)
            .cornerRadius(radius = 15.dp),
        contentAlignment = Alignment.Center
    ) {
        LazyColumn(horizontalAlignment = Alignment.CenterHorizontally) {
            item {
                Text(
                    modifier = textModifier,
                    text = text,
                    style = textStyle
                )
            }
        }
    }
}

@OptIn(ExperimentalGlancePreviewApi::class)
@Preview(
    widthDp = 150,
    heightDp = 80
)
@Composable
private fun ScrollableTextPreview() {
    ScrollableText(
        containerModifier = GlanceModifier
            .background(colorProvider = GlanceTheme.colors.secondary),
        textModifier = GlanceModifier,
        text = "Some text\n1 line\n2 line\n3 line\n5 line\n6 line",
        textStyle = TextStyle(
            color = GlanceTheme.colors.onSecondary,
            fontWeight = FontWeight.Medium,
            fontSize = 12.sp
        )
    )
}