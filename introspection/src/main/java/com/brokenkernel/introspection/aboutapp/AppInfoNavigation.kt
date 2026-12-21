package com.brokenkernel.introspection.aboutapp

import androidx.navigation3.runtime.EntryProviderScope
import com.brokenkernel.didacticdisco.coreinfra.DidacticDiscoRoute
import kotlinx.parcelize.Parcelize

@Parcelize
internal object LibrariesScreenNavigationKey : DidacticDiscoRoute

internal fun EntryProviderScope<DidacticDiscoRoute>.appInfoScreensEntryBuilder() {
    entry<LibrariesScreenNavigationKey> {
        LibrariesTab()
    }
}
