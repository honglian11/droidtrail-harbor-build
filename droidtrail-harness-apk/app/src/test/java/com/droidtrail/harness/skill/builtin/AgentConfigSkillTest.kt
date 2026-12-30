package com.droidtrail.harness.skill.builtin

import com.droidtrail.harness.data.model.AgentConfig
import com.droidtrail.harness.data.repository.REPLY_AGENT_DESCRIPTION
import com.droidtrail.harness.data.repository.ReplyAgentDecision
import com.droidtrail.harness.data.repository.decideReplyAgent
import com.droidtrail.harness.skill.ToolCall
import com.google.gson.JsonObject
import com.google.gson.JsonParser
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class AgentConfigSkillTest {
    @Test fun creationValidatesAndListsOnlyPublicFields() = runBlocking {
        val stored = mutableListOf<AgentConfig>()
        val skill = AgentConfigSkill({ stored.toList() }, { name, instructions ->
            AgentConfig(name = name, agentsMd = instructions, description = REPLY_AGENT_DESCRIPTION).also(stored::add)
        })
        val args = JsonObject().apply { addProperty("name", "  回复助手  "); addProperty("instructions", "  请稍后联系  ") }
        val created = skill.execute(ToolCall("1", "create_reply_agent", args))
        assertFalse(created.isError)
        assertEquals("回复助手", stored.single().name)
        assertEquals("请稍后联系", stored.single().agentsMd)
        val listed = skill.execute(ToolCall("2", "list_configured_agents", JsonObject()))
        val item = JsonParser.parseString(listed.content).asJsonObject.getAsJsonArray("agents")[0].asJsonObject
        assertEquals(stored.single().id, item.get("id").asString)
        assertFalse(item.has("agentsMd"))
        assertFalse(listed.content.contains("请稍后联系"))

        val invalid = JsonObject().apply { addProperty("name", "x".repeat(81)); addProperty("instructions", "ok") }
        assertTrue(skill.execute(ToolCall("3", "create_reply_agent", invalid)).isError)
        assertEquals(1, stored.size)
    }

    @Test fun sameNameIsOnlyReusableForSameDedicatedConfiguration() {
        val reply = AgentConfig(name = "回复助手", description = REPLY_AGENT_DESCRIPTION,
            agentsMd = "固定回复", soulMd = "", profileMd = "")
        assertEquals(ReplyAgentDecision.Existing(reply), decideReplyAgent(listOf(reply), "回复助手", "固定回复"))
        assertEquals(ReplyAgentDecision.Conflict, decideReplyAgent(listOf(reply), "回复助手", "不同回复"))
        assertEquals(ReplyAgentDecision.Conflict, decideReplyAgent(listOf(reply, reply.copy(id = "another")), "回复助手", "固定回复"))
        assertEquals(ReplyAgentDecision.Create, decideReplyAgent(listOf(reply), "新助手", "固定回复"))
    }
}
