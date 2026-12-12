package com.example.flashcardproject.presentation.user

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.flashcardproject.data.garden.GardenObjectRepository
import com.example.flashcardproject.data.user.UserRepository

class UserViewModelFactory(
    private val userRepository: UserRepository,
    private val gardenObjectRepository: GardenObjectRepository): ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(UserViewModel::class.java)){
            return UserViewModel(userRepository, gardenObjectRepository) as T
        }
        throw IllegalArgumentException("Unknown VieModel class")
    }
}