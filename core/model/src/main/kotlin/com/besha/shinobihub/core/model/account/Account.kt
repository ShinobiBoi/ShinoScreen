package com.besha.shinobihub.core.model.account

data class Account(
    val id: Int,
    val username: String,
    val name: String = "",
    val avatarPath: String? = null,
)
