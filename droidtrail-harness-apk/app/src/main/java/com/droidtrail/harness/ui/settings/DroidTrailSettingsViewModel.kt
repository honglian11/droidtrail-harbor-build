package com.droidtrail.harness.ui.settings

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.droidtrail.harness.data.model.DroidTrailSettings
import com.droidtrail.harness.data.repository.DroidTrailSettingsRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class DroidTrailSettingsViewModel @Inject constructor(
    private val repository: DroidTrailSettingsRepository
) : ViewModel() {

    val settings: StateFlow<DroidTrailSettings> = repository.settingsFlow
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), DroidTrailSettings())

    fun update(transform: (DroidTrailSettings) -> DroidTrailSettings) {
        viewModelScope.launch {
            repository.updateSetting(transform)
        }
    }
}