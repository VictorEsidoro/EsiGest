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

import android.os.Handler
import io.github.victoresidoro.esigest.diagnostics.Trace

/**
 * Test builds only: notes in the trace when the system's Recents opened without the app finder
 * window that comes with it every time the list is built. Seen on HyperOS with a third-party
 * Home: those are the times the screen says "No recent items" with dozens of tasks running.
 * It records only, so the trace can say how often it happens in each Recents mode.
 */
internal class RecentsWatch(private val handler: Handler) {

    private var seenFinder = false
    private var mode = ""
    private val check = Runnable {
        if (!seenFinder) {
            Trace.note("Recents ($mode) opened without the app finder window after ${WAIT_MS} ms: the list is probably empty")
        }
    }

    fun opened(recentsMode: String) {
        mode = recentsMode
        seenFinder = false
        handler.removeCallbacks(check)
        handler.postDelayed(check, WAIT_MS)
    }

    fun windowShown(packageName: String) {
        if (packageName == APP_FINDER) seenFinder = true
    }

    private companion object {
        const val APP_FINDER = "com.mi.appfinder"
        const val WAIT_MS = 600L
    }
}
