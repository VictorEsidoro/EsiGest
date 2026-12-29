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

import io.github.victoresidoro.esigest.gesture.GestureConfiguration
import io.github.victoresidoro.esigest.gesture.ScreenEdge
import org.junit.Assert.assertEquals
import org.junit.Test

class StripSizeTest {

    /** 1200 x 2600 at density 3, with a 60 px bar at the bottom only. */
    private val portrait = DisplayFrame(1200, 2600, 3f, barLeft = 0, barRight = 0, barBottom = 60)

    @Test
    fun `side strips are the edge width thick and the set share of the height long`() {
        // 20 dp is 60 px; 80% of 2600 is 2080.
        val config = GestureConfiguration()
        assertEquals(StripSize(60, 2080), StripSize.of(ScreenEdge.LEFT, config, portrait))
        assertEquals(StripSize(60, 2080), StripSize.of(ScreenEdge.RIGHT, config, portrait))
    }

    @Test
    fun `the bottom strip reaches under the bar and stops short of the corners`() {
        // 60 px thick plus the 60 px bar is 120, but never less than the system zone (52 dp, 156 px); 90% of 1200 is 1080.
        assertEquals(StripSize(1080, 156), StripSize.of(ScreenEdge.BOTTOM, GestureConfiguration(), portrait))
        val thick = GestureConfiguration(edgeThicknessDp = 40f)
        assertEquals(StripSize(1080, 180), StripSize.of(ScreenEdge.BOTTOM, thick, portrait))
    }

    @Test
    fun `the bottom strip keeps the system zone height when the bar inset reads zero`() {
        val noInset = DisplayFrame(1200, 2600, 3f, barLeft = 0, barRight = 0, barBottom = 0)
        assertEquals(StripSize(1080, 156), StripSize.of(ScreenEdge.BOTTOM, GestureConfiguration(), noInset))
    }

    @Test
    fun `the bottom strip sits the edge width above a measured gesture zone`() {
        // 10 dp is 30 px, on top of a 96 px zone: less than the 156 px floor.
        val measured = portrait.copy(gestureBottom = 96)
        val thin = GestureConfiguration(edgeThicknessDp = 10f)
        assertEquals(StripSize(1080, 126), StripSize.of(ScreenEdge.BOTTOM, thin, measured))
    }

    @Test
    fun `a navigation bar higher than the gesture zone wins`() {
        val tallBar = portrait.copy(barBottom = 144, gestureBottom = 96)
        assertEquals(StripSize(1080, 204), StripSize.of(ScreenEdge.BOTTOM, GestureConfiguration(), tallBar))
    }

    @Test
    fun `a side bar in landscape widens only the strip on its edge`() {
        val landscape = DisplayFrame(2600, 1200, 3f, barLeft = 0, barRight = 90, barBottom = 0)
        val config = GestureConfiguration(sideCoverPercent = 50)
        assertEquals(StripSize(60, 600), StripSize.of(ScreenEdge.LEFT, config, landscape))
        assertEquals(StripSize(150, 600), StripSize.of(ScreenEdge.RIGHT, config, landscape))
    }

    @Test
    fun `a strip is never smaller than one pixel`() {
        val config = GestureConfiguration(edgeThicknessDp = 0f, sideCoverPercent = 0)
        assertEquals(StripSize(1, 1), StripSize.of(ScreenEdge.LEFT, config, portrait))
    }
}
