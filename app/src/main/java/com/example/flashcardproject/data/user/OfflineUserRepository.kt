package com.example.flashcardproject.data.user
import com.example.flashcardproject.data.security.PasswordHasher
import com.example.flashcardproject.mappers.user.toUI
import com.example.flashcardproject.presentation.user.UserUi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class OfflineUserRepository(private val userDAO: UserDAO): UserRepository {
    override val users: Flow<List<UserUi>>  =
        userDAO.getUsers()
            .map { list ->
                list.map{it.toUI()}
            }

    override suspend fun register(username: String, password: String): RegistrationResult {
        val codeUsername = username.trim().lowercase()

        if (codeUsername.isBlank() || password.isBlank()){
            return RegistrationResult.Error
        }

        if(userDAO.usernameExists(codeUsername)){
            return RegistrationResult.UsernameTaken
        }

        val salt = PasswordHasher.generateSalt()
        val passwordHash = PasswordHasher.hashPassword(password,salt)

        val user = UserEnt(
            username = codeUsername,
            passwordHash = passwordHash,
            salt = salt
        )

        val userId = userDAO.insertUser(user)

        return if (userId != -1L){
            RegistrationResult.Success(userId)
        } else {
            RegistrationResult.UsernameTaken
        }
    }

    override suspend fun logIn(username: String, password: String): LogInResult {
        val codeUsername = username.trim().lowercase()

        if (codeUsername.isBlank() || password.isBlank()){
            return LogInResult.Error
        }

        val user = userDAO.getUserByUsername(codeUsername)

        if(user ==null){
            return LogInResult.Error
        }

        val isPasswordCorrect = PasswordHasher.verifyPassword(
            password = password,
            salt = user.salt,
            expectedHash = user.passwordHash
        )

        return if (isPasswordCorrect){
            LogInResult.Success(user.id)
        } else{
            LogInResult.Error
        }
    }


    override fun getUserPoints(userId: Long): Flow<Int?> =
        userDAO.getUserPoints(userId)

    override suspend fun updatePoints(userId: Long, points: Int): Int? {
        return userDAO.updatePoints(userId, points)
    }

    override suspend fun getPointsOnce(userId: Long): Int? {
       return userDAO.getPointsOne(userId)
    }

    override suspend fun userExists(userId: Long): Boolean {
        return userDAO.userExists(userId)
    }
}