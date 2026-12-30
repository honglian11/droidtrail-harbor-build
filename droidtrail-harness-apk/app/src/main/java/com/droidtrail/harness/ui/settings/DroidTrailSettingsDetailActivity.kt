package com.droidtrail.harness.ui.settings

import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.appcompat.app.AppCompatActivity
import com.droidtrail.harness.ui.navigation.DroidTrailTheme
import dagger.hilt.android.AndroidEntryPoint

/** Internal settings page; the intent keeps the section across locale changes. */
@AndroidEntryPoint
class DroidTrailSettingsDetailActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val sectionName = intent.getStringExtra(EXTRA_SECTION)
        val section = DroidTrailSettingsSection.entries.firstOrNull { it.name == sectionName }
        if (section == null) {
            finish()
            return
        }
        setContent {
            DroidTrailTheme {
                DroidTrailSettingsDetailScreen(section = section, onBack = ::finish)
            }
        }
    }

    companion object {
        const val EXTRA_SECTION = "settings_section"
    }
}
