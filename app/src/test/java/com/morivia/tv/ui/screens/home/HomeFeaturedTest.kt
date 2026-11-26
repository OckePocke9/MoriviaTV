package com.morivia.tv.ui.screens.home

import com.morivia.tv.domain.model.ContentType
import com.morivia.tv.domain.model.MetaPreview
import com.morivia.tv.domain.model.PosterShape
import org.junit.Assert.assertEquals
import org.junit.Test

class HomeFeaturedTest {
    @Test
    fun `uses five movies and five series in alternating order`() {
        val movies = items(ContentType.MOVIE, 10)
        val series = items(ContentType.SERIES, 10)

        assertEquals(
            movies.take(5).zip(series.take(5)).flatMap { (movie, show) -> listOf(movie, show) },
            selectHomeFeatured(movies, series)
        )
    }

    @Test
    fun `fills the available places when a category is short`() {
        val movies = items(ContentType.MOVIE, 10)
        val series = items(ContentType.SERIES, 2)

        val selected = selectHomeFeatured(movies, series)

        assertEquals(8, selected.count { it.type == ContentType.MOVIE })
        assertEquals(2, selected.count { it.type == ContentType.SERIES })
    }

    private fun items(type: ContentType, count: Int): List<MetaPreview> = List(count) { index ->
        MetaPreview(
            id = "${type.name}-$index",
            type = type,
            name = "Title $index",
            poster = null,
            posterShape = PosterShape.POSTER,
            background = null,
            logo = null,
            description = null,
            releaseInfo = null,
            imdbRating = null,
            genres = emptyList()
        )
    }
}
