package com.maxdgf.randomuselessfact.appwidget.ui.screen


import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.glance.Button
import androidx.glance.GlanceModifier
import androidx.glance.GlanceTheme
import androidx.glance.ImageProvider
import androidx.glance.action.Action
import androidx.glance.appwidget.components.SquareIconButton
import androidx.glance.background
import androidx.glance.layout.Alignment
import androidx.glance.layout.Column
import androidx.glance.layout.Row
import androidx.glance.layout.Spacer
import androidx.glance.layout.height
import androidx.glance.layout.size
import androidx.glance.layout.width
import androidx.glance.preview.ExperimentalGlancePreviewApi
import androidx.glance.preview.Preview
import androidx.glance.semantics.semantics
import androidx.glance.semantics.testTag
import androidx.glance.text.FontWeight
import androidx.glance.text.TextStyle

import com.maxdgf.randomuselessfact.R
import com.maxdgf.randomuselessfact.appwidget.ui.component.ScrollableText


/** Creates the fact loading error screen.
 *
 * @param message error message text
 * @param showLoadLastLoadedFactButton if false, the show load last loaded button will not be shown
 * @param onShowLastLoadedFact the action to be performed when the load last loaded button is clicked
 * @param onRetry will be called when the retry button is clicked */
@Composable
fun FactLoadingErrorScreen(
    message: String,
    showLoadLastLoadedFactButton: Boolean,
    onShowLastLoadedFact: Action,
    onRetry: () -> Unit
) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        // Error message text field
        ScrollableText(
            containerModifier = GlanceModifier
                .defaultWeight()
                .background(colorProvider = GlanceTheme.colors.error),
            textModifier = GlanceModifier.semantics { testTag = "error_message_text" },
            text = "Fact not uploaded, please retry or load latest fact!\nError: $message",
            textStyle = TextStyle(
                color = GlanceTheme.colors.onError,
                fontWeight = FontWeight.Bold,
                fontSize = 12.sp
            )
        )

        Spacer(modifier = GlanceModifier.height(10.dp))

        Row { // Load last loaded fact button
            if (showLoadLastLoadedFactButton) {
                Button(
                    text = "last fact",
                    modifier = GlanceModifier.semantics { testTag = "show_last_fact_button" },
                    onClick = onShowLastLoadedFact
                )

                Spacer(
                    modifier = GlanceModifier
                        .width(5.dp)
                        .semantics { testTag = "show_last_fact_button_spacer" }
                )
            }

            // Retry button
            SquareIconButton(
                modifier = GlanceModifier
                    .size(40.dp)
                    .semantics { testTag = "retry_button" },
                imageProvider = ImageProvider(resId = R.drawable.baseline_refresh_24),
                contentDescription = "",
                onClick = onRetry
            )
        }
    }
}

@OptIn(ExperimentalGlancePreviewApi::class)
@Preview(
    widthDp = 250,
    heightDp = 150
)
@Composable
private fun FactLoadingErrorScreenPreview1() {
    FactLoadingErrorScreen(
        message = "Some error occurred.",
        showLoadLastLoadedFactButton = true,
        onShowLastLoadedFact = object : Action {},
        onRetry = {}
    )
}

@OptIn(ExperimentalGlancePreviewApi::class)
@Preview(
    widthDp = 250,
    heightDp = 150
)
@Composable
private fun FactLoadingErrorScreenPreview2() {
    FactLoadingErrorScreen(
        message = "Some error occurred.",
        showLoadLastLoadedFactButton = false,
        onShowLastLoadedFact = object : Action {},
        onRetry = {}
    )
}