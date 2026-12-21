package com.brokenkernel.didacticdisco.coreintrospection.impl

import androidx.navigation3.runtime.EntryProviderScope
import com.brokenkernel.didacticdisco.coreinfra.DidacticDiscoRoute
import com.brokenkernel.didadticdisco.coreintrospection.api.BuildInfoScreenNavigationKey

public fun EntryProviderScope<DidacticDiscoRoute>.introspectioknScreensEntryBuilder() {
    entry<BuildInfoScreenNavigationKey> {
        BuildInfoTab()
    }
}
