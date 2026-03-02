package com.zaher.thmanyahtask.data.mapper

import com.zaher.thmanyahtask.data.remote.model.ContentDto
import com.zaher.thmanyahtask.data.remote.model.SectionDto
import org.junit.Assert.assertEquals
import org.junit.Test

class HomeMapperTest {

    @Test
    fun `ContentDto toDomain maps correctly`() {
        val dto = ContentDto(
            podcastId = "123",
            name = "Test Podcast",
            avatarUrl = "url",
            authorName = "Author"
        )
        val domain = dto.toDomain()
        
        assertEquals("123", domain.id)
        assertEquals("Test Podcast", domain.name)
        assertEquals("url", domain.imageUrl)
        assertEquals("Author", domain.authorName)
    }

    @Test
    fun `SectionDto toDomain maps correctly`() {
        val dto = SectionDto(
            name = "Section",
            type = "square",
            contentType = "podcast",
            order = 1,
            content = listOf(
                ContentDto(podcastId = "1", name = "P1", avatarUrl = "url1")
            )
        )
        val domain = dto.toDomain()
        
        assertEquals("Section", domain.name)
        assertEquals(1, domain.content.size)
        assertEquals("1", domain.content[0].id)
    }
}
