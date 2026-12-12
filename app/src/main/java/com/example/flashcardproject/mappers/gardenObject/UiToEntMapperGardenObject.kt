package com.example.flashcardproject.mappers.gardenObject

import com.example.flashcardproject.data.garden.GardenObjectEnt
import com.example.flashcardproject.presentation.gardenObjectUi.GardenObjectUi

fun GardenObjectUi.toEnt(): GardenObjectEnt =
    GardenObjectEnt(
        id = id,
        name = name,
        price = price,
        storeObjectId = storeObjectId,
        userId = user_id
    )