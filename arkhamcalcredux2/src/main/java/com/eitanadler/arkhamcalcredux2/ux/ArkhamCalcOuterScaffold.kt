package com.eitanadler.arkhamcalcredux2.ux

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.rememberTopAppBarState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.EntryProviderScope
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.navigation3.ui.NavDisplay
import com.brokenkernel.didacticdisco.coreinfra.DidacticDiscoRoute
import com.brokenkernel.didacticdisco.coreinfra.navigation.Navigator
import com.eitanadler.arkhamcalcredux2.ArkhamCalcHelpTab
import com.eitanadler.arkhamcalcredux2.ArkhamDropdown
import com.eitanadler.arkhamcalcredux2.CalculatorUXScreen
import com.eitanadler.arkhamcalcredux2.HelpScreen
import com.eitanadler.arkhamcalcredux2.LibrariesScreen
import com.eitanadler.arkhamcalcredux2.LibrariesTab
import com.eitanadler.arkhamcalcredux2.MainArkhamTab
import com.eitanadler.arkhamcalcredux2.R
import com.eitanadler.arkhamcalcredux2.ui.theme.ArkhamCalcReduxTheme

private fun EntryProviderScope<DidacticDiscoRoute>.arkhamCalcEntriesBuilder(navigator: Navigator) {
    entry<CalculatorUXScreen> {
        MainArkhamTab(
            goToHelpScreen = { topic ->
                navigator.goTo(HelpScreen(topic))
            },
        )
    }

    entry<HelpScreen> { key ->
        ArkhamCalcHelpTab(specificTopic = key.topic)
    }

    entry<LibrariesScreen> {
        LibrariesTab()
    }
}

@Composable
internal fun ArkhamCalcOuterScaffold(modifier: Modifier = Modifier) {
    val navigator = Navigator.Factory.create(CalculatorUXScreen)
    ArkhamCalcScaffold(
        goTo = { place: DidacticDiscoRoute ->
            navigator.goTo(place)
        },
        modifier = modifier,
    ) {
        NavDisplay(
            backStack = navigator.backstack,
            onBack = { navigator.goBack() },
            entryDecorators =
                listOf(
                    rememberSaveableStateHolderNavEntryDecorator(),
                    rememberViewModelStoreNavEntryDecorator(),
                ),
            entryProvider =
                entryProvider {
                    arkhamCalcEntriesBuilder(navigator)
                },
        )
    }
}

@Composable
internal fun ArkhamCalcScaffold(
    goTo: (DidacticDiscoRoute) -> Unit,
    modifier: Modifier = Modifier,
    content: @Composable (Modifier) -> Unit,
) {
    ArkhamCalcReduxTheme {
        val snackbarHostState = remember { SnackbarHostState() }
        Scaffold(
            snackbarHost = {
                SnackbarHost(hostState = snackbarHostState)
            },
            topBar = {
                CenterAlignedTopAppBar(
                    colors =
                        TopAppBarDefaults.topAppBarColors(
                            containerColor = MaterialTheme.colorScheme.primaryContainer,
                            titleContentColor = MaterialTheme.colorScheme.primary,
                        ),
                    title = { Text(stringResource(R.string.arkham_horror_calculator)) },
                    scrollBehavior =
                        TopAppBarDefaults
                            .exitUntilCollapsedScrollBehavior(
                                rememberTopAppBarState(),
                            ),
                    actions = {
                        ArkhamDropdown(
                            goTo = goTo,
                        )
                    },
                )
            },
            modifier = modifier,
        ) { paddingValues ->
            Column(
                Modifier
                    .fillMaxSize()
                    .padding(paddingValues),
            ) {
                content(Modifier)
            }
        }
    }
}
