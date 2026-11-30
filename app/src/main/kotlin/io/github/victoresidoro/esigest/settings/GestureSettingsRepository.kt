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

package io.github.victoresidoro.esigest.settings

import android.content.Context
import android.content.pm.ApplicationInfo
import android.provider.Settings
import androidx.datastore.core.DataStore
import androidx.datastore.core.handlers.ReplaceFileCorruptionHandler
import androidx.datastore.preferences.core.MutablePreferences
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.emptyPreferences
import androidx.datastore.preferences.core.floatPreferencesKey
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.longPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import io.github.victoresidoro.esigest.gesture.EdgeAnimation
import io.github.victoresidoro.esigest.gesture.GestureConfiguration
import io.github.victoresidoro.esigest.gesture.HapticStrength
import io.github.victoresidoro.esigest.gesture.RecentsMode
import io.github.victoresidoro.esigest.gesture.SettingsLimits
import io.github.victoresidoro.esigest.gesture.SidePosition
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map

// A damaged file (a power cut in the middle of a write) reads as empty, so the defaults apply
// instead of every reader throwing until the app data is cleared.
private val Context.gestureStore: DataStore<Preferences> by preferencesDataStore(
    name = "gesture_configuration",
    corruptionHandler = ReplaceFileCorruptionHandler { emptyPreferences() },
)

/** Saves [GestureConfiguration]. A key that was never written reads as the class's own default. */
class GestureSettingsRepository(private val context: Context) {

    val configuration: Flow<GestureConfiguration> = context.gestureStore.data.map(::decode)

    suspend fun read(): GestureConfiguration = configuration.first()

    suspend fun update(change: (GestureConfiguration) -> GestureConfiguration) {
        val next = change(read())
        context.gestureStore.edit { it.encode(next) }
    }

    private fun MutablePreferences.encode(c: GestureConfiguration) {
        this[EDGE_WIDTH_DP] = c.edgeThicknessDp
        this[SIDE_MIN_DISTANCE_DP] = c.sideSwipeLengthDp
        this[BOTTOM_MIN_DISTANCE_DP] = c.bottomSwipeLengthDp
        this[MAX_ARM_DURATION_MS] = c.swipeStartWindowMs
        this[RECENTS_HOLD_MS] = c.recentsWaitMs
        this[HOLD_STILLNESS_DP] = c.stillRadiusDp
        this[OFF_AXIS_TOLERANCE] = c.slantAllowance
        this[APP_SWITCH] = c.switchAppsOn
        this[LEFT_EDGE_BACK] = c.backFromLeft
        this[RIGHT_EDGE_BACK] = c.backFromRight
        this[HAPTIC_FEEDBACK] = c.vibrationOn
        this[HAPTIC_STRENGTH] = c.vibrationStrength.name
        this[HAPTIC_CONFIRM] = c.vibrationConfirmOn
        this[EDGE_ANIMATION] = c.edgeShape.name
        this[SIDE_LENGTH_PERCENT] = c.sideCoverPercent
        this[SIDE_POSITION] = c.sidePlacement.name
        this[CIRCLE_TO_SEARCH] = c.circleToSearchEnabled
        this[CIRCLE_TO_SEARCH_HOLD_MS] = c.circleToSearchHoldMs
        this[CIRCLE_TO_SEARCH_SYSTEM_TIMING] = c.circleToSearchFollowsSystemTiming
        this[PAUSE_IN_APPS] = c.pauseInAppsEnabled
        this[PAUSE_APPS] = c.pauseApps
        this[RECENTS_MODE] = c.recentsMode.name
        this[RECENTS_EXIT_TRANSITION_SCALE] = c.recentsExitTransitionScale
        this[RECENTS_EXIT_WINDOW_SCALE] = c.recentsExitWindowScale
    }

    private fun decode(saved: Preferences): GestureConfiguration {
        val d = GestureConfiguration()
        return GestureConfiguration(
            edgeThicknessDp = saved[EDGE_WIDTH_DP] ?: d.edgeThicknessDp,
            sideSwipeLengthDp = saved[SIDE_MIN_DISTANCE_DP] ?: d.sideSwipeLengthDp,
            bottomSwipeLengthDp = saved[BOTTOM_MIN_DISTANCE_DP] ?: d.bottomSwipeLengthDp,
            swipeStartWindowMs = saved[MAX_ARM_DURATION_MS] ?: d.swipeStartWindowMs,
            recentsWaitMs = testOverride(RECENTS_HOLD_OVERRIDE)?.toLongOrNull()
                ?: saved[RECENTS_HOLD_MS] ?: d.recentsWaitMs,
            stillRadiusDp = saved[HOLD_STILLNESS_DP] ?: d.stillRadiusDp,
            slantAllowance = saved[OFF_AXIS_TOLERANCE] ?: d.slantAllowance,
            switchAppsOn = testOverride(APP_SWITCH_OVERRIDE)?.let(::isTruthy)
                ?: saved[APP_SWITCH] ?: d.switchAppsOn,
            backFromLeft = saved[LEFT_EDGE_BACK] ?: d.backFromLeft,
            backFromRight = saved[RIGHT_EDGE_BACK] ?: d.backFromRight,
            vibrationOn = saved[HAPTIC_FEEDBACK] ?: d.vibrationOn,
            vibrationStrength = namedIn(HapticStrength.entries, saved[HAPTIC_STRENGTH]) ?: d.vibrationStrength,
            vibrationConfirmOn = saved[HAPTIC_CONFIRM] ?: d.vibrationConfirmOn,
            edgeShape = namedIn(EdgeAnimation.entries, saved[EDGE_ANIMATION]) ?: d.edgeShape,
            sideCoverPercent = (saved[SIDE_LENGTH_PERCENT] ?: d.sideCoverPercent)
                .coerceIn(SettingsLimits.SIDE_LENGTH_PERCENT),
            sidePlacement = namedIn(SidePosition.entries, saved[SIDE_POSITION]) ?: d.sidePlacement,
            circleToSearchEnabled = saved[CIRCLE_TO_SEARCH] ?: d.circleToSearchEnabled,
            circleToSearchHoldMs = saved[CIRCLE_TO_SEARCH_HOLD_MS] ?: d.circleToSearchHoldMs,
            circleToSearchFollowsSystemTiming =
                saved[CIRCLE_TO_SEARCH_SYSTEM_TIMING] ?: d.circleToSearchFollowsSystemTiming,
            pauseInAppsEnabled = saved[PAUSE_IN_APPS] ?: d.pauseInAppsEnabled,
            // A saved empty set is a list the user emptied, so it is not the same as no list.
            pauseApps = saved[PAUSE_APPS] ?: d.pauseApps,
            recentsMode = namedIn(RecentsMode.entries, saved[RECENTS_MODE]) ?: d.recentsMode,
            recentsExitTransitionScale = (saved[RECENTS_EXIT_TRANSITION_SCALE] ?: d.recentsExitTransitionScale)
                .coerceIn(SettingsLimits.RECENTS_EXIT_SCALE),
            recentsExitWindowScale = (saved[RECENTS_EXIT_WINDOW_SCALE] ?: d.recentsExitWindowScale)
                .coerceIn(SettingsLimits.RECENTS_EXIT_SCALE),
        )
    }

    /** An unknown or missing name gives null, so the caller falls back instead of failing. */
    private fun <T : Enum<T>> namedIn(values: List<T>, name: String?): T? =
        values.firstOrNull { it.name == name }

    private fun isTruthy(text: String) = text == "1" || text.equals("true", ignoreCase = true)

    /**
     * A hook for the emulator suite, which cannot tap a Compose switch or deliver a touch stream
     * without gaps (a stalled input would read a swipe as a hold). It reads a global setting, and
     * only in a debuggable build, so a release APK never looks.
     */
    private fun testOverride(name: String): String? {
        if (context.applicationInfo.flags and ApplicationInfo.FLAG_DEBUGGABLE == 0) return null
        return runCatching { Settings.Global.getString(context.contentResolver, name) }.getOrNull()
    }

    private companion object {
        const val RECENTS_HOLD_OVERRIDE = "esigest_recents_hold_ms"
        const val APP_SWITCH_OVERRIDE = "esigest_app_switch"

        // The key names are what is on disk. They must not change.
        val EDGE_WIDTH_DP = floatPreferencesKey("edge_width_dp")
        val SIDE_MIN_DISTANCE_DP = floatPreferencesKey("side_minimum_swipe_distance_dp")
        val BOTTOM_MIN_DISTANCE_DP = floatPreferencesKey("bottom_minimum_swipe_distance_dp")
        val MAX_ARM_DURATION_MS = longPreferencesKey("maximum_arm_duration_ms")
        val RECENTS_HOLD_MS = longPreferencesKey("recents_hold_ms")
        val HOLD_STILLNESS_DP = floatPreferencesKey("hold_stillness_dp")
        val OFF_AXIS_TOLERANCE = floatPreferencesKey("off_axis_tolerance_ratio")
        val APP_SWITCH = booleanPreferencesKey("app_switch_enabled")
        val LEFT_EDGE_BACK = booleanPreferencesKey("left_edge_back_enabled")
        val RIGHT_EDGE_BACK = booleanPreferencesKey("right_edge_back_enabled")
        val HAPTIC_FEEDBACK = booleanPreferencesKey("haptic_feedback_enabled")
        val HAPTIC_STRENGTH = stringPreferencesKey("haptic_strength")
        val HAPTIC_CONFIRM = booleanPreferencesKey("haptic_confirm_enabled")
        val EDGE_ANIMATION = stringPreferencesKey("edge_animation")
        val SIDE_LENGTH_PERCENT = intPreferencesKey("side_length_percent")
        val SIDE_POSITION = stringPreferencesKey("side_position")
        val CIRCLE_TO_SEARCH = booleanPreferencesKey("circle_to_search_enabled")
        val CIRCLE_TO_SEARCH_HOLD_MS = longPreferencesKey("circle_to_search_hold_ms")
        val CIRCLE_TO_SEARCH_SYSTEM_TIMING = booleanPreferencesKey("circle_to_search_follows_system_timing")
        val PAUSE_IN_APPS = booleanPreferencesKey("pause_in_apps_enabled")
        val PAUSE_APPS = stringSetPreferencesKey("pause_apps")
        val RECENTS_MODE = stringPreferencesKey("recents_mode")
        val RECENTS_EXIT_TRANSITION_SCALE = floatPreferencesKey("recents_exit_transition_scale")
        val RECENTS_EXIT_WINDOW_SCALE = floatPreferencesKey("recents_exit_window_scale")
    }
}
