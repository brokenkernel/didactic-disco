package com.brokenkernel.didacticdisco.navigation

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import com.brokenkernel.didacticdisco.R
import com.brokenkernel.didacticdisco.appinfo.LibrariesScreenNavigationKey
import com.brokenkernel.didacticdisco.appinfo.SettingsScreenNavigationKey
import com.brokenkernel.didacticdisco.coreinfra.DidacticDiscoRoute
import com.brokenkernel.didacticdisco.debug.api.DebugScreenNavgiationKey
import com.brokenkernel.didacticdisco.homescreen.api.HomeScreenNavgiationKey
import com.brokenkernel.didacticdisco.recorder.api.RecorderScreenNavigationKey
import com.brokenkernel.didacticdisco.spectrogram.api.SpectrogramScreenNavigationKey

internal enum class NavigableScreens(
    @param:StringRes @field:StringRes internal val titleResource: Int,
    @param:StringRes @field:StringRes internal val contentDescription: Int,
    @param:DrawableRes @field:DrawableRes private val iconDrawable: Int? = null,
    /**
     * Low is first. High is last. null isn't shown.
     */
    val navigationBarNavigationWeight: Int?,
    /**
     * Low is first. High is last. null isn't shown.
     */
    val additionalMenuNavigationWeight: Int?,
    internal val matchingRoute: DidacticDiscoRoute,
) {
    HomeScreen(
        titleResource = R.string.navigation_screen_home,
        contentDescription = R.string.navigation_screen_home_screen,
        navigationBarNavigationWeight = 100,
        additionalMenuNavigationWeight = null,
        matchingRoute = HomeScreenNavgiationKey,
    ),
    DebugScreen(
        titleResource = R.string.navigation_screen_debug,
        contentDescription = R.string.navigation_screen_debug_screen,
        navigationBarNavigationWeight = null,
        additionalMenuNavigationWeight = 100,
        matchingRoute = DebugScreenNavgiationKey,
    ),
    LibrariesScreen(
        titleResource = R.string.navigation_libraries_information,
        contentDescription = R.string.go_to_libraries_information,
//        iconDrawable = R.drawable.copyright_24dp_1f1f1f_fill0_wght400_grad0_opsz24,
        navigationBarNavigationWeight = null,
        additionalMenuNavigationWeight = 200,
        matchingRoute = LibrariesScreenNavigationKey,
    ),
    SettingsScreen(
        titleResource = R.string.settings,
        contentDescription = R.string.go_to_settings,
        iconDrawable = R.drawable.settings_24dp_1f1f1f_fill0_wght400_grad0_opsz24,
        navigationBarNavigationWeight = null,
        additionalMenuNavigationWeight = 50,
        matchingRoute = SettingsScreenNavigationKey,
    ),
    SpectrogramScreen(
        titleResource = R.string.spectrogram,
        contentDescription = R.string.go_to_spectrogram,
        navigationBarNavigationWeight = 200,
        additionalMenuNavigationWeight = null,
        matchingRoute = SpectrogramScreenNavigationKey,
    ),
    RecorderScreen(
        titleResource = R.string.recorder,
        contentDescription = R.string.go_to_recorder,
        navigationBarNavigationWeight = 200,
        additionalMenuNavigationWeight = null,
        matchingRoute = RecorderScreenNavigationKey,
    ),
    ;

    @Composable
    internal fun icon(): ImageVector? =
        if (iconDrawable != null) {
            ImageVector.vectorResource(iconDrawable)
        } else {
            null
        }

    companion object {
        fun byRoute(route: DidacticDiscoRoute): NavigableScreens {
            // There isn't really a better way to assert that every route has a matching screen
            return NavigableScreens.entries.find { it.matchingRoute == route }!!
        }
    }
}
