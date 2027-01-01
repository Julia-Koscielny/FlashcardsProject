package com.example.flashcardproject.data.user

sealed interface LogInResult{

    data class Success(val userId: Long): LogInResult

    data object Error: LogInResult
}