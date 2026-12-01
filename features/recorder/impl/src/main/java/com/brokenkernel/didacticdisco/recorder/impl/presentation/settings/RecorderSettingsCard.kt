package com.brokenkernel.didacticdisco.recorder.impl.presentation.settings

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Switch
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
public fun RecorderSettingsCard(
    modifier: Modifier = Modifier,
    viewModel: RecorderSettingsViewModel = viewModel(factory = RecorderSettingsViewModel.Factory),
) {
    val context = LocalContext.current
    val doAnythingState = viewModel.doAnything(context).collectAsStateWithLifecycle()

    Column(modifier) {
        Switch(
            checked = doAnythingState.value,
            onCheckedChange = {
                viewModel.setDoAnything(context, it)
            },
        )
    }
}
