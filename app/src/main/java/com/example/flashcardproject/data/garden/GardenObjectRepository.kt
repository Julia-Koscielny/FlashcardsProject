package com.example.flashcardproject.data.garden

import com.example.flashcardproject.presentation.gardenObjectUi.GardenObjectUi
import kotlinx.coroutines.flow.Flow

interface GardenObjectRepository {
    val gardenObjects: Flow<List<GardenObjectUi>>

    suspend fun insertGardenObject(gardenObject: GardenObjectUi)

    suspend fun deleteGardenObject(gardenObjectId: Long, userId: Long)

    suspend fun getGardenObjects(userId: Long): Flow<List<GardenObjectEnt>>
}