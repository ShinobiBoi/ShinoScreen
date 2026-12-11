package com.besha.shinobihub.navigation

import androidx.annotation.DrawableRes
import com.besha.shinobihub.core.designsystem.R
import com.besha.shinobihub.feature.find.navigation.FindRoute
import com.besha.shinobihub.feature.home.navigation.HomeRoute
import com.besha.shinobihub.feature.profile.navigation.ProfileRoute
import kotlin.reflect.KClass

/** The tabs of the bottom bar, in display order. The bar is shown only on these screens. */
enum class TopLevelDestination(
    val route: KClass<*>,
    val label: String,
    @DrawableRes val icon: Int,
) {
    FIND(FindRoute::class, "Find", R.drawable.selected_searchicon),
    HOME(HomeRoute::class, "Home", R.drawable.selected_homeicon),
    PROFILE(ProfileRoute::class, "Profile", R.drawable.selected_profileicon),
}
