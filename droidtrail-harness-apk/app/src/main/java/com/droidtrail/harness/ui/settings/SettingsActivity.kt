package com.droidtrail.harness.ui.settings

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.droidtrail.harness.ui.MainActivity
import dagger.hilt.android.AndroidEntryPoint

/**
 * Settings activity — redirect shim to MainActivity's Settings tab.
 * Preserved for ADB/intent backward compatibility.
 */
@AndroidEntryPoint
class SettingsActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        startActivity(Intent(this, MainActivity::class.java).apply {
            putExtra(MainActivity.EXTRA_NAV_TAB, "settings")
        })
        finish()
    }
}