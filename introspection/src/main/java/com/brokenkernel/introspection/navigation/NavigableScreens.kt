package com.brokenkernel.introspection.navigation

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import com.brokenkernel.didacticdisco.coreinfra.DidacticDiscoRoute
import com.brokenkernel.didadticdisco.coreintrospection.api.BuildInfoScreenNavigationKey
import com.brokenkernel.introspection.R
import com.brokenkernel.introspection.aboutapp.LibrariesScreenNavigationKey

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
    BuildInfoScreen(
        titleResource = R.string.navigation_screen_home,
        contentDescription = R.string.navigation_screen_home_screen,
        navigationBarNavigationWeight = 100,
        additionalMenuNavigationWeight = null,
        matchingRoute = BuildInfoScreenNavigationKey,
    ),
    LibrariesScreen(
        titleResource = R.string.navigation_libraries_information,
        contentDescription = R.string.go_to_libraries_information,
//        iconDrawable = R.drawable.copyright_24dp_1f1f1f_fill0_wght400_grad0_opsz24,
        navigationBarNavigationWeight = null,
        additionalMenuNavigationWeight = 200,
        matchingRoute = LibrariesScreenNavigationKey,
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
            return entries.find { it.matchingRoute == route }!!
        }
    }
}
