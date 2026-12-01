package com.brokenkernel.didacticdisco.recorder.impl.data.datastore

import android.content.Context
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import com.brokenkernel.didacticdisco.coreinfra.settings.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

public class RecorderSettingsManager {
    public fun doAnythingSettingsFlow(context: Context): Flow<Boolean> =
        context.preferencesDataStore.data.map { preferences: Preferences ->
            preferences[DO_ANYTHING_PREFERENCE] == true
        }

    public suspend fun setDoAnything(
        context: Context,
        enabled: Boolean,
    ) {
        context.preferencesDataStore.edit { preferences ->
            preferences[DO_ANYTHING_PREFERENCE] = enabled
        }
    }

    private companion object {
        val DO_ANYTHING_PREFERENCE: Preferences.Key<Boolean> =
            booleanPreferencesKey("dark_mode")
    }
}
