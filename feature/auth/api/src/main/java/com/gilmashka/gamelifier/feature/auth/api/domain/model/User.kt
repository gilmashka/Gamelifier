package com.gilmashka.gamelifier.feature.auth.api.domain.model

data class User (
    val id: String,
    val email: String,
    val nickname: String,
    val avatar: String?,
)