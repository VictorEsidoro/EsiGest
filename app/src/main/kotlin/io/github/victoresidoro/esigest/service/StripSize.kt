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

/**
 * The size of one strip window, in pixels. Each strip also spans the navigation-bar inset on
 * its own edge: a swipe that starts on the system's bar only reaches the strip after leaving
 * it, so the strip has to reach under the bar to catch it in time.
 */
internal data class StripSize(val widthPx: Int, val heightPx: Int) {

    companion object {
        private const val MIN_BOTTOM_DP = 52f

        fun of(
            edge: ScreenEdge,
            configuration: GestureConfiguration,
            geometry: DisplayFrame,
            layout: BottomSpan = BottomSpan(),
        ): StripSize {
            val thickness = (configuration.edgeThicknessDp * geometry.density).toInt().coerceAtLeast(1)
            val sideLength = (geometry.screenHeight * configuration.sideCoverPercent / 100).coerceAtLeast(1)
            return when (edge) {
                ScreenEdge.LEFT -> StripSize(thickness + geometry.barLeft, sideLength)
                ScreenEdge.RIGHT -> StripSize(thickness + geometry.barRight, sideLength)
                ScreenEdge.BOTTOM -> StripSize(
                    (geometry.screenWidth * layout.coveredPercent / 100).coerceAtLeast(1),
                    bottomHeight(thickness, geometry),
                )
            }
        }

        /**
         * The edge width above whichever is higher, the navigation bar or the system's gesture
         * zone, so a thin strip does not cover the app's own bottom bar. The system takes a swipe
         * that starts inside its zone, so the strip has to reach past it. A zone that reads 0
         * keeps the fixed floor.
         */
        private fun bottomHeight(thickness: Int, geometry: DisplayFrame): Int =
            if (geometry.gestureBottom > 0) {
                thickness + maxOf(geometry.barBottom, geometry.gestureBottom)
            } else {
                maxOf(thickness + geometry.barBottom, (MIN_BOTTOM_DP * geometry.density).toInt())
            }
    }
}
