package com.morivia.tv.ui.screens.home

import com.morivia.tv.domain.model.CatalogRow
import com.morivia.tv.domain.model.ContentType
import com.morivia.tv.domain.model.MetaPreview

internal const val HOME_FEATURED_CATALOG_ID = "morivia_weekly_featured"
internal const val HOME_FEATURED_LIMIT = 10

internal fun selectHomeFeatured(
    movies: List<MetaPreview>,
    series: List<MetaPreview>
): List<MetaPreview> {
    val uniqueMovies = movies.distinctBy { it.id }
    val uniqueSeries = series.distinctBy { it.id }
    val half = HOME_FEATURED_LIMIT / 2
    val selectedMovies = uniqueMovies.take(maxOf(half, HOME_FEATURED_LIMIT - uniqueSeries.size))
    val selectedSeries = uniqueSeries.take(HOME_FEATURED_LIMIT - selectedMovies.size)
    return buildList {
        repeat(maxOf(selectedMovies.size, selectedSeries.size)) { index ->
            selectedMovies.getOrNull(index)?.let { add(it) }
            selectedSeries.getOrNull(index)?.let { add(it) }
        }
    }
}

internal fun createHomeFeaturedRow(
    title: String,
    weeklyItems: List<MetaPreview>,
    homeCatalogs: List<CatalogRow>
): CatalogRow? {
    val items = weeklyItems.ifEmpty {
        val popular = homeCatalogs.filter { row ->
            row.catalogId.equals("top", ignoreCase = true) ||
                row.catalogName.equals("Popular", ignoreCase = true)
        }
        selectHomeFeatured(
            movies = popular.flatMap { row -> row.items.filter { it.type == ContentType.MOVIE } },
            series = popular.flatMap { row -> row.items.filter { it.type == ContentType.SERIES } }
        )
    }
    if (items.isEmpty()) return null
    return CatalogRow(
        addonId = "morivia",
        addonName = "Morivia",
        addonBaseUrl = "",
        catalogId = HOME_FEATURED_CATALOG_ID,
        catalogName = title,
        type = ContentType.UNKNOWN,
        rawType = "mixed",
        items = items,
        hasMore = false
    )
}
