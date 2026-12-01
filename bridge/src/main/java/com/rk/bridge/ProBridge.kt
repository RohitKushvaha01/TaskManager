package com.rk.bridge

import android.app.Activity
import android.app.Application
import android.content.Context
import androidx.annotation.Keep
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState

@Keep
interface ProBridge {
    /**
     * Called once from Application.onCreate.
     *
     * Implementations are expected to bootstrap everything the Pro build needs
     * (billing, and the whole ad stack) from here, so the open source side
     * never has to know about it.
     */
    fun initApp(app: Application, launchPurchaseUiCallback: () -> Unit, onPurchaseCallback: () -> Unit)
    fun launchPurchase(activity: Activity)
    suspend fun getProVersionPrice(): String?

    fun isPro(): MutableState<Boolean>
    fun isPending(): MutableState<Boolean>

    fun isNotificationServiceRunning(): MutableState<Boolean>
    fun updatePurchaseStatus()

    fun launchNotificationService(context: Context)
    fun stopNotificationService(context: Context)

    @Composable
    fun NetScreen()

    @Composable
    fun BatteryScreen()

    // ── Monetisation ────────────────────────────────────────────────────────
    // The open source build has no bridge at all, so every call site below is
    // simply skipped there. All policy lives behind these four methods.

    /** A natural break in the user's flow where a full screen ad may appear. */
    fun onAdBreakpoint(breakpoint: String)

    /** True when a consent/privacy-options entry must be reachable in settings. */
    fun isAdPrivacyOptionsRequired(): Boolean

    /**
     * True when this build is actually configured to serve ads.
     *
     * Used to gate the "no ads" benefit on the Pro screens: advertising it in a
     * build where ad unit ids are still empty would be a false claim.
     */
    fun isAdSupported(): Boolean

    /** Opens the GDPR/CCPA privacy options form. */
    fun showAdPrivacyOptions(activity: Activity)
}

/** Break points reported to [ProBridge.onAdBreakpoint]. */
object AdBreakpoint {
    const val PROCESS_KILLED = "process_killed"
}
