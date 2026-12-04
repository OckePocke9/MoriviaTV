package com.morivia.tv.domain.model

/**
 * Every Morivia theme is open to everyone. The signature theme comes first,
 * then the custom gradient, then the plain colour themes.
 */
fun availableAppThemes(@Suppress("UNUSED_PARAMETER") entitlements: CosmeticEntitlements): List<AppTheme> =
    AppTheme.entries.toList()

fun resolveAppTheme(
    selectedTheme: AppTheme?,
    @Suppress("UNUSED_PARAMETER") entitlements: CosmeticEntitlements
): AppTheme = selectedTheme ?: AppTheme.Default

/** The custom theme keeps all three gradient colours for everyone. */
fun resolveCustomThemeColors(
    colors: CustomThemeColors,
    @Suppress("UNUSED_PARAMETER") memberTier: MemberTier?
): CustomThemeColors = colors
