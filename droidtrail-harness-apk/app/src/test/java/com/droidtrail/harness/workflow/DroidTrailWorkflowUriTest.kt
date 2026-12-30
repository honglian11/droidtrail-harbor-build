package com.droidtrail.harness.workflow

import org.junit.Assert.assertEquals
import org.junit.Assert.assertThrows
import org.junit.Test

class DroidTrailWorkflowUriTest {

    @Test
    fun parsesAllLegacyActions() {
        val actions = listOf("record", "replay", "performance", "config", "status", "stress", "screen-record", "history", "video-analysis", "scan", "plugin", "harness", "agent")

        actions.forEach { action ->
            assertEquals(action, DroidTrailWorkflowUri.parse("droidtrail://startaction/$action").action.wireName)
        }
    }

    @Test
    fun percentDecodesParameters() {
        val request = DroidTrailWorkflowUri.parse(
            "droidtrail://startaction/replay?replayMode=normal&caseName=Login%20smoke%20%E4%B8%AD%E6%96%87"
        )

        assertEquals("normal", request.parameters["replayMode"])
        assertEquals("Login smoke 中文", request.parameters["caseName"])
    }

    @Test
    fun rejectsDuplicateParameters() {
        assertThrows(IllegalArgumentException::class.java) {
            DroidTrailWorkflowUri.parse("droidtrail://startaction/status?type=status&type=page")
        }
    }

    @Test
    fun rejectsWrongSchemeOrHost() {
        assertThrows(IllegalArgumentException::class.java) {
            DroidTrailWorkflowUri.parse("https://startaction/status?type=status")
        }
        assertThrows(IllegalArgumentException::class.java) {
            DroidTrailWorkflowUri.parse("droidtrail://other/status?type=status")
        }
    }

    @Test
    fun rejectsExtraPathSegments() {
        assertThrows(IllegalArgumentException::class.java) {
            DroidTrailWorkflowUri.parse("droidtrail://startaction/status/extra?type=status")
        }
    }

    @Test
    fun rejectsMalformedPercentEncoding() {
        assertThrows(IllegalArgumentException::class.java) {
            DroidTrailWorkflowUri.parse("droidtrail://startaction/replay?caseName=%ZZ")
        }
    }

    @Test
    fun rejectsOversizedParameterValue() {
        assertThrows(IllegalArgumentException::class.java) {
            DroidTrailWorkflowUri.parse("droidtrail://startaction/config?key=value&value=${"x".repeat(10_001)}")
        }
    }

    @Test
    fun rejectsAuthorityOrFragmentSmuggling() {
        assertThrows(IllegalArgumentException::class.java) {
            DroidTrailWorkflowUri.parse("droidtrail://user@startaction/status?type=status")
        }
        assertThrows(IllegalArgumentException::class.java) {
            DroidTrailWorkflowUri.parse("droidtrail://startaction:123/status?type=status")
        }
        assertThrows(IllegalArgumentException::class.java) {
            DroidTrailWorkflowUri.parse("droidtrail://startaction/status?type=status#fragment")
        }
    }
}
