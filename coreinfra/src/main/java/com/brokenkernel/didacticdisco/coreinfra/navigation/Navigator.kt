package com.brokenkernel.didacticdisco.coreinfra.navigation

import android.os.Parcelable
import android.util.Log
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.snapshots.SnapshotStateList
import com.brokenkernel.didacticdisco.coreinfra.BackStack
import com.brokenkernel.didacticdisco.coreinfra.DidacticDiscoRoute
import com.brokenkernel.didacticdisco.coreinfra.TAG

@Composable
private fun <T : Parcelable> rememberParcelableBackStack(vararg elements: T): SnapshotStateList<T> =
    rememberSaveable {
        mutableStateListOf(*elements)
    }

public class Navigator internal constructor(
    backStack: BackStack,
) {
    // Needs to be public because NavDisplay directly observes it.
    public val backstack: BackStack = backStack

    public fun goTo(destination: DidacticDiscoRoute) {
        backstack.add(destination)
    }

    public fun goBack() {
        backstack.removeLastOrNull()
    }

    public fun current(): DidacticDiscoRoute = backstack.last()

    public object Factory {
        @Composable
        public fun create(initial: DidacticDiscoRoute): Navigator {
            val backstack: BackStack =
                rememberParcelableBackStack(
                    initial,
                )
            LaunchedEffect(backstack.toList()) {
                if (Log.isLoggable(TAG, Log.DEBUG)) {
                    Log.d(TAG, """Back stack: ${backstack.joinToString(" -> ")}""")
                }
            }

            return Navigator(backstack)
        }
    }
}
