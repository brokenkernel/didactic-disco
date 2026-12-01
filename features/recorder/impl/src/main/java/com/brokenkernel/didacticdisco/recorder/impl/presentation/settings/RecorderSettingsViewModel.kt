package com.brokenkernel.didacticdisco.recorder.impl.presentation.settings

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.brokenkernel.didacticdisco.recorder.impl.data.datastore.RecorderSettingsManager
import com.brokenkernel.didacticdisco.recorder.impl.data.repository.RecorderSettingsRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

public class RecorderSettingsViewModel(
    private val repository: RecorderSettingsRepository,
) : ViewModel() {
    internal fun doAnything(context: Context): StateFlow<Boolean> =
        repository.doAnythingFlow(context).stateIn(
            viewModelScope,
            SharingStarted.WhileSubscribed(),
            true,
        )

    internal fun setDoAnything(
        context: Context,
        enabled: Boolean,
    ) {
        viewModelScope.launch {
            repository.setDoAnything(context, enabled)
        }
    }

    internal companion object {
        val Factory: ViewModelProvider.Factory =
            viewModelFactory {
                initializer {
                    RecorderSettingsViewModel(
                        repository =
                            RecorderSettingsRepository(
                                RecorderSettingsManager(),
                            ),
                    )
                }
            }
    }
}
