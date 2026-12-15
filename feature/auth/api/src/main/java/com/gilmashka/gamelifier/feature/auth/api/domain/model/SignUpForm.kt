package com.gilmashka.gamelifier.feature.auth.api.domain.model

import android.net.Uri

data class SignUpForm(
    val email: String,
    val password: String,
    val nickname: String,
    val avatar: Uri? = null
)
