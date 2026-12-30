package com.droidtrail.harness.skill.builtin

import com.droidtrail.harness.data.model.ScreenRecordingAnalysis
import com.droidtrail.harness.data.model.ScreenRecordingAnalysisOutcome
import com.droidtrail.harness.data.model.ScreenRecordingConfig
import com.droidtrail.harness.data.model.ScreenRecordingSession
import com.droidtrail.harness.data.model.ScreenRecordingStatus
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class ScreenRecordingOutcomeTest {
    @Test fun failedOrInterruptedRecordingAndInconclusiveAnalysisAreNotSuccessful() {
        val session = ScreenRecordingSession(id = "recording-id", config = ScreenRecordingConfig(), status = ScreenRecordingStatus.COMPLETED)
        assertNull(screenRecordingTerminalError(session))
        for (status in listOf(ScreenRecordingStatus.FAILED, ScreenRecordingStatus.INTERRUPTED, ScreenRecordingStatus.CANCELLED)) {
            val message = screenRecordingTerminalError(session.copy(status = status, errorMessage = "encoder failed"))!!
            assertTrue(message.contains("recording-id"))
            assertTrue(message.contains("encoder failed"))
        }
        val analysis = ScreenRecordingAnalysis(ScreenRecordingAnalysisOutcome.INCONCLUSIVE, 0, null, null, null, null,
            100, 50, 2, 0.2, 3, reason = "no_visual_change")
        assertTrue(legacyRecordingAnalysisError(session.id, analysis)!!.contains("no_visual_change"))
        assertNull(legacyRecordingAnalysisError(session.id, analysis.copy(outcome = ScreenRecordingAnalysisOutcome.COMPLETED)))
    }
}
