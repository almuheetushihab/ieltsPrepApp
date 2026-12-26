package com.ieltsprep.app.ui.base

import com.ieltsprep.app.ui.navigation.Destination

/** One-time actions from a ViewModel to its screen. */
sealed interface UiEffect {
    data class Navigate(val destination: Destination) : UiEffect
    data object NavigateBack : UiEffect
    data class ShowMessage(val message: String) : UiEffect
}
