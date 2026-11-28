package com.brokenkernel.didacticdisco.appinfo

import androidx.navigation3.runtime.EntryProviderScope
import com.brokenkernel.didacticdisco.coreinfra.DidacticDiscoRoute
import com.brokenkernel.didacticdisco.settings.SettingsTab
import kotlinx.parcelize.Parcelize

@Parcelize
internal object LibrariesScreenNavigationKey : DidacticDiscoRoute

@Parcelize
internal object SettingsScreenNavigationKey : DidacticDiscoRoute

internal fun EntryProviderScope<DidacticDiscoRoute>.appInfoScreensEntryBuilder() {
    entry<LibrariesScreenNavigationKey> {
        LibrariesTab()
    }
    entry<SettingsScreenNavigationKey> {
        SettingsTab()
    }
}
