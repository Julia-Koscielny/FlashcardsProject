package com.example.flashcardproject.data.user

import com.example.flashcardproject.presentation.user.UserUi
import kotlinx.coroutines.flow.Flow

interface UserRepository {

    val users: Flow<List<UserUi>>

    suspend fun register( username: String, password: String): RegistrationResult

    fun getUserPoints(userId: Long): Flow<Int?>

    suspend fun updatePoints(userId: Long, points: Int): Int?

    suspend fun getPointsOnce(userId: Long): Int?

    suspend fun userExists(userId: Long): Boolean
}