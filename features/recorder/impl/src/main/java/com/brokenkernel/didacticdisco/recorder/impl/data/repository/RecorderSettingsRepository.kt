package com.brokenkernel.didacticdisco.recorder.impl.data.repository

import android.content.Context
import com.brokenkernel.didacticdisco.recorder.impl.data.datastore.RecorderSettingsManager
import kotlinx.coroutines.flow.Flow

public class RecorderSettingsRepository(
    private val recorderSettingsRepository: RecorderSettingsManager,
) {
    public fun doAnythingFlow(context: Context): Flow<Boolean> = recorderSettingsRepository.doAnythingSettingsFlow(context)

    public suspend fun setDoAnything(
        context: Context,
        enabled: Boolean,
    ) {
        recorderSettingsRepository.setDoAnything(context, enabled)
    }
}
