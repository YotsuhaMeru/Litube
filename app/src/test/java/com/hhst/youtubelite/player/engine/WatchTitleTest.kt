package com.hhst.youtubelite.player.engine

import org.junit.Assert.assertEquals
import org.junit.Assert.assertSame
import org.junit.Test

class WatchTitleTest {
    private val original = PlaybackSnapshot(videoId = "a", title = "Original", prepared = true, positionMs = 300)

    @Test fun watchTitleChangesOnlyTheTitleAndRepeatedDeliveryIsFree() {
        val updated = original.withWatchTitle("a", "日本語のタイトル", preferOriginal = false)
        assertEquals(original.copy(title = "日本語のタイトル"), updated)
        assertSame(updated, updated.withWatchTitle("a", "日本語のタイトル", preferOriginal = false))
    }

    @Test fun staleMissingOrDisabledTitlesDoNotReplaceCurrentMetadata() {
        assertSame(original, original.withWatchTitle("b", "別の動画", preferOriginal = false))
        assertSame(original, original.withWatchTitle("a", "  ", preferOriginal = false))
        assertSame(original, original.withWatchTitle("a", "日本語", preferOriginal = true))
        val pending = original.copy(prepared = false)
        assertSame(pending, pending.withWatchTitle("a", "日本語", preferOriginal = false))
    }
}
