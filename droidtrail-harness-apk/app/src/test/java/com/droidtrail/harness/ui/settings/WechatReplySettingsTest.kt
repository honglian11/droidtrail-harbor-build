package com.droidtrail.harness.ui.settings

import com.droidtrail.harness.wechat.WechatReplyCandidate
import com.droidtrail.harness.wechat.WechatReplyRule
import org.junit.Assert.assertEquals
import org.junit.Test

class WechatReplySettingsTest {
    @Test fun alreadyBoundConversationsAreExcludedRegardlessOfAgent() {
        val bound = WechatReplyCandidate("one", "person-one", "First")
        val available = WechatReplyCandidate("two", "person-two", "Second")
        val rules = listOf(WechatReplyRule(shortcutId = "one", personKey = "person-one",
            displayName = "First", agentId = "another-agent"))

        assertEquals(listOf(available), unboundWechatCandidates(listOf(bound, available), rules))
    }
}
