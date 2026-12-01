package com.brokenkernel.didacticdisco.settings

import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.ListItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.brokenkernel.didacticdisco.R
import com.brokenkernel.didacticdisco.recorder.impl.presentation.settings.RecorderSettingsCard

@Composable
internal fun SettingsTab(modifier: Modifier = Modifier) {
    LazyColumn(modifier) {
        item {
            ListItem(
                overlineContent = { Text(stringResource(R.string.settings_recorder_settings)) },
            ) {
                RecorderSettingsCard()
            }
        }
    }
}
