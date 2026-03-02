package com.zaher.thmanyahtask.domain.model

data class HomeSection(
    val name: String,
    val type: String,
    val contentType: String,
    val order: Int,
    val content: List<ContentItem>
)

data class ContentItem(
    val id: String,
    val name: String,
    val description: String?,
    val imageUrl: String,
    val authorName: String? = null,
    val podcastName: String? = null
)
