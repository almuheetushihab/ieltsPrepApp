package com.ieltsprep.app.data.reminder

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import androidx.annotation.CallSuper

/**
 * Workaround for Kotlin + Hilt @AndroidEntryPoint BroadcastReceiver:
 * BroadcastReceiver.onReceive is abstract, so Kotlin forbids calling super.onReceive() directly.
 */
abstract class HiltBroadcastReceiver : BroadcastReceiver() {
    @CallSuper
    override fun onReceive(context: Context, intent: Intent) {
        // Hilt injects fields before the body of the subclass's onReceive runs.
    }
}
