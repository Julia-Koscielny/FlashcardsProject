package com.example.flashcardproject.data.garden

import com.example.flashcardproject.mappers.gardenObject.toEnt
import com.example.flashcardproject.mappers.gardenObject.toUI
import com.example.flashcardproject.presentation.gardenObjectUi.GardenObjectUi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class OfflineGardenObjectRepository (
    private val GardenObjectDAO : GardenObjectDAO,
    private val userId: Long
): GardenObjectRepository
{
    override val gardenObjects: Flow<List<GardenObjectUi>> =
        GardenObjectDAO.getGardenObjects(userId)
            .map {list ->
                list.map{it.toUI()}}


    override suspend fun insertGardenObject(gardenObject: GardenObjectUi) = GardenObjectDAO.insertGardenObject(gardenObject.toEnt())

    override suspend fun deleteGardenObject(gardenObjectId: Long, userId: Long) = GardenObjectDAO.deleteGardenObjects(gardenObjectId,userId)
    override suspend fun getGardenObjects(userId: Long) = GardenObjectDAO.getGardenObjects(userId)
}