package com.example.flashcardproject.mappers.user

import com.example.flashcardproject.data.user.UserEnt
import com.example.flashcardproject.presentation.user.UserUi

fun UserEnt.toUI(): UserUi =
    UserUi(
        id = id,
        points = points.toString()
    )