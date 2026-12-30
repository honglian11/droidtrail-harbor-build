package com.droidtrail.harness.a2a

import android.content.Context
import com.droidtrail.harness.a2a.agents.AssertorAgent
import com.droidtrail.harness.a2a.agents.CorrectorAgent
import com.droidtrail.harness.a2a.agents.DispatcherAgent
import com.droidtrail.harness.a2a.agents.ExecutorAgent
import com.droidtrail.harness.a2a.agents.LogcatAnalyzerAgent
import com.droidtrail.harness.a2a.agents.PerformanceAgent
import com.droidtrail.harness.data.repository.TestRepository
import com.droidtrail.harness.skill.SkillRegistry
import com.droidtrail.harness.testing.EphemeralTestEngine
import com.droidtrail.harness.testing.PerformanceCollector
import com.droidtrail.harness.testing.ScreenshotJudge
import com.droidtrail.harness.testing.TestCaseGenerator
import com.droidtrail.harness.testing.TestExecutionEngine
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Eagerly constructs and registers the 6 local A2A specialists into the [A2ARegistry] when Hilt
 * builds it (init block). Hilt guarantees the registry is constructed before this registrar (the
 * registrar depends on it), and each specialist holds a registry reference resolved lazily at
 * sendTask-time — so the registration order cycle is harmless: handlers are looked up by id inside
 * sendTask, not during construction.
 *
 * Touching this singleton (e.g. via McpManager/StartupObserver) is what brings the A2A topology
 * online; otherwise the registry stays empty and ChatWithAgentSkill falls back to its legacy path.
 */
@Singleton
class A2ASpecialistRegistrar @Inject constructor(
    private val registry: A2ARegistry,
    private val executionEngine: TestExecutionEngine,
    private val testRepository: TestRepository,
    private val performanceCollector: PerformanceCollector,
    private val skillRegistry: SkillRegistry,
    private val screenshotJudge: ScreenshotJudge,
    private val llmCaller: A2ALlmCaller,
    private val ephemeralTestEngine: EphemeralTestEngine,
    private val testCaseGenerator: TestCaseGenerator,
    @dagger.hilt.android.qualifiers.ApplicationContext private val context: Context
) {
    init {
        registry.register(ExecutorAgent(executionEngine, testRepository))
        registry.register(PerformanceAgent(context, testRepository, performanceCollector))
        registry.register(AssertorAgent(skillRegistry, screenshotJudge, testRepository))
        registry.register(CorrectorAgent(testRepository, llmCaller))
        registry.register(LogcatAnalyzerAgent(testRepository, llmCaller))
        registry.register(DispatcherAgent(registry, llmCaller, ephemeralTestEngine, testCaseGenerator))
    }
}
