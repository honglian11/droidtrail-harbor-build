package com.droidtrail.harness.data.model

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Assert.assertFalse
import org.junit.Test

class DroidTrailSettingsTest {

    @Test
    fun replayNodeHighlightDefaultsToEnabled() {
        assertTrue(DroidTrailSettings().highlightReplayNode)
    }

    @Test
    fun secondaryDisplayControlDefaultsToEnabled() {
        assertTrue(DroidTrailSettings().secondaryDisplayControlEnabled)
    }

    @Test
    fun secondaryDisplayPreviewDefaultsToEnabledAndCanBeDisabled() {
        assertTrue(DroidTrailSettings().secondaryDisplayPreviewEnabled)
        assertFalse(DroidTrailSettings(secondaryDisplayPreviewEnabled = false).normalized().secondaryDisplayPreviewEnabled)
    }

    @Test
    fun secondaryDisplayInteractiveFocusDefaultsToDisabled() {
        assertFalse(DroidTrailSettings().secondaryDisplayInteractiveFocusEnabled)
        assertTrue(DroidTrailSettings(secondaryDisplayInteractiveFocusEnabled = true).normalized().secondaryDisplayInteractiveFocusEnabled)
    }
    @Test
    fun normalizesEveryBoundedRuntimeSetting() {
        val normalized = DroidTrailSettings(
            maxWaitTimeMs = 1,
            maxScrollFindCount = 100,
            screenshotResolution = 10_000,
            autoClearFilesDays = -50,
            adbServer = "  ",
            performanceUploadUrl = " x ",
            recordScreenUploadUrl = " y "
        ).normalized()

        assertEquals(100L, normalized.maxWaitTimeMs)
        assertEquals(20, normalized.maxScrollFindCount)
        assertEquals(2160, normalized.screenshotResolution)
        assertEquals(-1, normalized.autoClearFilesDays)
        assertEquals("localhost:5555", normalized.adbServer)
        assertEquals("x", normalized.performanceUploadUrl)
        assertEquals("y", normalized.recordScreenUploadUrl)
    }
}
