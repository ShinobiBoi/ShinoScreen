package com.besha.shinobihub.core.model.detail

data class Credits(
    val cast: List<CastMember>,
    val crew: List<CrewMember>,
)

data class CastMember(
    val id: Int,
    val name: String,
    val character: String,
    val profilePath: String?,
)

data class CrewMember(
    val id: Int,
    val name: String,
    val job: String,
    val department: String,
    val profilePath: String?,
)
