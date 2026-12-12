package com.example.flashcardproject.mappers.user

import com.example.flashcardproject.data.user.UserEnt
import com.example.flashcardproject.presentation.user.UserUi

fun UserUi.toEnt(): UserEnt =
    UserEnt(
        id = id,
        points = points.toInt()
    )
