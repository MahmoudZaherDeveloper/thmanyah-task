package com.zaher.thmanyahtask.data.remote.model

import com.google.gson.annotations.SerializedName

data class HomeSectionsDto(
    @SerializedName("sections") val sections: List<SectionDto>,
    @SerializedName("pagination") val pagination: PaginationDto
)

data class SectionDto(
    @SerializedName("name") val name: String,
    @SerializedName("type") val type: String,
    @SerializedName("content_type") val contentType: String,
    @SerializedName("order") val order: Int,
    @SerializedName("content") val content: List<ContentDto>
)

data class ContentDto(
    @SerializedName("podcast_id") val podcastId: String? = null,
    @SerializedName("episode_id") val episodeId: String? = null,
    @SerializedName("audiobook_id") val audiobookId: String? = null,
    @SerializedName("article_id") val articleId: String? = null,
    @SerializedName("name") val name: String,
    @SerializedName("description") val description: String? = null,
    @SerializedName("avatar_url") val avatarUrl: String,
    @SerializedName("author_name") val authorName: String? = null,
    @SerializedName("podcast_name") val podcastName: String? = null,
    @SerializedName("episode_count") val episodeCount: Int? = null,
    @SerializedName("duration") val duration: Long? = null,
    @SerializedName("language") val language: String? = null,
    @SerializedName("release_date") val releaseDate: String? = null
)

data class PaginationDto(
    @SerializedName("next_page") val nextPage: String?,
    @SerializedName("total_pages") val totalPages: Int
)
