package com.droidtrail.harness.compat

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class DroidTrailCompatibilityCatalogTest {
    @Test
    fun listsBuiltInCapabilities() {
        assertEquals(
            setOf("image-compare", "record-and-analyze", "screen-capture", "device-input"),
            DroidTrailCompatibilityCatalog.capabilities.map { it.capabilityId }.toSet()
        )
    }

    @Test
    fun everyCapabilityHasCallableTools() {
        assertEquals(
            DroidTrailCompatibilityCatalog.capabilities.size,
            DroidTrailCompatibilityCatalog.capabilities.map { it.capabilityId }.distinct().size
        )
        DroidTrailCompatibilityCatalog.capabilities.forEach { capability ->
            assertEquals(DroidTrailCompatibilityCapability.STATUS_BUILT_IN, capability.status)
            assertTrue(capability.replacement.isNotBlank())
            assertTrue(capability.replacementTools.isNotEmpty())
            assertTrue(capability.replacementTools.all { it.isNotBlank() })
        }
        assertEquals(
            "unsigned_dynamic_code_rejected",
            DroidTrailCompatibilityCatalog.DYNAMIC_CODE_POLICY
        )
    }
}
