package com.gilmashka.gamelifier.feature.auth.impl.data.repositoryimpl

import com.gilmashka.gamelifier.feature.auth.api.domain.model.SignInForm
import com.gilmashka.gamelifier.feature.auth.api.domain.model.SignUpForm
import com.gilmashka.gamelifier.feature.auth.api.domain.model.User
import com.gilmashka.gamelifier.feature.auth.api.domain.repository.AuthRepository
import com.gilmashka.network.safeCall
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await
import javax.inject.Inject

class FirebaseAuthRepository @Inject constructor(
    private val firebaseAuth: FirebaseAuth
): AuthRepository {

    override val currentUser: Flow<User?> = callbackFlow {
        val listener = FirebaseAuth.AuthStateListener { auth ->
            trySend(auth.currentUser?.toUser())
        }
        firebaseAuth.addAuthStateListener(listener)
        awaitClose { firebaseAuth.removeAuthStateListener(listener) }
    }

    override fun currentUserSnapshot(): User? = firebaseAuth.currentUser?.toUser()

    override suspend fun signIn(form: SignInForm): Result<User> {
        return safeCall {
            val authResult = firebaseAuth
                .signInWithEmailAndPassword(form.email.trim(), form.password)
                .await()
            val firebaseUser = checkNotNull(authResult.user) { "User mustn't be null" }
            firebaseUser.toUser()
        }
    }


    override suspend fun signUp(form: SignUpForm): Result<User> {
        return safeCall {
            val authResult = firebaseAuth
                .createUserWithEmailAndPassword(form.email.trim(), form.password)
                .await()
            val firebaseUser = checkNotNull(authResult.user) { "User mustn't be null" }
            //TODO req to FStore
            firebaseUser.toUser(
                nickname = form.nickname.trim(),
                //todo: nickname
                )
        }
    }

    override suspend fun signOut(): Result<Unit> = safeCall {
        firebaseAuth.signOut()
    }

    private fun FirebaseUser.toUser(
        nickname: String = "",
        avatar: String? = null
        ): User = User(
        id = uid,
        email = email.orEmpty(),
        nickname = nickname.ifBlank {
            displayName ?: email?.substringBefore("@").orEmpty()
        },
        avatar = avatar,
    )
}