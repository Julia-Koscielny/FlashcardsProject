package com.example.flashcardproject.mappers.storeObject

import com.example.flashcardproject.data.storeObject.StoreObjectEnt
import com.example.flashcardproject.presentation.storeObject.StoreObjectUi

fun StoreObjectEnt.toUI(): StoreObjectUi =
    StoreObjectUi(
        id = id,
        price = price,
        name = name
    )