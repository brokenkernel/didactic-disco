package com.brokenkernel.didacticdisco.recorder.impl

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Text
import androidx.navigation3.runtime.EntryProviderScope
import com.brokenkernel.didacticdisco.coreinfra.DidacticDiscoRoute
import com.brokenkernel.didacticdisco.recorder.api.RecorderScreenNavigationKey

public fun EntryProviderScope<DidacticDiscoRoute>.recorderEntryBuilder() {
    entry<RecorderScreenNavigationKey> {
        Column {
            Text("You Found the Recorder Impl")
        }
    }
}
