package com.droidtrail.classic.common.scheme;

import org.junit.Test;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class AdbSchemeActivityTest {
    @Test
    public void backgroundImportAndCancelRequireExactRouteAndReadyResolver() {
        for (String type : new String[] {"case-import", "cancel"}) {
            assertTrue(AdbSchemeActivity.canHarnessRunWithoutWindow("droidtrail", "startaction", "/harness", type, true, true));
            assertFalse(AdbSchemeActivity.canHarnessRunWithoutWindow("droidtrail", "startaction", "/harness", type, false, true));
            assertFalse(AdbSchemeActivity.canHarnessRunWithoutWindow("droidtrail", "startaction", "/harness", type, true, false));
            assertFalse(AdbSchemeActivity.canHarnessRunWithoutWindow("https", "startaction", "/harness", type, true, true));
            assertFalse(AdbSchemeActivity.canHarnessRunWithoutWindow("droidtrail", "wrong", "/harness", type, true, true));
            assertFalse(AdbSchemeActivity.canHarnessRunWithoutWindow("droidtrail", "startaction", "/record", type, true, true));
        }
        for (String type : new String[] {null, "", "adb-connect", "record", "health"}) {
            assertFalse(AdbSchemeActivity.canHarnessRunWithoutWindow("droidtrail", "startaction", "/harness", type, true, true));
        }
    }

    @Test
    public void onlyExplicitReadyHeadlessReplayUsesNoDisplay() {
        assertTrue(AdbSchemeActivity.canReplayWithoutWindow("droidtrail", "startaction", "/replay", "true", true, true));
        assertTrue(AdbSchemeActivity.canReplayWithoutWindow("droidtrail", "startaction", "/replay", "TRUE", true, true));
        assertFalse(AdbSchemeActivity.canReplayWithoutWindow("droidtrail", "startaction", "/replay", "true", false, true));
        assertFalse(AdbSchemeActivity.canReplayWithoutWindow("droidtrail", "startaction", "/replay", "true", true, false));
        for (String value : new String[] {null, "", "false", "yes", "1"}) {
            assertFalse(AdbSchemeActivity.canReplayWithoutWindow("droidtrail", "startaction", "/replay", value, true, true));
        }
        assertFalse(AdbSchemeActivity.canReplayWithoutWindow("droidtrail", "startaction", "/record", "true", true, true));
        assertFalse(AdbSchemeActivity.canReplayWithoutWindow("https", "startaction", "/replay", "true", true, true));
        assertFalse(AdbSchemeActivity.canReplayWithoutWindow("droidtrail", "another", "/replay", "true", true, true));
    }

    @Test
    public void noDisplayRequiresBothApplicationAndAgentResolverToBeReady() {
        assertTrue(AdbSchemeActivity.canRunWithoutWindow("droidtrail", "startaction", "/agent", true, true));
        assertFalse(AdbSchemeActivity.canRunWithoutWindow("droidtrail", "startaction", "/agent", false, true));
        assertFalse(AdbSchemeActivity.canRunWithoutWindow("droidtrail", "startaction", "/agent", true, false));
        assertFalse(AdbSchemeActivity.canRunWithoutWindow("droidtrail", "startaction", "/agent", false, false));
    }

    @Test
    public void otherSchemeFlowsNeverUseTheAgentWindowPolicy() {
        String[] paths = {null, "", "/", "/agent/", "/agent/act", "/record", "/performance", "/config"};
        for (String path : paths) {
            assertFalse(AdbSchemeActivity.canRunWithoutWindow("droidtrail", "startaction", path, true, true));
        }
        assertFalse(AdbSchemeActivity.canRunWithoutWindow("https", "startaction", "/agent", true, true));
        assertFalse(AdbSchemeActivity.canRunWithoutWindow("droidtrail", "another", "/agent", true, true));
        assertFalse(AdbSchemeActivity.canRunWithoutWindow("droidtrail", "user@startaction", "/agent", true, true));
        assertFalse(AdbSchemeActivity.canRunWithoutWindow("droidtrail", "startaction:1234", "/agent", true, true));
        assertFalse(AdbSchemeActivity.canRunWithoutWindow(null, null, null, true, true));
    }
}
