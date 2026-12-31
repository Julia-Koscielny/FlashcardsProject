package com.example.flashcardproject.data.user
import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "user",
    indices = [Index(value = ["username"], unique = true)]
)
data class UserEnt(
    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "userId")
    val id: Long = 0,

    @ColumnInfo(name = "userPoints")
    val points: Int = 0,

    @ColumnInfo("username")
    val username: String,

    @ColumnInfo("passwordHash")
    val passwordHash: String,

    @ColumnInfo("salt")
    val salt: String,
)
