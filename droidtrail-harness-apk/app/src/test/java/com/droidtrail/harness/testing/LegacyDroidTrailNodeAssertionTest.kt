package com.droidtrail.harness.testing

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class LegacyDroidTrailNodeAssertionTest {
    @Test
    fun matchesAllLegacyAssertionModes() {
        assertTrue(LegacyDroidTrailNodeAssertion.matches("DroidTrail AI", "DroidTrail", "assert_contain"))
        assertTrue(LegacyDroidTrailNodeAssertion.matches("DroidTrail", "DroidTrail", "assert_accurate"))
        assertTrue(LegacyDroidTrailNodeAssertion.matches("abc123", "[a-z]+\\d+", "assert_regular"))
        assertTrue(LegacyDroidTrailNodeAssertion.matches("42", "40", "assert_dayu"))
        assertTrue(LegacyDroidTrailNodeAssertion.matches("42.0005", "42", "assert_equal"))
        assertFalse(LegacyDroidTrailNodeAssertion.matches("39", "40", "assert_dayuAndEqual"))
        org.junit.Assert.assertThrows(IllegalArgumentException::class.java) { LegacyDroidTrailNodeAssertion.matches("DroidTrail AI", "DroidTrail", "unknown") }
        org.junit.Assert.assertThrows(IllegalArgumentException::class.java) { LegacyDroidTrailNodeAssertion.matches("DroidTrail AI", "DroidTrail", "${'$'}{mode}") }
    }
}
