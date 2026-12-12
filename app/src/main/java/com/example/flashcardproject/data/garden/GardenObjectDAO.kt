package com.example.flashcardproject.data.garden

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface GardenObjectDAO{
    @Insert
    suspend fun insertGardenObject(
        gardenObject: GardenObjectEnt
    )

    @Query("SELECT * FROM gardenObject WHERE userId = :userId")
    fun getGardenObjects(userId: Long): Flow<List<GardenObjectEnt>>

    @Query( "DELETE FROM gardenObject WHERE gardenObjectId = :objectId AND userId = :userId"
        )
    suspend fun deleteGardenObjects(
        objectId: Long,
        userId: Long
    )
}