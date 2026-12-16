package com.istudio.runora.auth.presentation.login

import com.istudio.runora.core.presentation.ui.UiText

sealed interface LoginEvent {
    data class Error(val error: UiText): LoginEvent
    data object LoginSuccess: LoginEvent
}