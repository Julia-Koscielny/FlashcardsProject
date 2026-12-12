package com.example.flashcardproject.mappers.gardenObject

import com.example.flashcardproject.data.garden.GardenObjectEnt
import com.example.flashcardproject.data.storeObject.StoreObjectEnt
import com.example.flashcardproject.presentation.gardenObjectUi.GardenObjectUi
import com.example.flashcardproject.presentation.storeObject.StoreObjectUi

fun GardenObjectEnt.toUI(): GardenObjectUi =
    GardenObjectUi(
        id = id,
        name = name,
        price = price,
        storeObjectId = storeObjectId,
        user_id = userId
    )