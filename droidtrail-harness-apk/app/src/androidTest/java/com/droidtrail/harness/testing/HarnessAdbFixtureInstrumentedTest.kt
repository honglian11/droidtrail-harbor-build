package com.droidtrail.harness.testing

import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import com.droidtrail.harness.QwenPawApplication
import java.io.File
import java.util.UUID
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import org.junit.Assume.assumeTrue
import org.junit.Test
import org.junit.runner.RunWith

/** Opt-in fixture for an isolated emulator, restoring the original endpoint on cleanup. */
@RunWith(AndroidJUnit4::class)
class HarnessAdbFixtureInstrumentedTest {
    @Test fun fixture(): Unit = runBlocking {
        val args = InstrumentationRegistry.getArguments()
        assumeTrue(args.getString("disposableHarnessAdb") == "1")
        val id = requireNotNull(args.getString("fixtureId"))
        require(UUID.fromString(id).toString() == id)
        val port = requireNotNull(args.getString("port")).toInt()
        require(port in 1024..65535)
        val app = ApplicationProvider.getApplicationContext<QwenPawApplication>()
        val original = File(app.cacheDir, "harness-adb-fixture-$id")
        val testEndpoint = "127.0.0.1:$port"
        when (args.getString("stage")) {
            "setup" -> {
                check(original.createNewFile())
                original.writeText(app.droidTrailSettingsRepository.settingsFlow.first().adbServer)
                app.droidTrailSettingsRepository.updateSetting { it.copy(adbServer = testEndpoint) }
            }
            "cleanup" -> {
                if (original.isFile) {
                    val previous = original.readText()
                    val current = app.droidTrailSettingsRepository.settingsFlow.first().adbServer
                    check(current == testEndpoint || current == previous)
                    if (current == testEndpoint) app.droidTrailSettingsRepository.updateSetting { it.copy(adbServer = previous) }
                    check(original.delete())
                }
            }
            else -> error("Unknown fixture stage")
        }
        Unit
    }
}
