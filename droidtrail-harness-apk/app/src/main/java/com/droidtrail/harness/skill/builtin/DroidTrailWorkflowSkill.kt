package com.droidtrail.harness.skill.builtin

import com.droidtrail.harness.compat.DroidTrailCompatibilityCatalog
import com.droidtrail.harness.skill.Skill
import com.droidtrail.harness.skill.ToolCall
import com.droidtrail.harness.skill.ToolDefinition
import com.droidtrail.harness.skill.ToolResult
import com.droidtrail.harness.skill.ReplayPermissionRequirement
import com.droidtrail.harness.skill.requiring
import com.droidtrail.harness.workflow.DroidTrailWorkflowRouter
import com.google.gson.Gson
import com.google.gson.JsonArray
import com.google.gson.JsonObject
import javax.inject.Inject
import javax.inject.Singleton
import kotlinx.coroutines.withContext

@Singleton
class DroidTrailWorkflowSkill @Inject constructor(
    private val router: DroidTrailWorkflowRouter,
    private val gson: Gson
) : Skill {
    override val id = "droidtrail_workflow"
    override val displayName = "DroidTrail 兼容工作流"
    override val description = "执行 DroidTrail record/replay/performance/config/status/stress/screen-record/history/video-analysis/scan/harness/agent Scheme 工作流"
    override val isEditable = false
    override val isDeletable = false

    override fun getToolDefinitions(): List<ToolDefinition> = listOf(
        ToolDefinition(
            name = TOOL_NAME,
            description = "执行 droidtrail://startaction/{action} 兼容工作流。该工具可能录制、回放、采集性能或修改配置。",
            parameters = JsonObject().apply {
                addProperty("type", "object")
                add("properties", JsonObject().apply {
                    add("uri", JsonObject().apply {
                        addProperty("type", "string")
                        addProperty("description", "完整的 droidtrail://startaction/... URI")
                    })
                })
                add("required", com.google.gson.JsonArray().apply { add("uri") })
                addProperty("additionalProperties", false)
            }
        ),
        ToolDefinition(
            name = COMPATIBILITY_STATUS_TOOL,
            description = "列出原版 DroidTrail 插件能力及 DroidTrail-AI 内置替代工具，不下载或加载动态代码。",
            parameters = JsonObject().apply {
                addProperty("type", "object")
                add("properties", JsonObject())
                addProperty("additionalProperties", false)
            }
        )
    )

    override suspend fun execute(toolCall: ToolCall): ToolResult = executeInternal(toolCall, false)

    /** Called only after SkillRegistry has enforced the normal tool policy. */
    internal suspend fun executeProtected(toolCall: ToolCall): ToolResult = executeInternal(toolCall, true)

    private suspend fun executeInternal(toolCall: ToolCall, protectedCaller: Boolean): ToolResult {
        if (toolCall.name == COMPATIBILITY_STATUS_TOOL) {
            return ToolResult(toolCall.id, compatibilityStatus().toString())
        }
        if (toolCall.name != TOOL_NAME) {
            return ToolResult(toolCall.id, "Unknown tool: ${toolCall.name}", isError = true)
        }
        val uri = toolCall.arguments.get("uri")?.takeIf { it.isJsonPrimitive }?.asString
            ?: return ToolResult(toolCall.id, "Workflow URI is required", isError = true)
        val requirement = ReplayPermissionRequirement()
        val result = withContext(requirement) {
            if (protectedCaller) router.executeProtected(uri) else router.execute(uri)
        }
        val toolResult = ToolResult(
            toolCallId = toolCall.id,
            content = result.toJson(gson),
            isError = !result.success
        )
        return (result.requiredPermission ?: requirement.permission)?.let(toolResult::requiring) ?: toolResult
    }

    private fun compatibilityStatus(): JsonObject = JsonObject().apply {
        addProperty("success", true)
        addProperty("status", "completed")
        addProperty("dynamicCodePolicy", DroidTrailCompatibilityCatalog.DYNAMIC_CODE_POLICY)
        add("capabilities", JsonArray().apply {
            DroidTrailCompatibilityCatalog.capabilities.forEach { capability ->
                add(JsonObject().apply {
                    addProperty("capabilityId", capability.capabilityId)
                    addProperty("capability", capability.capability)
                    addProperty("replacement", capability.replacement)
                    add("replacementTools", gson.toJsonTree(capability.replacementTools))
                    addProperty("status", capability.status)
                })
            }
        })
    }

    companion object {
        const val TOOL_NAME = "execute_droidtrail_scheme"
        const val COMPATIBILITY_STATUS_TOOL = "get_droidtrail_compatibility_status"
    }
}
