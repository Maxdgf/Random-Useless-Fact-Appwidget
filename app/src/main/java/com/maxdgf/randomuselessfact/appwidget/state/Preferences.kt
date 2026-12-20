package com.maxdgf.randomuselessfact.appwidget.state


import androidx.datastore.preferences.core.MutablePreferences
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.stringPreferencesKey

import com.maxdgf.randomuselessfact.appwidget.parseEnumByNameOrDefault
import com.maxdgf.randomuselessfact.appwidget.state.event.FactRequestState


object FactData {
    private val _text = stringPreferencesKey("fact_text")
    private val _source = stringPreferencesKey("fact_source_name")


    val Preferences.text: String?
        get() = this[_text]

    val Preferences.source: String?
        get() = this[_source]

    fun MutablePreferences.setText(text: String) {
        this[_text] = text
    }

    fun MutablePreferences.setSource(source: String) {
        this[_source] = source
    }
}

object FactRequestResult {
    private val _requestState = stringPreferencesKey("fact_request_state")
    private val _errorMessage = stringPreferencesKey("fact_request_error_message")


    val Preferences.requestState: FactRequestState
        get() = parseEnumByNameOrDefault<FactRequestState>(this[_requestState], FactRequestState.RUNNING)

    val Preferences.errorMessage: String
        get() = this[_errorMessage] ?: "Unknown error."

    fun MutablePreferences.setRequestState(state: FactRequestState) {
        this[_requestState] = state.name
    }

    fun MutablePreferences.setErrorMessage(message: String) {
        this[_errorMessage] = message
    }

    fun MutablePreferences.clearErrorMessage() {
        this[_errorMessage] = ""
    }
}