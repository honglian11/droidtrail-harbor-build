package com.droidtrail.harness.ui.chat

import com.droidtrail.harness.data.model.DroidTrailSettings
import com.droidtrail.harness.service.display.SecondaryDisplayFocusMode
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class ChatSecondaryDisplayModeTest {
    @Test fun focusModeRequiresSecondaryDisplayAndExplicitOptIn() {
        assertEquals(SecondaryDisplayFocusMode.ISOLATED, chatSecondaryDisplayFocusMode(DroidTrailSettings()))
        assertEquals(SecondaryDisplayFocusMode.ALLOW_TOP_FOCUS,
            chatSecondaryDisplayFocusMode(DroidTrailSettings(secondaryDisplayInteractiveFocusEnabled = true)))
        assertNull(chatSecondaryDisplayFocusMode(DroidTrailSettings(
            secondaryDisplayControlEnabled = false, secondaryDisplayInteractiveFocusEnabled = true)))
    }

    @Test fun directWechatSendCanTakeFocusOnlyWithinEnabledSecondaryDisplay() {
        assertEquals(SecondaryDisplayFocusMode.ALLOW_TOP_FOCUS,
            chatSecondaryDisplayFocusMode(DroidTrailSettings(), directWechatSend = true))
        assertNull(chatSecondaryDisplayFocusMode(
            DroidTrailSettings(secondaryDisplayControlEnabled = false), directWechatSend = true))
    }
}
