package com.brokenkernel.didacticdisco.coreinfra.settings

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.preferencesDataStore

private const val DATASTORE_NAME = "app_settings_v1"
public val Context.preferencesDataStore: DataStore<Preferences> by preferencesDataStore(name = DATASTORE_NAME)
