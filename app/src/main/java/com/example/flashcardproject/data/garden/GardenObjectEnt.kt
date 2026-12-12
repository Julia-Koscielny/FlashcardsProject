package com.example.flashcardproject.data.garden

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "gardenObject")
data class GardenObjectEnt(

    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "gardenObjectId")
    val id: Long = 0,

    @ColumnInfo(name = "userId")
    val userId: Long,

    @ColumnInfo(name = "storeObjectId")
    val storeObjectId: Long,

    @ColumnInfo(name = "gardenObjectName")
    val name: String,

    @ColumnInfo(name = "gardenObjectPrice")
    val price: Int
)