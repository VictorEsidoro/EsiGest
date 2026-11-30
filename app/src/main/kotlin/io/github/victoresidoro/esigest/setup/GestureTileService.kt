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

package io.github.victoresidoro.esigest.setup

import android.annotation.SuppressLint
import android.app.PendingIntent
import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.os.Build
import android.service.quicksettings.Tile
import android.service.quicksettings.TileService
import io.github.victoresidoro.esigest.R
import io.github.victoresidoro.esigest.diagnostics.HealthCheck
import io.github.victoresidoro.esigest.service.GesturePower
import io.github.victoresidoro.esigest.ui.MainActivity

/**
 * The way back when HyperOS stops the gesture service with the navigation bar hidden: the
 * Control Center still opens from the top of the screen, so this tile is always reachable.
 * It shows whether gestures are running; tapping it opens EsiGest's Accessibility page
 * when they are not, and the app when they are. It cannot switch the service on by itself:
 * only the user may enable an accessibility service. Once ADB mode is set up (the one-time
 * `pm grant`) it becomes a plain switch for the gestures instead.
 */
class GestureTileService : TileService() {

    override fun onTileAdded() {
        SetupStore(this).tileAdded = true
        refresh()
    }

    override fun onTileRemoved() {
        SetupStore(this).tileAdded = false
    }

    override fun onStartListening() {
        // Listening at all means the tile sits in the panel, including one added by hand
        // before this app learnt to remember it.
        SetupStore(this).tileAdded = true
        // Pulling the panel down is one of the few moments a killed app gets to run.
        GesturePower.restoreIfNeeded(this)
        refresh()
    }

    override fun onClick() {
        // With ADB mode the tile is a switch; without it only the user may enable the service.
        if (SecureSettingsAccess.canWrite(this)) {
            render(GesturePower.toggleByUser(this))
            return
        }
        val target = if (HealthCheck.isServiceListed(this)) {
            Intent(this, MainActivity::class.java)
        } else {
            AccessibilityPage.intent(this)
        }
        if (isLocked) unlockAndRun { open(target) } else open(target)
    }

    private fun refresh() = render(
        HealthCheck.isServiceListed(this) || GesturePower.starting(),
    )

    private fun render(running: Boolean) {
        val tile = qsTile ?: return
        tile.state = if (running) Tile.STATE_ACTIVE else Tile.STATE_INACTIVE
        tile.label = getString(R.string.app_name)
        tile.subtitle = getString(if (running) R.string.tile_active else R.string.tile_inactive)
        tile.updateTile()
    }

    // The Intent overload throws on Android 14+, and the PendingIntent one is missing below it.
    @SuppressLint("StartActivityAndCollapseDeprecated")
    private fun open(intent: Intent) {
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.UPSIDE_DOWN_CAKE) {
            startActivityAndCollapse(
                PendingIntent.getActivity(
                    this,
                    0,
                    intent,
                    PendingIntent.FLAG_IMMUTABLE or PendingIntent.FLAG_UPDATE_CURRENT,
                ),
            )
        } else {
            @Suppress("DEPRECATION")
            startActivityAndCollapse(intent)
        }
    }

    companion object {

        fun component(context: Context) = ComponentName(context, GestureTileService::class.java)

        /** Asks the system to refresh the tile, e.g. when the gesture service starts or stops. */
        fun requestRefresh(context: Context) {
            runCatching { requestListeningState(context, component(context)) }
        }
    }
}
