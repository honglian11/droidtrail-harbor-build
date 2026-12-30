package com.droidtrail.harness.compat

data class DroidTrailCompatibilityCapability(
    val capabilityId: String,
    val capability: String,
    val replacement: String,
    val replacementTools: List<String>,
    val status: String = STATUS_BUILT_IN
) {
    companion object {
        const val STATUS_BUILT_IN = "built_in"
    }
}

/** Built-in alternatives to loading external plugins. */
object DroidTrailCompatibilityCatalog {
    const val DYNAMIC_CODE_POLICY = "unsigned_dynamic_code_rejected"

    val capabilities: List<DroidTrailCompatibilityCapability> = listOf(
        DroidTrailCompatibilityCapability(
            capabilityId = "image-compare",
            capability = "截图模板查找、断言和点击",
            replacement = "LocalImageMatcher",
            replacementTools = listOf("phone_find_image", "phone_assert_image", "phone_click_image")
        ),
        DroidTrailCompatibilityCapability(
            capabilityId = "record-and-analyze",
            capability = "录屏与首响/稳定耗时分析",
            replacement = "ScreenRecordingService + ScreenRecordingAnalyzer",
            replacementTools = listOf(
                "start_screen_recording",
                "mark_screen_recording_action",
                "stop_screen_recording",
                "analyze_screen_recording",
                "export_screen_recording"
            )
        ),
        DroidTrailCompatibilityCapability(
            capabilityId = "screen-capture",
            capability = "屏幕采集",
            replacement = "Accessibility screenshot + protected ADB/shell fallback",
            replacementTools = listOf("phone_screenshot", "phone_get_ui_tree")
        ),
        DroidTrailCompatibilityCapability(
            capabilityId = "device-input",
            capability = "触控与文本注入",
            replacement = "Accessibility gestures + protected ADB/shell fallback",
            replacementTools = listOf(
                "phone_click",
                "phone_long_click",
                "phone_swipe",
                "phone_gesture",
                "phone_pinch",
                "phone_input_text"
            )
        )
    )
}
