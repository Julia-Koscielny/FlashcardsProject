package com.example.flashcardproject.presentation.user

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.flashcardproject.data.garden.GardenObjectRepository
import com.example.flashcardproject.data.user.LogInResult
import com.example.flashcardproject.data.user.RegistrationResult
import com.example.flashcardproject.data.user.UserRepository
import com.example.flashcardproject.presentation.gardenObjectUi.GardenObjectUi
import com.example.flashcardproject.presentation.storeObject.StoreObjectUi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.asSharedFlow


class UserViewModel(
    private val userRepository: UserRepository,
    private val gardenObjectRepository: GardenObjectRepository
): ViewModel() {

    private val _registrationResult = MutableSharedFlow<RegistrationResult>()
    val registrationResult = _registrationResult.asSharedFlow()

    private val _logInResult = MutableSharedFlow<LogInResult>()

    val logInResult = _logInResult.asSharedFlow()
    private val _user_uiState = MutableStateFlow(UserStateUi(emptyList()))
    var userUiState : StateFlow<UserStateUi> = _user_uiState

    private val _gardenObjects = MutableStateFlow<List<GardenObjectUi>>(emptyList())
    val gardenObjects: StateFlow<List<GardenObjectUi>> = _gardenObjects



    init {
        viewModelScope.launch {
            userRepository.users.collect { users ->
                _user_uiState.value = UserStateUi(users)
            }
        }

        viewModelScope.launch {
            gardenObjectRepository.gardenObjects.collect { objects ->
                _gardenObjects.value = objects
            }
        }
    }

    fun register(username: String, password: String){
        viewModelScope.launch {
            val result = userRepository.register(username,password)
            _registrationResult.emit(result)
        }
    }

    fun logIn(username: String, password: String){
        viewModelScope.launch {
            val result = userRepository.logIn(username,password)
            _logInResult.emit(result)
        }
    }

    fun getUserPoints(userId: Long): Flow<String> {
        return userRepository
            .getUserPoints(userId)
            .map { points -> "$points"
                Log.d("USER_DEBUG", "User $userId has points: $points")
                "$points"
            }
    }

    private val _message = MutableSharedFlow<String>()
    val message = _message.asSharedFlow()

    fun purchaseItem(userId: Long, item: StoreObjectUi) {
        viewModelScope.launch {

            val currentPoints = userRepository.getPointsOnce(userId)

            if (currentPoints != null && currentPoints  >= item.price) {

                userRepository.updatePoints(userId, -item.price)

                val gardenObject = GardenObjectUi(
                    user_id = userId,
                    id = 0,
                    storeObjectId = item.id,
                    name = item.name,
                    price = item.price
                )

                gardenObjectRepository.insertGardenObject(gardenObject)

            } else {
                _message.emit(
                    "You have no points. Play cards to get points."
                )
            }
        }
    }
}