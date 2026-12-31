package com.example.flashcardproject.data.user

sealed interface RegistrationResult {
    data class Success(val userId: Long): RegistrationResult
    data object UsernameTaken : RegistrationResult
    data object Error : RegistrationResult
}