package com.brokenkernel.didacticdisco.recorder.impl

import androidx.navigation3.runtime.EntryProviderScope
import com.brokenkernel.didacticdisco.coreinfra.DidacticDiscoRoute
import com.brokenkernel.didacticdisco.recorder.api.RecorderScreenNavigationKey
import com.brokenkernel.didacticdisco.recorder.impl.presentation.truerecorder.RecorderTab

public fun EntryProviderScope<DidacticDiscoRoute>.recorderEntryBuilder() {
    entry<RecorderScreenNavigationKey> {
        RecorderTab()
    }
}
