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

import io.github.victoresidoro.esigest.gesture.EdgeAnimation
import io.github.victoresidoro.esigest.gesture.GestureConfiguration
import io.github.victoresidoro.esigest.gesture.HapticStrength
import io.github.victoresidoro.esigest.gesture.RecentsMode
import io.github.victoresidoro.esigest.gesture.SidePosition
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Test

class SettingsBackupTest {

    @Test
    fun `a round trip keeps every setting`() {
        val original = GestureConfiguration(
            edgeThicknessDp = 30f,
            sideSwipeLengthDp = 40f,
            bottomSwipeLengthDp = 15f,
            swipeStartWindowMs = 1500L,
            recentsWaitMs = 200L,
            stillRadiusDp = 20f,
            slantAllowance = 0.8f,
            switchAppsOn = true,
            backFromLeft = false,
            backFromRight = true,
            vibrationOn = false,
            vibrationStrength = HapticStrength.Strong,
            vibrationConfirmOn = true,
            edgeShape = EdgeAnimation.Lens,
            sideCoverPercent = 60,
            sidePlacement = SidePosition.Bottom,
            circleToSearchEnabled = true,
            circleToSearchHoldMs = 500L,
            circleToSearchFollowsSystemTiming = false,
            pauseInAppsEnabled = false,
            pauseApps = setOf("com.example.bank", "br.com.other.bank"),
            recentsMode = RecentsMode.SystemQuickExit,
            recentsExitTransitionScale = 0.2f,
            recentsExitWindowScale = 1f,
        )

        val decoded = SettingsBackup.decode(SettingsBackup.encode(original))

        assertNotNull(decoded)
        assertEquals(original, decoded!!.configuration)
        assertEquals(0, decoded.ignored)
    }

    @Test
    fun `an out of range side length is skipped and counted`() {
        val decoded = SettingsBackup.decode("format=1\nside_length_percent=5\nside_position=Sideways\n")

        assertNotNull(decoded)
        assertEquals(GestureConfiguration().sideCoverPercent, decoded!!.configuration.sideCoverPercent)
        assertEquals(GestureConfiguration().sidePlacement, decoded.configuration.sidePlacement)
        assertEquals(2, decoded.ignored)
    }

    @Test
    fun `text that is not a settings file is refused`() {
        assertNull(SettingsBackup.decode("hello world"))
        assertNull(SettingsBackup.decode(""))
        assertNull(SettingsBackup.decode("edge_width_dp=30.0"))
    }

    @Test
    fun `a value out of range is skipped and counted, the rest still applies`() {
        val decoded = SettingsBackup.decode(
            "format=1\nedge_width_dp=9999\nrecents_hold_ms=200\nhaptic_strength=Strong\n",
        )!!

        assertEquals(GestureConfiguration().edgeThicknessDp, decoded.configuration.edgeThicknessDp, 0f)
        assertEquals(200L, decoded.configuration.recentsWaitMs)
        assertEquals(HapticStrength.Strong, decoded.configuration.vibrationStrength)
        assertEquals(1, decoded.ignored)
    }

    @Test
    fun `garbage values and non finite numbers are skipped`() {
        val decoded = SettingsBackup.decode(
            "format=1\nedge_width_dp=NaN\nside_minimum_swipe_distance_dp=abc\n" +
                "haptic_feedback_enabled=maybe\nhaptic_strength=Huge\n",
        )!!

        assertEquals(GestureConfiguration(), decoded.configuration)
        assertEquals(4, decoded.ignored)
    }

    @Test
    fun `unknown keys are ignored without being counted as errors`() {
        val decoded = SettingsBackup.decode("format=1\nfuture_setting=1\n")!!

        assertEquals(GestureConfiguration(), decoded.configuration)
        assertEquals(0, decoded.ignored)
    }

    @Test
    fun `an emptied pause list stays empty instead of returning to the default`() {
        val original = GestureConfiguration(pauseApps = emptySet())

        val decoded = SettingsBackup.decode(SettingsBackup.encode(original))!!

        assertEquals(emptySet<String>(), decoded.configuration.pauseApps)
        assertEquals(0, decoded.ignored)
    }

    @Test
    fun `a pause list with something that is not a package name is skipped whole`() {
        val decoded = SettingsBackup.decode(
            "format=1\npause_apps=com.example.bank,not a package\n",
        )!!

        assertEquals(GestureConfiguration.DEFAULT_PAUSE_APPS, decoded.configuration.pauseApps)
        assertEquals(1, decoded.ignored)
    }

    @Test
    fun `an animation scale above 1 is skipped and counted`() {
        val text = SettingsBackup.encode(GestureConfiguration()).replace(
            "recents_exit_window_scale=0.0",
            "recents_exit_window_scale=2.0",
        )
        val decoded = SettingsBackup.decode(text)
        assertNotNull(decoded)
        assertEquals(GestureConfiguration().recentsExitWindowScale, decoded!!.configuration.recentsExitWindowScale, 0f)
        assertEquals(1, decoded.ignored)
    }
}
