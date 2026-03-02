package com.zaher.thmanyahtask.data.mapper

import com.zaher.thmanyahtask.data.remote.model.ContentDto
import com.zaher.thmanyahtask.data.remote.model.SectionDto
import com.zaher.thmanyahtask.domain.model.ContentItem
import com.zaher.thmanyahtask.domain.model.HomeSection

fun SectionDto.toDomain(): HomeSection {
    return HomeSection(
        name = name,
        type = type,
        contentType = contentType,
        order = order,
        content = content.map { it.toDomain() }
    )
}

fun ContentDto.toDomain(): ContentItem {
    return ContentItem(
        id = podcastId ?: episodeId ?: audiobookId ?: articleId ?: "",
        name = name,
        description = description,
        imageUrl = avatarUrl,
        authorName = authorName,
        podcastName = podcastName
    )
}
