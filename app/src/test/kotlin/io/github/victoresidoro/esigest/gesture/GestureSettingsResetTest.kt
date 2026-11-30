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

package io.github.victoresidoro.esigest.gesture

import org.junit.Assert.assertEquals
import org.junit.Test

class GestureSettingsResetTest {

    @Test
    fun `the reset puts back what the screen shows and keeps the rest`() {
        val changed = GestureConfiguration(
            edgeThicknessDp = 40f,
            sideCoverPercent = 50,
            sidePlacement = SidePosition.Top,
            vibrationStrength = HapticStrength.Strong,
            vibrationConfirmOn = true,
            switchAppsOn = true,
            circleToSearchEnabled = true,
            pauseApps = setOf("com.example.bank"),
        )

        val reset = changed.withGestureSettingsOf(GestureConfiguration())

        val defaults = GestureConfiguration()
        assertEquals(defaults.edgeThicknessDp, reset.edgeThicknessDp, 0f)
        assertEquals(defaults.sideCoverPercent, reset.sideCoverPercent)
        assertEquals(defaults.sidePlacement, reset.sidePlacement)
        assertEquals(defaults.vibrationStrength, reset.vibrationStrength)
        assertEquals(defaults.vibrationConfirmOn, reset.vibrationConfirmOn)
        assertEquals(true, reset.switchAppsOn)
        assertEquals(true, reset.circleToSearchEnabled)
        assertEquals(setOf("com.example.bank"), reset.pauseApps)
    }
}
