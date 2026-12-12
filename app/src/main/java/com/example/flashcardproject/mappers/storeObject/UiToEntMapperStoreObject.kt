package com.example.flashcardproject.mappers.storeObject

import com.example.flashcardproject.data.storeObject.StoreObjectEnt
import com.example.flashcardproject.presentation.storeObject.StoreObjectUi

fun StoreObjectUi.toEnt(): StoreObjectEnt =
    StoreObjectEnt(
        id = id,
        price = price,
        name = name
    )