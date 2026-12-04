package com.morivia.tv.domain.model

/**
 * Every Morivia theme is open to everyone. The signature theme comes first,
 * then the custom gradient, then the plain colour themes.
 */
fun availableAppThemes(): List<AppTheme> = AppTheme.entries.toList()

fun resolveAppTheme(selectedTheme: AppTheme?): AppTheme = selectedTheme ?: AppTheme.Default
