package com.example.flashcardproject.data.storeObject

import com.example.flashcardproject.presentation.storeObject.StoreObjectUi
import kotlinx.coroutines.flow.Flow

interface StoreObjectRepository {

    val storeObjects: Flow<List<StoreObjectUi>>

    suspend fun insertStoreObject (storeObject: StoreObjectUi)

    suspend fun deleteStoreObject(storeObjectId: Long)

    fun getStoreObjectPrice(storeObjectId: Long): Flow<Int?>

}