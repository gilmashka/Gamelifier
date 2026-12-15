package com.gilmashka.gamelifier.feature.auth.api.domain.repository

import com.gilmashka.gamelifier.feature.auth.api.domain.model.User
import com.gilmashka.gamelifier.feature.auth.api.domain.model.SignInForm
import com.gilmashka.gamelifier.feature.auth.api.domain.model.SignUpForm
import kotlinx.coroutines.flow.Flow

interface AuthRepository {
    val currentUser: Flow<User?>
    suspend fun signIn(form: SignInForm): Result<User>
    suspend fun signUp(form: SignUpForm): Result<User>
    suspend fun signOut(): Result<Unit>
    fun currentUserSnapshot(): User?
}