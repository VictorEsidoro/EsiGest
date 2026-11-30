// Copyright (C) 2026  Victor Eduardo (@victoresidoro)
//
// This file is part of EsiGest.
//
// This program is free software: you can redistribute it and/or modify
// it under the terms of the GNU General Public License as published by
// the Free Software Foundation, either version 3 of the License, or
// (at your option) any later version.
//
// This program is distributed in the hope that it will be useful,
// but WITHOUT ANY WARRANTY; without even the implied warranty of
// MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
// GNU General Public License for more details.
//
// You should have received a copy of the GNU General Public License
// along with this program.  If not, see <https://www.gnu.org/licenses/>.

package io.github.victoresidoro.esigest.service

import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Handler
import android.os.HandlerThread
import android.os.SystemClock
import android.provider.Settings
import io.github.victoresidoro.esigest.diagnostics.Trace
import io.github.victoresidoro.esigest.navigation.SystemNavigation
import io.github.victoresidoro.esigest.setup.SecureSettingsAccess

/**
 * Hides the "app inside another app" flash when an app is picked from Recents while a third-party
 * launcher is the default Home (ADB mode only).
 *
 * With another launcher as Home, the HyperOS launcher opens Recents as an ordinary activity and
 * never starts the recents animation, so picking a card is played by the stock task transition,
 * which shows the two apps stacked. The scales that drive that transition are lowered (to the
 * values chosen in the app, 0 by default) only while Recents is open and put back as soon as
 * another app is in front.
 *
 * The scales are global settings, so everything here is built to give them back: the originals
 * are written to disk before the first change, a timeout ends any session, and a service that
 * starts again restores what an earlier run left behind.
 */
internal class RecentsExitGuard(
    context: Context,
    private val handler: Handler,
    private val pause: () -> PauseController?,
) {
    private val context = context.applicationContext
    private val preferences = this.context.getSharedPreferences(FILE, Context.MODE_PRIVATE)

    @Volatile private var active = false
    @Volatile private var scaled = false

    /**
     * Every write to the system settings goes through this one thread, in order: a slow
     * settings provider must never hold up the service's main thread, and the system with it.
     */
    private val io = Handler(HandlerThread("esigest-recents-guard").apply { start() }.looper)
    private var openedAtMs = 0L
    private var transitionScale = 0f
    private var windowScale = 0f
    private val finish = Runnable { end("window left Recents") }
    private val timeout = Runnable { end("timeout") }

    /** A run that died with the scales at 0 leaves the originals on disk: put them back. */
    fun restoreLeftovers() {
        io.post {
            if (preferences.getBoolean(KEY_PENDING, false)) restoreOriginals("left over from an earlier run")
        }
    }

    /**
     * Recents was just asked for through EsiGest. [transition] and [window] are the scales used
     * while it is open, as chosen in the app.
     */
    fun recentsOpened(transition: Float, window: Float) {
        if (!worthwhile()) return
        transitionScale = transition
        windowScale = window
        if (!active) {
            active = true
            pause()?.holdWide(true)
        }
        openedAtMs = SystemClock.uptimeMillis()
        handler.removeCallbacks(finish)
        handler.removeCallbacks(timeout)
        // At once: a card tapped right after Recents opens must already find the scale lowered.
        io.post {
            saveOriginals()
            setScales()
        }
        handler.postDelayed(timeout, SESSION_MAX_MS)
    }

    /**
     * A window came to the front. Recents itself is made of several windows (the launcher, its
     * app search panel, the Google search bar), so those never end it; any other app does.
     */
    fun windowShown(packageName: String) {
        if (!active) return
        if (packageName in RECENTS_PARTS || packageName in IGNORED) return
        // Windows that come up with Recents itself, or the app it was opened over still
        // settling, are not the user leaving.
        val sinceOpen = SystemClock.uptimeMillis() - openedAtMs
        if (sinceOpen < ENTRY_SETTLE_MS) return
        if (packageName in ENTRY_WINDOWS && sinceOpen < ENTRY_MS) return
        if (!scaled) {
            // The write failed: nothing to hide, nothing to undo.
            end("left before scaling")
            return
        }
        handler.removeCallbacks(finish)
        handler.postDelayed(finish, RESTORE_DELAY_MS)
    }

    fun stop() {
        if (active) end("service stopped")
    }

    private fun end(reason: String) {
        handler.removeCallbacks(finish)
        handler.removeCallbacks(timeout)
        active = false
        pause()?.holdWide(false)
        io.post {
            if (scaled || preferences.getBoolean(KEY_PENDING, false)) restoreOriginals(reason)
        }
    }

    private fun worthwhile(): Boolean =
        SecureSettingsAccess.canWrite(context) &&
            SystemNavigation.onXiaomiRom() &&
            defaultHome()?.let { it != SYSTEM_LAUNCHER } == true

    private fun defaultHome(): String? {
        val home = Intent(Intent.ACTION_MAIN).addCategory(Intent.CATEGORY_HOME)
        return context.packageManager.resolveActivity(home, PackageManager.MATCH_DEFAULT_ONLY)
            ?.activityInfo?.packageName
    }

    private fun saveOriginals() {
        // Never overwrite saved originals with the zeros of a session that did not finish.
        if (preferences.getBoolean(KEY_PENDING, false)) return
        preferences.edit()
            .putFloat(KEY_TRANSITION, read(Settings.Global.TRANSITION_ANIMATION_SCALE))
            .putFloat(KEY_WINDOW, read(Settings.Global.WINDOW_ANIMATION_SCALE))
            .putBoolean(KEY_PENDING, true)
            .commit()
    }

    private fun read(key: String): Float =
        runCatching { Settings.Global.getFloat(context.contentResolver, key) }.getOrDefault(1f)

    /** A write per value that really changes: the system reacts to each one. */
    private fun put(key: String, value: Float) {
        if (read(key) != value) Settings.Global.putFloat(context.contentResolver, key, value)
    }

    private fun setScales() {
        if (!active) return
        val written = runCatching {
            put(Settings.Global.TRANSITION_ANIMATION_SCALE, transitionScale)
            put(Settings.Global.WINDOW_ANIMATION_SCALE, windowScale)
            true
        }.getOrDefault(false)
        scaled = written
        Trace.note("recents exit guard: scales set to $transitionScale/$windowScale -> $written")
    }

    private fun restoreOriginals(reason: String) {
        val transition = preferences.getFloat(KEY_TRANSITION, 1f)
        val window = preferences.getFloat(KEY_WINDOW, 1f)
        val written = runCatching {
            put(Settings.Global.TRANSITION_ANIMATION_SCALE, transition)
            put(Settings.Global.WINDOW_ANIMATION_SCALE, window)
            true
        }.getOrDefault(false)
        scaled = false
        // Kept on disk when the write failed, so the next start tries again.
        if (written) preferences.edit().putBoolean(KEY_PENDING, false).commit()
        Trace.note("recents exit guard: scales back to $transition/$window ($reason) -> $written")
    }

    private companion object {
        const val FILE = "recents_exit_guard"
        const val KEY_PENDING = "pending"
        const val KEY_TRANSITION = "transition"
        const val KEY_WINDOW = "window"
        const val SYSTEM_LAUNCHER = "com.mi.android.globallauncher"
        /** Seen in the trace as soon as HyperOS Recents opens: the launcher and its app search. */
        val RECENTS_PARTS = setOf(SYSTEM_LAUNCHER, "com.mi.appfinder", "com.miui.home")
        /** Also comes up with Recents, but is an app the user may pick, so it counts once scaled. */
        val ENTRY_WINDOWS = setOf("com.google.android.googlequicksearchbox")
        val IGNORED = setOf("com.android.systemui", "android")
        const val ENTRY_SETTLE_MS = 300L
        const val ENTRY_MS = 800L
        const val RESTORE_DELAY_MS = 600L
        const val SESSION_MAX_MS = 90_000L
    }
}
