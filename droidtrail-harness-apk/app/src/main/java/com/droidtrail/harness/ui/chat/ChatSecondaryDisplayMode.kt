package com.droidtrail.harness.ui.chat

import com.droidtrail.harness.data.model.DroidTrailSettings
import com.droidtrail.harness.service.display.SecondaryDisplayFocusMode

internal fun chatSecondaryDisplayFocusMode(settings: DroidTrailSettings, directWechatSend: Boolean = false): SecondaryDisplayFocusMode? = when {
    !settings.secondaryDisplayControlEnabled -> null
    directWechatSend || settings.secondaryDisplayInteractiveFocusEnabled -> SecondaryDisplayFocusMode.ALLOW_TOP_FOCUS
    else -> SecondaryDisplayFocusMode.ISOLATED
}
