package com.eitanadler.arkhamcalcredux2

import com.brokenkernel.didacticdisco.coreinfra.DidacticDiscoRoute
import kotlinx.parcelize.Parcelize

internal sealed interface ArkhamNavigationKey: DidacticDiscoRoute


@Parcelize
internal data object CalculatorUXScreen : ArkhamNavigationKey

@Parcelize

internal data class HelpScreen(
    val topic: String? = null,
) : ArkhamNavigationKey

@Parcelize
internal data object LibrariesScreen : ArkhamNavigationKey
