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

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class AccessibilityPageTest {

    @Test
    fun `an unguarded page can be opened`() {
        assertTrue(AccessibilityPage.mayOpen(null) { false })
    }

    @Test
    fun `a page guarded by a permission the app holds can be opened`() {
        assertTrue(AccessibilityPage.mayOpen("android.permission.EXAMPLE") { it == "android.permission.EXAMPLE" })
    }

    @Test
    fun `a page guarded by a permission the app lacks is skipped`() {
        assertFalse(AccessibilityPage.mayOpen("android.permission.EXAMPLE") { false })
    }
}
