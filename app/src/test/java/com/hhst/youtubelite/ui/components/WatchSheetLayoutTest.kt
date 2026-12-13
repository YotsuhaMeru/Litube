package com.hhst.youtubelite.ui.components

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class WatchSheetLayoutTest {
    @Test fun settingsCanScrollEvenWhenThePlayerEndsAtTheNavigationBar() {
        // Before the fix the 480 px sheet on cronos had just 22 px for its handle and all rows.
        val density = 195f / 160f
        val viewport = 480f / density
        for (remainingPx in listOf(22f, 2f, 0f, -4f)) {
            val result = WatchSheetLayout.heightDp(viewport, remainingPx / density)
            assertEquals(384f, result * density, 0.1f)
        }
    }

    @Test fun availableSpaceIsPreservedWhenTheMenuFits() {
        for (available in listOf(144f, 160f, 420f)) {
            assertEquals(available, WatchSheetLayout.heightDp(560f, available), 0.01f)
        }
        assertEquals(0f, WatchSheetLayout.heightDp(0f, 0f), 0.01f)
        for (viewport in 1..640) {
            for (remaining in listOf(-1f, 0f, 1f, 143f, 144f, 500f, 800f)) {
                val height = WatchSheetLayout.heightDp(viewport.toFloat(), remaining)
                assertTrue(height in minOf(viewport.toFloat(), 144f)..viewport.toFloat())
            }
        }
    }
}
