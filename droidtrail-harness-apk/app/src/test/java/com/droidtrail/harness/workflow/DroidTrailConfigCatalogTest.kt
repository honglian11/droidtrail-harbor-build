package com.droidtrail.harness.workflow

import com.droidtrail.harness.data.model.DroidTrailSettings
import com.droidtrail.harness.data.model.AppLanguage
import com.droidtrail.harness.service.accessibility.PhoneActionSupport
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertThrows
import org.junit.Assert.assertTrue
import org.junit.Test

class DroidTrailConfigCatalogTest {
    @Test
    fun legacyAndCurrentKeysUpdateTheSameSetting() {
        val legacy = DroidTrailConfigCatalog.find("KEY_ALLOW_REPLAY_DIFFERENT_APP")!!
        val current = DroidTrailConfigCatalog.find("allowReplayDifferentApp")!!
        assertEquals(legacy, current)
        val result = legacy.write!!(DroidTrailSettings(), legacy.parse("TRUE"))
        assertTrue(result.allowReplayDifferentApp)
        assertEquals(false, legacy.read!!(DroidTrailSettings()))
        assertThrows(IllegalStateException::class.java) { legacy.parse("yes") }
    }

    @Test
    fun numericBoundsAreValidatedBeforeSettingsNormalization() {
        val wait = DroidTrailConfigCatalog.find("KEY_MAX_WAIT_TIME")!!
        assertEquals(120_000L, wait.write!!(DroidTrailSettings(), wait.parse("120000")).maxWaitTimeMs)
        assertNull(PhoneActionSupport.validateElementWait(120_000, 250))
        assertTrue(PhoneActionSupport.validateElementWait(120_001, 250) != null)
        assertNull(PhoneActionSupport.validateLegacyElementWait(120_001, 250))
        assertNull(PhoneActionSupport.validateLegacyElementWait(Long.MAX_VALUE, 250))
        assertTrue(PhoneActionSupport.validateLegacyElementWait(-1, 250) != null)
        assertThrows(IllegalArgumentException::class.java) { wait.parse("120001") }
        val scroll = DroidTrailConfigCatalog.find("maxScrollFindCount")!!
        assertEquals(20, scroll.write!!(DroidTrailSettings(), scroll.parse("20")).maxScrollFindCount)
        assertThrows(IllegalArgumentException::class.java) { scroll.parse("21") }
        assertThrows(IllegalStateException::class.java) { scroll.parse("1.5") }
    }

    @Test
    fun sensitiveAndEndpointSettingsAreOnlyChangedInSettings() {
        val global = DroidTrailConfigCatalog.find("KEY_GLOBAL_SETTINGS")!!
        assertTrue(global.sensitive)
        assertFalse(global.writable)
        assertFalse(DroidTrailConfigCatalog.find("adbServer")!!.writable)
        assertFalse(DroidTrailConfigCatalog.find("performanceUploadUrl")!!.writable)
        assertNull(DroidTrailConfigCatalog.find("KEY_CONTROL_PORT"))
        val keys = DroidTrailConfigCatalog.entries.flatMap { listOf(it.key, it.alias) }
        assertEquals(keys.size, keys.toSet().size)
    }

    @Test
    fun languageCodesRoundTripAndUnsupportedValuesAreRejected() {
        val language = DroidTrailConfigCatalog.find("KEY_USE_LANGUAGE")!!
        assertTrue(language.writable)
        for (code in 0..3) {
            assertEquals(code, AppLanguage.code(AppLanguage.tag(code)))
            assertEquals(code, language.parse(code.toString()))
        }
        assertEquals(3, AppLanguage.code("zh-Hant-HK"))
        assertEquals(1, AppLanguage.code("zh-Hans-CN"))
        assertNull(AppLanguage.code("fr-FR"))
        assertThrows(IllegalArgumentException::class.java) { language.parse("4") }
        assertThrows(IllegalStateException::class.java) { language.parse("english") }
    }
}
