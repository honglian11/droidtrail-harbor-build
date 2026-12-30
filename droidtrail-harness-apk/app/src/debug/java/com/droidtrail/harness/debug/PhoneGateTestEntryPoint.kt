package com.droidtrail.harness.debug

import com.droidtrail.harness.skill.SkillRegistry
import com.droidtrail.harness.testing.TestOperationGate
import com.droidtrail.harness.testing.TestExecutionEngine
import com.droidtrail.harness.data.repository.TestRepository
import com.droidtrail.harness.data.db.AppDatabase
import com.droidtrail.harness.workflow.agent.AgentWorkflowCoordinator
import dagger.hilt.EntryPoint
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

/** Debug-only access to application-owned dependencies for device tests. */
@EntryPoint
@InstallIn(SingletonComponent::class)
interface PhoneGateTestEntryPoint {
    fun gate(): TestOperationGate
    fun registry(): SkillRegistry
    fun agent(): AgentWorkflowCoordinator
    fun engine(): TestExecutionEngine
    fun tests(): TestRepository
    fun database(): AppDatabase
    fun recording(): com.droidtrail.harness.testing.DirectRecordingCoordinator
    fun droidTrailSettings(): com.droidtrail.harness.data.repository.DroidTrailSettingsRepository
    fun workflow(): com.droidtrail.harness.workflow.DroidTrailWorkflowRouter
    fun history(): com.droidtrail.harness.testing.HistoryWorkflowCoordinator
    fun screenRecordings(): com.droidtrail.harness.data.repository.ScreenRecordingRepository
    fun screenRecordingConsent(): com.droidtrail.harness.testing.ScreenRecordingConsentCoordinator
    fun screenRecordingAnalyzer(): com.droidtrail.harness.testing.ScreenRecordingAnalyzer
    fun performancePreview(): com.droidtrail.harness.testing.PerformancePreviewStatus
    fun performanceSessions(): com.droidtrail.harness.data.repository.PerformanceSessionRepository
    fun performanceStress(): com.droidtrail.harness.testing.PerformanceStressController
}
