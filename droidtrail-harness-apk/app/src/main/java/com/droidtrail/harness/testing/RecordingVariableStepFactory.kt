package com.droidtrail.harness.testing

import com.droidtrail.harness.data.model.TestStep

/** Preserve the existing DroidTrail expression semantics for replay-time assignments. */
internal object RecordingVariableStepFactory {
    private val namePattern = Regex("^[A-Za-z_][A-Za-z0-9_]{0,63}$")

    fun create(name: String, type: String, expression: String): TestStep? {
        if (!namePattern.matches(name) || type !in setOf("string", "integer") ||
            expression.isBlank() || expression.length > 4_000) return null
        if (type == "integer" && !expression.contains("\${") &&
            runCatching { ReplayControlFlow.evaluateInteger(expression) }.isFailure) return null
        return TestStep(toolName = ReplayControlFlow.SET_VARIABLE,
            arguments = mapOf("name" to name, "type" to type, "value" to expression))
    }
}
