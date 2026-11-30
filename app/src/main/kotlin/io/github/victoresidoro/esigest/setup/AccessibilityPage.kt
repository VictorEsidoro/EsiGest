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

import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.provider.Settings
import io.github.victoresidoro.esigest.service.EsiGestAccessibilityService

/**
 * Where to send the user to switch the gesture service on: EsiGest's own page in the
 * Accessibility settings when the system lets the app open it, the whole Accessibility list
 * otherwise.
 */
internal object AccessibilityPage {

    private const val SERVICE_DETAILS = "android.settings.ACCESSIBILITY_DETAILS_SETTINGS"

    fun intent(context: Context): Intent {
        val service = ComponentName(context, EsiGestAccessibilityService::class.java).flattenToString()
        val page = Intent(SERVICE_DETAILS).putExtra(Intent.EXTRA_COMPONENT_NAME, service)
        val screen = context.packageManager.resolveActivity(page, 0)?.activityInfo
            ?: return Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS)
        val held = { permission: String ->
            context.checkSelfPermission(permission) == PackageManager.PERMISSION_GRANTED
        }
        return if (mayOpen(screen.permission, held)) page else Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS)
    }

    /**
     * A screen guarded by a permission the app lacks cannot be opened, and from a Control Center
     * tile the refusal is silent; some builds guard this one with a signature permission.
     */
    internal fun mayOpen(guard: String?, held: (String) -> Boolean): Boolean = guard == null || held(guard)
}
