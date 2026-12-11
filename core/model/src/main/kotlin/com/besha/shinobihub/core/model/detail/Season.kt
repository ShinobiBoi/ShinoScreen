package com.besha.shinobihub.core.model.detail

data class Season(
    val id: Int,
    val name: String,
    val overview: String,
    val posterPath: String?,
    val airDate: String?,
    val episodeCount: Int,
    val seasonNumber: Int,
    val voteAverage: Double,
)
